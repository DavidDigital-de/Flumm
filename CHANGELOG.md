# Changelog – FLUMM

## v0.33.1 · Build 72
- Play Spiele: Ergebnisse per submitScoreImmediate (mit Tag) und Bestätigung; bei 26502 CLIENT_RECONNECT_REQUIRED einmal signIn() und erneut senden

## v0.33.0 · Build 71
- Einstellungen neu aufgebaut: Gruppen (Spiel, Google Play Spiele, Hilfe, Datenschutz & Rechtliches, Spielstand), scrollbarer Inhalt mit festem Titel und „Fertig“-Knopf (vorher abgeschnitten, nicht scrollbar)
- Anmeldestatus bei Google Play Spiele direkt sichtbar; Link „Daten löschen“

## v0.32.4 · Build 70
- Bestenliste: zweiter Ladeversuch ohne forceReload, Knopf „Liste bei Google öffnen“ im Fehlerfall
- Diagnose: sendet Endlos-Rekord per submitScoreImmediate und zeigt Googles Antwort; Listen-Test mit Zwischenspeicher-Versuch

## v0.32.3 · Build 69
- Play Spiele: Anmeldung funktioniert (zusätzlicher OAuth-Client für den früheren App-Signaturschlüssel EC:2D:E6:…)
- Bestenliste zeigt den Google-Fehler (Code + Text); Diagnose prüft alle drei Bestenlisten; Plugin fängt Fehler beim Auswerten ab
- Diagnose-Textfeld wächst mit dem Inhalt

## v0.32.2 · Build 68
- Diagnose „Google Play Spiele – Prüfen“ in den Einstellungen: APP_ID aus dem Manifest, SHA-1 der installierten App, Anmeldestatus mit Google-Fehlercode, Kopieren-Knopf
- Plugin meldet bei der Anmeldung Fehlertext und Statuscode; die Bestenliste zeigt ihn an

## v0.32.1 · Build 67
- Behoben: Hauptmenü zeigte nach Lauf → Bestenliste → Zurück noch die Spielstrecke (Szene wird jetzt immer zurückgesetzt)
- Behoben: „Weiter“ nach einem Welt-Finale umging die Splitter-Sperre; betroffene Spielstände ohne Fortschritt in der neuen Welt werden zurückgesperrt
- Neu: Splitter-Stand je Welt auf der Karte (Kopfzeile) und in der Level-Vorschau
- Google Play Spiele: PlayGamesSdk beim App-Start (automatische Anmeldung), einmalige Anmelde-Abfrage beim ersten Start, Play-Spiele-Name als Spielername (eigener Name möglich)
- docs/IDEEN.md angelegt (Wind)

## v0.32.0 · Build 66
- Neu: Freunde (👥 im Menü) über Firebase (anonyme Anmeldung + Firestore, Region Frankfurt): Freundescode, Freund hinzufügen, Flumm und Rekorde vergleichen, direkt zum Duell herausfordern mit automatischem Ergebnis, täglich eine Beere schenken, Vorschläge aus Google Play Spiele
- Firebase wird erst genutzt, wenn die Freunde-Seite geöffnet wird; kein Chat, keine Namenssuche
- Datenschutzerklärung ergänzt (Abschnitt 4), Firestore-Regeln in firestore.rules

## v0.31.1 · Build 65
- Google Play Spiele: alle 66 Erfolge (Bronze/Silber/Gold) werden abgeglichen; schon erreichte werden bei der Anmeldung nachgetragen; Knopf „Google Play Erfolge“ im Erfolge-Menü
- Beeren ausgeglichen: Level ca. 5 statt 11 Beeren, Endlos/Tageslauf halb so viele (Strecken unverändert); Hunger −3/Std. statt −2, eine Beere +20 statt +25 satt
- Neu in „Gestalten“: 10 Beeren gegen 15 Münzen tauschen

## v0.31.0 · Build 64
- Google Play Spiele: weltweite Bestenlisten für Tageslauf, Endlos und Duell-Siegesserie (Projekt-ID 557083476660)
- Duelle zählen die Siegesserie – eine Niederlage setzt sie zurück; Duelle gegen den eigenen Code zählen nicht
- Vorbereitet: Erfolge werden mit Google Play Spiele abgeglichen (IDs folgen)
- Behoben: In der Bestenliste stand beim Tageslauf „Inseln“ statt Punkte

## v0.30.1 · Build 63
- Endlos: Die Welt wechselt jetzt alle 10 Inseln (vorher 12)
- Zielhilfe besser zu sehen: größere Punkte mit dunklem Rand – auch auf hellem Schnee- und Wolkenhimmel
- Zielhilfe „normal“ zeigt im Endlos- und Tageslauf jetzt wirklich nur den Anfang der Flugbahn (vorher die ganze) – mit einem Pfeil am Ende in der Farbe des Kraftrings
- Zielhilfe „voll“: großer Landepunkt mit Markierung – golden mit „PERFEKT“, wenn du die Mitte triffst

## v0.30.0 · Build 62
- Tageslauf neu: 40 Sekunden (Start mit dem ersten Sprung), so weit wie möglich – Punkte für Inseln (10), PERFEKT-Landungen (5) und Münzen (3)
- Tageslauf: Die Welt bleibt den ganzen Lauf gleich (jeden Tag eine andere), ein Sturz kostet 3 Sekunden statt das Leben
- Neu in den Einstellungen: Grafik Niedrig / Mittel / Hoch – Standard ist Niedrig, damit das Spiel auch auf älteren Handys flüssig läuft
- Spürbar flüssiger auf schwächeren Geräten (weniger Pixel, weniger Partikel, ruhigere Menü-Animationen)

## v0.29.1 · Build 61
- Erfolge haben jetzt einen eigenen Knopf im Hauptmenü (🏆 neben Zuhause, Gestalten und Kostüme)

## v0.29.0 · Build 60
- Neu: 💎 Kristallsplitter – in jedem Abenteuer-Level schwebt ein Splitter etwas höher als der normale Sprung
- Neue Welten öffnen sich mit dem Finale und 7 von 10 Splittern der Welt davor (bereits offene Welten bleiben offen)
- Alle 10 Splitter einer Welt: +50 🪙 · neuer Erfolg „Splittersammler“
- Splitter-Anzeige im Level, auf der Level-Karte, im Ergebnis und am Nebel der Weltkarte

## v0.28.1 · Build 59
- Belohnung fürs Springen ohne Hilfe: Zielhilfe „normal“ +5 % Münzen, „aus“ +10 % Münzen (zählt die stärkste Hilfe, die im Lauf benutzt wurde)

## v0.28.0 · Build 58
- Abenteuer: Die Sterne-Ziele stehen jetzt im Level oben – Ziel erreichen, ohne Sturz, PERFEKT-Landungen mit Zähler (z. B. 3/7)
- Die Level-Karte auf der Weltkarte zeigt vor dem Start, wofür es die 3 Sterne gibt
- Kleine Übersetzungslücken im Englischen geschlossen

## v0.27.2 · Build 57
- Fehler behoben: Bei bestimmten Spielständen startete das Spiel nicht richtig (leeres Hauptmenü) – Ursache war ein Namenskonflikt in der neuen Übersetzung

## v0.27.1 · Build 56
- Fehler behoben: Auf manchen Handys blieb das Hauptmenü nach dem Start leer (kein Flumm, keine Insel)
- Das Spiel läuft jetzt auch nach einem einzelnen Zeichenfehler weiter

## v0.27.0 · Build 55
- Flumm spricht jetzt auch Englisch: Die App nutzt die Systemsprache (deutschsprachige Geräte = Deutsch, alle anderen = Englisch)
- In den Einstellungen lässt sich die Sprache umschalten: Automatisch, Deutsch oder English

## v0.26.0 · Build 54
- Neu: Erfolge – 21 Erfolge mit Bronze-, Silber- und Gold-Medaille und Münz-Belohnungen (unter Spielen → 🎖️ Erfolge)
- Bisherige Fortschritte zählen sofort mit

## v0.25.0 · Build 53
- Neue Entwicklungsstufen: Mega-Flumm (ab Tag 14, Krone, +1 weiteres Herz) und Legenden-Flumm (ab Tag 30, Heiligenschein, Regenbogen-Schimmer, +50 % Münzen, Regenbogen-Sprungspur)

## v0.24.1 · Build 52
- Flumm wächst sichtbar mit: Baby klein, Super-Flumm deutlich größer (nur optisch, Sprünge bleiben gleich)
- Tier-Maskottchen wachsen mit: längere Hasenohren, größere Löwenmähne, längeres Einhorn-Horn

## v0.24.0 · Build 51
- Neu: Tier-Maskottchen – Katze (neu gestaltet), Hund, Hase, Pferd, Löwe und das exklusive Einhorn (30 Tage Tagesserie)
- Neu: Häuser unter „Gestalten“ – Haus in 5 Farben, Zelt, Iglu, Jurte, Pilzhaus und Burg (mit Album-Bonus)

## v0.23.0 · Build 50
- Neu: Hinweis im Hauptmenü, wenn bei Google Play eine neue Version bereitsteht – Update lädt im Hintergrund, danach „Neu starten“
- Einstellungen: Link zu den Nutzungsbedingungen

## v0.22.3 · Build 49
- Erste signierte Version für den Google Play Store (AAB)

## v0.22.2 · Build 48
- Flüssiger Hintergrund-Übergang beim Biomwechsel (alter Himmel wird sparsam im Puffer gezeichnet statt doppelt pro Bild)

## v0.22.1 · Build 47
- Neuer App-Build (der Upload von Build 46 ist bei GitHub fehlgeschlagen) – Inhalt wie 0.22.0

## v0.22.0 · Build 46
- Bestenlisten Tageslauf & Endlos zeigen zu jedem Lauf: Insel, Zeit, Perfekt-Landungen, Münzen und Beeren
- Eigene Ansicht mit Heute / Woche / Gesamt, dein Platz ist hervorgehoben
- Ergebnis-Bildschirm zeigt Zeit, Perfekt, Münzen und Beeren des Laufs
- Neue Duell-Bestzeit wird im Ergebnis angezeigt

## v0.21.4 · Build 45
- Flüssiger: weniger Rechenarbeit im Hauptmenü (Info-Klecks, Himmel) und etwas geringere Bildauflösung auf sehr scharfen Displays
- Info-Klecks ohne Tropfen-Nupsis
- Gesundheit sinkt früher: schon nach 2 Std. ohne Energie oder Essen, 3 Std. schlechter Laune oder 4 Std. sehr schmutzig

## v0.21.3 · Build 44
- Das 10. Level jeder Welt ist jetzt ein Finale und 50 % länger

## v0.21.2 · Build 43
- Abenteuer-Level heißen jetzt nach Welt und Nummer: Welt 1-1, Welt 1-2 … Welt 13-10 (Karte, Anzeige oben, Ergebnis)

## v0.21.1 · Build 42
- Dschungel: Palmen und Laubbäume statt Tannen im Hintergrund
- Bröckel-Inseln passen sich jetzt der Welt an – erkennbar an Rissen und herabfallenden Brocken

## v0.21.0 · Build 41
- Abenteuer: drei neue Welten – Welt 11 Dschungel, Welt 12 Gruselwald, Welt 13 Mond (wenig Schwerkraft)
- Jetzt 13 Welten mit 130 Leveln, die Weltkarte ist entsprechend länger

## v0.20.0 · Build 40
- Neues Design für Pilz-, Regenbogen-, Stein-, Holzfloß-, Baumstamm- (vorher Waldstamm) und Ruinen-Insel
- Drei neue Welten in Endlos und Tageslauf: Dschungel, Gruselwald und Mond (wenig Schwerkraft – Sprünge weiter)
- Passende neue Hintergründe und Inseln in „Gestalten“: Dschungel, Gruselnacht, Mondlandschaft

## v0.19.2 · Build 39
- Kostüme, Maskottchen, Hintergründe und Inseln kosten jetzt das Dreifache – Gekauftes bleibt natürlich erhalten

## v0.19.1 · Build 38
- Tageslauf zeigt, wie viele Spieler weltweit heute schon gespielt haben (👥) – ab dem ersten Spieler
- Anzeige im Spielmodus-Menü und in den Bestenlisten (benötigt Google Play Spiele)

## v0.19.0 · Build 37
- Zuhause: Infos zu Füttern, Waschen, Spielen, Schlafen, Medizin und Kostümen – Knopf gedrückt halten (am PC: Maus drüber)
- Infos zu Satt, Laune, Energie, Gesundheit und Wachsen – einfach auf den Wert tippen

## v0.18.2 · Build 36
- Klecks im Hauptmenü hat wieder seinen dunklen Rand
- Mehr Platz im Klecks – Warnhinweise bleiben innerhalb

## v0.18.1 · Build 35
- Hauptmenü: Flumms Infos stehen jetzt in einem Glibber-Klecks in der Farbe deines Maskottchens
- Klecks zeigt Satt, Laune, Energie und Gesundheit als kleine Balken plus Warnhinweise
- Bestenlisten: eigene, schlanke Anbindung an Google Play Spiele (Android-Build repariert)

## v0.18.0 · Build 34
- Neu: Bestenlisten für Tageslauf, Endlos und Duell-Siege (Spielen → 🏆 Bestenlisten)
- Weltweit über Google Play Spiele – Ergebnisse werden nach jedem Lauf automatisch eingetragen
- Nach Endlos, Tageslauf und Duell direkt zur Bestenliste

## v0.17.3 · Build 33
- Abenteuer Welt 1 (Wiese) nutzt jetzt auch die Standard-Grasinseln – alle Welten haben ihre eigenen Biom-Inseln
- Dein Insel- und Hintergrund-Design aus „Gestalten“ gilt für dein Zuhause

## v0.17.2 · Build 32
- Datenschutzerklärung online und in den Einstellungen verlinkt
- Web-Version lädt keine Google-Schriften mehr (Schrift ist eingebaut)

## v0.17.1 · Build 31
- Android: echte Werbung über AdMob aktiv (App „Flumm“, Anzeigenblöcke „Rettung“ und „Zwischen Runden“)
- iOS zeigt weiterhin Testanzeigen

## v0.17.0 · Build 30
- Abenteuer: 10 Welten mit 100 Leveln – jede Welt mit eigenen Inseln, Himmel und Eigenschaften
- Weltkarte zeigt alle Welten; die nächste liegt im Nebel, bis die vorige geschafft ist
- Hauptmenü: Welten wechseln alle 10 Sekunden im Kreis
- Tagesserie hat eine eigene Schaltfläche im Hauptmenü (🔥)
- Schlafendes Flumm kann nicht spielen – erst aufwecken
- App heißt jetzt „Flumm“
- Werbung über AdMob (zunächst Testanzeigen): Video für Weiterspielen, Münzen ×2 und Gratis-Medizin, ab und zu eine Werbepause nach Spielen
- Datenschutz-Abfrage für Werbung beim Start, änderbar in den Einstellungen

## v0.16.1 · Build 29
- Glibber-Polster neu: liegt jetzt als runde Glibber-Kuppel auf der Insel, Flumm sinkt sichtbar ein
- Polster wackelt leicht und federt beim Absprung

## v0.16.0 · Build 28
- Bewegliche Inseln neu gestaltet und an die jeweilige Welt angepasst
- Seitwärts: Insel mit schlagenden Flügeln
- Hoch und runter: Insel mit leuchtendem Kristall-Antrieb
- Sprung-Insel: Insel mit wackelndem pinkem Glibber-Polster
- Tutorial und Hilfe zeigen die neuen Inseln

## v0.15.2 · Build 27
- Zielhilfe berücksichtigt jetzt Sand (kürzer) und federnde Inseln (weiter)
- Eis: PERFEKT zählt erst, wenn Flumm stehen bleibt – wer runterrutscht, bekommt keins
- Vulkan: Hitze-Zähler startet nach dem Wiederbeleben neu
- Vulkan: Beim Aufladen hüpft Flumm nicht mehr weg – er blinkt rot als Warnung

## v0.15.1 · Build 26
- App läuft jetzt im Vollbild: Statusleiste (Uhr, Akku, Signal) und Navigationsleiste sind ausgeblendet – kurz vom Rand wischen holt sie zurück
- Kürzere Meldung bei neuen Maskottchen

## v0.15.0 · Build 25
- Neu: Maskottchen – Flumm in anderen Farben (unter Kostüme ganz oben)
- Mit Münzen: Himbeer, Zitrone, Blaubeere, Traube, Pfirsich, Katze, Frosch
- Exklusiv: Glücks-Flumm (Level 5), Sternen-Flumm (Level 10), Feuer-Flumm (10 Tage Serie), Zucker-Flumm (7 Tage Login), Gold-Flumm (5 Duell-Siege), Regen-Flumm (3 Duell-Niederlagen)
- Kostüme passen auf jedes Maskottchen; im Duell sieht dein Gegner dein Maskottchen

## v0.14.2 · Build 24
- Weltwechsel: Himmel blendet langsamer und weicher über (4 Sekunden)
- Wald: Bäume stehen jetzt auf den Hügeln statt in der Luft
- Welt-Name oben größer

## v0.14.1 · Build 23
- Jede Welt hat jetzt ihren eigenen Himmel und Hintergrund (Nebel im Moorwald, Tannen im Wald, Meer am Strand, Dünen, Berge, Vulkan mit Glut, Wolkenmeer …)
- Weicher Übergang beim Weltwechsel
- Oben in der Mitte stehen jetzt Welt und Eigenschaften

## v0.14.0 · Build 22
- Welten haben eigene Insel-Eigenschaften
- Eiswelt: Eis-Inseln sind rutschig – Flumm schlittert weiter und kann runterrutschen; Schnee-Inseln (neues Design) nur leicht
- Strand & Wüste: weicher Sand macht Sprünge etwas kürzer
- Kristallhöhle, Wolkenreich & Regenbogenland: federnde Inseln, Sprünge etwas weiter
- Vulkan: heiße Inseln – nach gut 2 Sekunden hüpft Flumm hoch
- Beim Weltwechsel steht dabei, was die neue Welt besonders macht

## v0.13.0 · Build 21
- Tagesserie zählt jetzt, sobald du den Tageslauf gespielt hast – kein Inselziel mehr
- Endlos & Tageslauf: alle 12 Inseln eine neue Welt mit eigenen Inseln und eigenem Himmel (Wiese, Strand, Wüste, Eiswelt, Kristallhöhle, Vulkan …)
- Endlos & Tageslauf werden mit der Zeit schwerer: größere Abstände, kleinere Inseln – bleibt aber machbar
- Krankes Flumm kann nicht spielen, bis es wieder fit ist
- Gesund werden: Medizin, Schlafen, Füttern (+8) und Streicheln (+3) helfen

## v0.12.0 · Build 20
- Tageslauf: Anzeige oben heißt jetzt „📅 Insel 3/5“ statt „Tag 3“
- Neu: Tagesserie 🔥 – schaffe jeden Tag 5 Inseln im Tageslauf
- Serienbonus: +2 Münzen je Serientag (max. +20)
- Meilenstein-Belohnungen bis Tag 30, danach jede Woche 40 Münzen
- Exklusiv über die Serie: Kostüm Goldkrone, Plattform Goldinsel, Hintergrund Polarlicht, Kostüm Champion
- Neue Übersicht „Tagesserie & Belohnungen“ im Spielmodus-Menü

## v0.11.1 · Build 19
- Tutorial erweitert: Spielziel, Herzen und Sterne
- Tutorial zeigt alle Insel-Arten mit Bild (normal, Schieber, Aufzug, Bröckel, Feder)
- Tutorial erklärt Erdbeeren und Münzen genauer
- Hilfe: Insel-Beschreibungen an die neuen Grafiken angepasst

## v0.11.0 · Build 18
- Alle 20 Plattformen neu gezeichnet: eigener Stil aus SNES-Pixel-Look und 3D-Tiefe, hochauflösend
- Feder, Aufzug, Metall-Schieber und Bröckel-Platte im selben Stil
- Erster Start: Flumm schaut nicht mehr aus dem Ei – erst beim Schlüpfen sichtbar
- Erster Start: FLUMM-Logo oben auf dem Ei-Bildschirm

## v0.10.2 · Build 17
- Flumm, Haus und Futterschale stehen jetzt sichtbar auf der Plattform statt an der Hinterkante
- Weiche Schatten unter Flumm, Haus und Schale

## v0.10.1 · Build 16
- Zuhause: Gesundheit-Balken jetzt unten über die volle Breite, Wachsen daneben bei den anderen Werten

## v0.10.0 · Build 15
- Neue Plattform-Grafiken: 17 Designs zum Freischalten (u. a. Stein, Moos, Kristall, Lava, Wüste, Ruine, Honig, Regenbogen)
- Spezial-Plattformen mit eigenem Look: Feder, Aufzug, Metall-Schieber, bröckelnde Platte
- Endlos-Modus wechselt alle 15 Plattformen das Biom
- Neuer Wert Gesundheit: Lange ohne Energie, Essen, Laune oder Sauberkeit macht Flumm krank
- Werte hängen zusammen: Müde → mehr Hunger und schlechtere Laune
- Warnhinweis im Zuhause, wenn etwas der Gesundheit schadet
- Gesund werden über Medizin oder Schlafen mit vollem Bauch
- Neues App-Symbol und Startbild

## v0.9.0 · Build 14
- Erste Android- und iOS-App (Capacitor)
- Zurück-Taste unter Android: schließt Fenster, pausiert das Spiel, im Hauptmenü beendet sie die App
- Vibration über native Haptik
- Schrift Baloo 2 jetzt eingebaut – funktioniert auch offline
- App-Symbol und Startbild mit Flumm

## v0.8.4 · Build 13
- PC/Tablet: Symbolleiste, Erdbeeren/Münzen und Flumm-Wolke rücken in eine gemeinsame, zentrierte Spalte

## v0.8.3 · Build 12
- Erdbeeren und Münzen werden jetzt im Hauptmenü angezeigt

## v0.8.2 · Build 11
- Pause, Ergebnis, Game Over: großer Hauptknopf und Symbol-Kacheln wie im Hauptmenü
- Kostüme und Gestalten gleich groß, Flumm darüber sichtbar – Kostüme lassen sich vor dem Kauf anprobieren
- Kostüme aus dem Hauptmenü kehren ins Hauptmenü zurück
- Zuhause mit ✕-Knopf
- Mond in der Sternennacht repariert
- Tutorial: Zustände und Stufen übersichtlich mit Symbolen

## v0.8.1 · Build 10
- Alle Fenster im gleichen Album-Look mit dezenterem, kleinerem Banner
- Hauptmenü-Knopf (≡) in allen Menüs, in der Pause und auf der Karte
- Versionsnummer auf hellem Hintergrund gut lesbar
- Flumms Zustand als schwebende Wolke statt Sprechblase

## v0.8.0 · Build 9
- Flumm schlüpft beim ersten Start aus einem Ei – und bekommt einen Namen
- Tutorial mit 10 Schritten (überspringbar, jederzeit wiederholbar)
- Hilfe zum Nachlesen: Springen, Inseln, Pflege, Wachstum, Modi, Duell
- Gestalten im gleichen Album-Layout wie die Kostüme, mit Album-Belohnung
- Sprechblase sitzt jetzt links oben neben Flumm

## v0.7.0 · Build 8
- Neue Spielmodi: Endlos, Tageslauf (1 Leben, jeden Tag neu) und Duell
- Duell: Strecke laufen, Code an Freunde schicken – sie spielen dieselbe Strecke gegen deinen Geist
- Album-Fenster für Zuhause, Gestalten und Kostüme – Farben passen sich dem gewählten Hintergrund an
- Flumms Zustand als Sprechblase neben Flumm, wackelt bei jeder Landung
- Spielen öffnet jetzt die Modus-Auswahl

## v0.6.0 · Build 7
- Musik: eigene Melodien für Hauptmenü, Spiel, glücklich, schlafen, krank und Game Over (in den Einstellungen und oben abschaltbar)
- Kostüm-Sammlung als Album: 3 Themenalben mit Fortschritt und Belohnung beim Vervollständigen
- Neue Kacheln mit großer Vorschau und Münz-Fortschrittsbalken (auch bei Gestalten)
- Zuhause neu: Symbol-Knöpfe für Füttern, Waschen, Ball spielen, Schlafen, Medizin, Kostüme
- Waschen: Flumm wird nach Leveln schmutzig
- Ball spielen: Flumm jagt einem Ball hinterher
- Tagesgeschenk mit 7-Tage-Serie
- Nach Super-Flumm: Pflegesterne mit Münzbelohnung
- Echte Erdbeeren im Napf und in den Leveln

## v0.5.0 · Build 6
- Zwei Währungen: Beeren (Futter) und Münzen (Gestalten, Kostüme, Medizin)
- Münzen liegen auf Inseln – jede Münze gibt es nur einmal
- Flumm hat jetzt Satt, Laune, Energie und kann krank werden
- Hungrig = weniger Sprungkraft, müde = langsameres Aufladen, schlecht gelaunt oder krank = verweigert manchmal den Sprung
- Schlafen und Aufwecken im Zuhause, Medizin bei Krankheit
- Flumm wächst nach Alter UND Pflege: Baby-Flumm, Flummi-Kind, Teen-Flumm, Super-Flumm – jede Stufe bringt einen Vorteil
- Alter und Zustand von Flumm im Hauptmenü
- Zielhilfe: normal, voll oder aus
- Flumm hüpft im Hauptmenü nicht mehr hinter den Schriftzug
- „Sonnyboy“ heißt jetzt „Sunnyboy“

## v0.4.0 · Build 5
- Neues Hauptmenü: großer Spielen-Knopf, Kacheln für Zuhause, Gestalten und Kostüme
- Ton, Zielhilfe und Neuigkeiten als kleine Symbole oben links
- Einstellungen oben rechts: Ton, Vibration, Zielhilfe, Spielstand löschen
- Neu: Gestalten – 5 Hintergründe und 6 Plattformen fürs Hauptmenü, mit Vorschau vor dem Kauf
- Roter Punkt am Neuigkeiten-Symbol nach jedem Update

## v0.3.1 · Build 4
- Echter Nebel über noch gesperrten Welten: zieht langsam, blendet weich aus
- Weiche Übergänge: Schneeflecken auf der Wiese, Grasbüschel im Schnee, verschneite Büsche an der Grenze
- Winter→Nacht: verschneite Hügel mit Tannen-Silhouetten vor dem Nachthimmel, Abenddämmerung
- Weltname als Banner oben, wechselt beim Scrollen
- Flumm verdeckt kein Banner mehr

## v0.3.0 · Build 3
- Neue Weltkarte im Abenteuer-Look mit Fluss, Brücke, Burg und Wanderweg
- Flumm hüpft auf deinem aktuellen Level
- Level-Karte zum Antippen mit Tipp, Sternen und „Los!“
- Alle Schaltflächen im Comic-Stil mit Feder-Animation
- Steinplatten halten jetzt 1,6 statt 0,95 Sekunden
- Pilz-Sprünge sind langsamer und schweben mehr
- Vorschau: Winterwelt und Nachtwelt

## v0.2.0 · Build 2
- Zielhilfe mit langer Flugbahn und Landepunkt
- Flumm-Zuhause: füttern, streicheln, wachsen
- Kleiderschrank mit 11 Kostümen
- Tropfen-Geldbeutel

## v0.1.0 · Build 1
- Erster spielbarer Prototyp mit 10 Leveln
