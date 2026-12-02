package de.daviddigital.flumm;

import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import java.security.MessageDigest;
import com.google.android.gms.common.api.ApiException;
import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;
import com.google.android.gms.games.GamesSignInClient;
import com.google.android.gms.games.LeaderboardsClient;
import com.google.android.gms.games.PlayGames;
import com.google.android.gms.games.PlayGamesSdk;
import com.google.android.gms.games.leaderboard.Leaderboard;
import com.google.android.gms.games.leaderboard.LeaderboardVariant;
import com.google.android.gms.games.leaderboard.LeaderboardScore;
import com.google.android.gms.games.leaderboard.LeaderboardScoreBuffer;
import com.getcapacitor.JSArray;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.games.Player;
import com.google.android.gms.games.PlayerBuffer;

/** Kleine eigene Brücke zu Google Play Spiele (PGS v2): Anmeldung und Bestenlisten. */
@CapacitorPlugin(name = "PlayGames")
public class PlayGamesPlugin extends Plugin {
    private boolean ready = false;

    @PluginMethod
    public void initialize(PluginCall call) {
        try {
            if (!ready) { PlayGamesSdk.initialize(getContext()); ready = true; }
            call.resolve();
        } catch (Exception e) { call.reject("init: " + e.getMessage()); }
    }

    @PluginMethod
    public void signIn(PluginCall call) {
        if (!ready) { call.reject("not initialized"); return; }
        boolean silent = call.getBoolean("silent", true);
        GamesSignInClient c = PlayGames.getGamesSignInClient(getActivity());
        (silent ? c.isAuthenticated() : c.signIn()).addOnCompleteListener(t -> {
            JSObject r = new JSObject();
            r.put("signedIn", t.isSuccessful() && t.getResult() != null && t.getResult().isAuthenticated());
            Exception e = t.getException();
            if (e != null) {
                r.put("error", e.getClass().getSimpleName() + ": " + e.getMessage());
                if (e instanceof ApiException) r.put("code", ((ApiException) e).getStatusCode());
            }
            call.resolve(r);
        });
    }

    @PluginMethod
    public void submitScore(PluginCall call) {
        String id = call.getString("leaderboardId");
        Double score = call.getDouble("score");
        if (!ready || id == null || score == null) { call.reject("missing"); return; }
        String tag = call.getString("tag");
        if (tag != null && !tag.isEmpty()) PlayGames.getLeaderboardsClient(getActivity()).submitScore(id, score.longValue(), tag);
        else PlayGames.getLeaderboardsClient(getActivity()).submitScore(id, score.longValue());
        call.resolve();
    }

    /** Ergebnis senden und auf die Antwort von Google warten (für die Diagnose). */
    @PluginMethod
    public void submitScoreNow(PluginCall call) {
        String id = call.getString("leaderboardId");
        Double score = call.getDouble("score");
        if (!ready || id == null || score == null) { call.reject("missing"); return; }
        submitTry(call, id, score.longValue(), call.getString("tag"), true);
    }

    /** Bei 26502 (CLIENT_RECONNECT_REQUIRED) einmal neu anmelden und erneut senden. */
    private void submitTry(PluginCall call, String id, long score, String tag, boolean retry) {
        LeaderboardsClient lc = PlayGames.getLeaderboardsClient(getActivity());
        (tag != null && !tag.isEmpty() ? lc.submitScoreImmediate(id, score, tag) : lc.submitScoreImmediate(id, score))
            .addOnSuccessListener(d -> { JSObject r = new JSObject(); r.put("ok", true); r.put("retried", !retry); call.resolve(r); })
            .addOnFailureListener(e -> {
                if (retry && e instanceof ApiException && ((ApiException) e).getStatusCode() == 26502) {
                    PlayGames.getGamesSignInClient(getActivity()).signIn().addOnCompleteListener(t -> submitTry(call, id, score, tag, false));
                    return;
                }
                call.reject((e instanceof ApiException ? "Code " + ((ApiException) e).getStatusCode() + " – " : "") + e.getClass().getSimpleName() + ": " + e.getMessage());
            });
    }

    @PluginMethod
    public void showLeaderboard(PluginCall call) {
        String id = call.getString("leaderboardId");
        if (!ready || id == null) { call.reject("missing"); return; }
        PlayGames.getLeaderboardsClient(getActivity()).getLeaderboardIntent(id)
            .addOnSuccessListener(this::open).addOnFailureListener(e -> call.reject(e.getMessage()))
            .addOnSuccessListener(i -> call.resolve());
    }

    @PluginMethod
    public void unlockAchievement(PluginCall call) {
        String id = call.getString("achievementId");
        if (!ready || id == null) { call.reject("missing"); return; }
        PlayGames.getAchievementsClient(getActivity()).unlock(id);
        call.resolve();
    }

    @PluginMethod
    public void showAchievements(PluginCall call) {
        if (!ready) { call.reject("not initialized"); return; }
        PlayGames.getAchievementsClient(getActivity()).getAchievementsIntent()
            .addOnSuccessListener(this::open).addOnFailureListener(e -> call.reject(e.getMessage()))
            .addOnSuccessListener(i -> call.resolve());
    }

    @PluginMethod
    public void showAllLeaderboards(PluginCall call) {
        if (!ready) { call.reject("not initialized"); return; }
        PlayGames.getLeaderboardsClient(getActivity()).getAllLeaderboardsIntent()
            .addOnSuccessListener(this::open).addOnFailureListener(e -> call.reject(e.getMessage()))
            .addOnSuccessListener(i -> call.resolve());
    }

    /** Anzahl Spieler mit Ergebnis in einer Bestenliste (span: daily|weekly|all). */
    @PluginMethod
    public void getPlayerCount(PluginCall call) {
        String id = call.getString("leaderboardId");
        String span = call.getString("span", "daily");
        if (!ready || id == null) { call.reject("missing"); return; }
        final int ts = "weekly".equals(span) ? LeaderboardVariant.TIME_SPAN_WEEKLY : "all".equals(span) ? LeaderboardVariant.TIME_SPAN_ALL_TIME : LeaderboardVariant.TIME_SPAN_DAILY;
        PlayGames.getLeaderboardsClient(getActivity()).loadTopScores(id, ts, LeaderboardVariant.COLLECTION_PUBLIC, 1, true)
            .addOnSuccessListener(data -> {
                long n = -1;
                LeaderboardsClient.LeaderboardScores sc = data.get();
                if (sc != null) {
                    Leaderboard lb = sc.getLeaderboard();
                    if (lb != null) for (LeaderboardVariant v : lb.getVariants()) {
                        if (v.getTimeSpan() == ts && v.getCollection() == LeaderboardVariant.COLLECTION_PUBLIC) { n = numScores(v); }
                    }
                    sc.release();
                }
                JSObject r = new JSObject(); r.put("count", n); call.resolve(r);
            })
            .addOnFailureListener(e -> call.reject(e.getMessage()));
    }

    /** Top-Ergebnisse inkl. Score-Tag laden (für eigene Bestenlisten-Ansicht). */
    @PluginMethod
    public void loadTopScores(PluginCall call) {
        String id = call.getString("leaderboardId");
        String span = call.getString("span", "daily");
        int max = call.getInt("max", 25);
        boolean centered = call.getBoolean("centered", false);
        boolean force = call.getBoolean("force", true);
        if (!ready || id == null) { call.reject("missing"); return; }
        final int ts = "weekly".equals(span) ? LeaderboardVariant.TIME_SPAN_WEEKLY : "all".equals(span) ? LeaderboardVariant.TIME_SPAN_ALL_TIME : LeaderboardVariant.TIME_SPAN_DAILY;
        LeaderboardsClient lc = PlayGames.getLeaderboardsClient(getActivity());
        (centered ? lc.loadPlayerCenteredScores(id, ts, LeaderboardVariant.COLLECTION_PUBLIC, max, force)
                  : lc.loadTopScores(id, ts, LeaderboardVariant.COLLECTION_PUBLIC, max, force))
            .addOnSuccessListener(data -> { try {
                JSArray arr = new JSArray();
                LeaderboardsClient.LeaderboardScores sc = data.get();
                if (sc != null) {
                    LeaderboardScoreBuffer buf = sc.getScores();
                    for (LeaderboardScore x : buf) {
                        JSObject o = new JSObject();
                        o.put("rank", x.getRank());
                        o.put("name", x.getScoreHolderDisplayName());
                        o.put("score", x.getRawScore());
                        o.put("tag", x.getScoreTag());
                        try { o.put("playerId", x.getScoreHolder() != null ? x.getScoreHolder().getPlayerId() : ""); } catch (Exception ignored) {}
                        arr.put(o);
                    }
                    buf.release();
                    sc.release();
                }
                JSObject r = new JSObject(); r.put("scores", arr); call.resolve(r);
            } catch (Exception ex) { call.reject("Auswertung: " + ex.getClass().getSimpleName() + ": " + ex.getMessage()); } })
            .addOnFailureListener(e -> call.reject((e instanceof ApiException ? "Code " + ((ApiException) e).getStatusCode() + " – " : "") + e.getClass().getSimpleName() + ": " + e.getMessage()));
    }

    /** Diagnose: Projekt-ID aus dem Manifest, SHA-1 der installierten App, Anmeldestatus mit Fehlercode. */
    @PluginMethod
    public void diag(PluginCall call) {
        JSObject r = new JSObject();
        try {
            String pkg = getContext().getPackageName();
            r.put("package", pkg);
            PackageManager pm = getContext().getPackageManager();
            ApplicationInfo ai = pm.getApplicationInfo(pkg, PackageManager.GET_META_DATA);
            Object id = ai.metaData != null ? ai.metaData.get("com.google.android.gms.games.APP_ID") : null;
            r.put("appId", String.valueOf(id));
            Signature[] sigs;
            if (Build.VERSION.SDK_INT >= 28) {
                PackageInfo pi = pm.getPackageInfo(pkg, PackageManager.GET_SIGNING_CERTIFICATES);
                sigs = pi.signingInfo.getApkContentsSigners();
            } else {
                PackageInfo pi = pm.getPackageInfo(pkg, PackageManager.GET_SIGNATURES);
                sigs = pi.signatures;
            }
            if (sigs != null && sigs.length > 0) {
                byte[] d = MessageDigest.getInstance("SHA-1").digest(sigs[0].toByteArray());
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < d.length; i++) { if (i > 0) sb.append(':'); sb.append(String.format("%02X", d[i])); }
                r.put("sha1", sb.toString());
            }
        } catch (Exception e) { r.put("infoError", e.getMessage()); }
        r.put("ready", ready);
        if (!ready) { call.resolve(r); return; }
        PlayGames.getGamesSignInClient(getActivity()).isAuthenticated().addOnCompleteListener(t -> {
            r.put("authenticated", t.isSuccessful() && t.getResult() != null && t.getResult().isAuthenticated());
            Exception e = t.getException();
            if (e != null) {
                r.put("error", e.getClass().getSimpleName() + ": " + e.getMessage());
                if (e instanceof ApiException) r.put("code", ((ApiException) e).getStatusCode());
            }
            call.resolve(r);
        });
    }

    @PluginMethod
    public void getPlayerId(PluginCall call) {
        if (!ready) { call.reject("not initialized"); return; }
        PlayGames.getPlayersClient(getActivity()).getCurrentPlayer()
            .addOnSuccessListener(pl -> { JSObject r = new JSObject(); r.put("playerId", pl.getPlayerId()); r.put("name", pl.getDisplayName()); call.resolve(r); })
            .addOnFailureListener(e -> call.reject(e.getMessage()));
    }

    /** Play-Spiele-Freunde laden. Fehlt die Zustimmung, wird der Google-Dialog geöffnet und "consent" gemeldet. */
    @PluginMethod
    public void loadFriends(PluginCall call) {
        if (!ready) { call.reject("not initialized"); return; }
        PlayGames.getPlayersClient(getActivity()).loadFriends(200, false)
            .addOnSuccessListener(data -> {
                JSArray arr = new JSArray();
                PlayerBuffer buf = data.get();
                if (buf != null) {
                    for (Player pl : buf) { JSObject o = new JSObject(); o.put("playerId", pl.getPlayerId()); o.put("name", pl.getDisplayName()); arr.put(o); }
                    buf.release();
                }
                JSObject r = new JSObject(); r.put("friends", arr); call.resolve(r);
            })
            .addOnFailureListener(e -> {
                if (e instanceof ResolvableApiException) {
                    try { ((ResolvableApiException) e).startResolutionForResult(getActivity(), 9005); } catch (Exception ignored) {}
                    call.reject("consent");
                } else call.reject(e.getMessage());
            });
    }

    private static long numScores(LeaderboardVariant v) {
        for (String m : new String[] {"getNumScores", "getNumRawScores"}) {
            try { Object r = v.getClass().getMethod(m).invoke(v); if (r instanceof Number) return ((Number) r).longValue(); } catch (Exception ignored) {}
        }
        return -1;
    }

    private void open(Intent i) { getActivity().startActivityForResult(i, 9004); }
}
