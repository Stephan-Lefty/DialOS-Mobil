[Deutsch](TODO.md) | [English](TODO.en.md)

# TODO – DialOS Mobil

> **Stand 22.11.2026 – 0.6.19 ist LIVE im Play Store. 🚀 Launch bestätigt.**
> Endgültig belegt durch Stephans Screenshot der **vollständigen
> öffentlichen Produktseite**: „DialOS Mobil", Entwickler „Stephan-Lefty",
> grüner **Installieren**-Knopf, **10+ Downloads**, „Aktualisiert am
> 14.11.2026", Kategorie Kommunikation. **Entscheidend: Stephan war dabei von
> Google abgemeldet** – eine abgemeldete Ansicht kann keinen Vorabzugriff
> zeigen (der bräuchte die Entwickler-Anmeldung), es war also zweifelsfrei
> die öffentliche Seite. Die „10+ Downloads" und der Installieren-Knopf gibt
> es ohnehin nur auf der echten öffentlichen Seite – damit ist auch der
> Vorabzugriff-Fehlalarm vom 16.11. endgültig vom Tisch.
> Darunter die beiden Einzelbelege, die schon vorher zusammenkamen:
>
> 1. **Console-Status „Veröffentlicht".** Aus Stephans Screenshot der
>    Einreichungs-Aktivität: **Einreichung 8**, Produktion, Bundle
>    **25 (0.6.19)**, „Vollständigen Roll-out starten", Quelle Play Console.
>    Änderungen gesendet: 14.11.2026, 16:43. Status: **Veröffentlicht – am
>    18.11.2026, 14:02** – vier Tage nach der Einreichung, innerhalb der
>    sieben Tage.
> 2. **Die öffentliche Store-Seite löst auf – anonym abgerufen.**
>    `details?id=org.dialos.mobil` liefert den Seitentitel „DialOS Mobil –
>    Apps bei Google Play", keine „nicht gefunden"-Fehlerseite. Wichtig: Der
>    Abruf lief **ohne Anmeldung**. Genau das schließt den Fehlalarm vom
>    16.11. aus (siehe Eintrag unten: damals war die sichtbare Seite nur
>    **Vorabzugriff**, der eine Entwickler-Anmeldung braucht). Eine nur im
>    Test befindliche App liefert anonym „nicht gefunden" – dass die Seite
>    ohne Login den App-Titel zeigt, ist öffentliche Verfügbarkeit.
>
> **Die kurze Irritation (im Store „noch nicht zu finden") war nur die
> Suchindizierung.** Beim allerersten Produktions-Release hinkt die Suche der
> Freigabe nach; die App ist über den Direktlink schon da und taucht in der
> Suche von selbst nach. Direktlink für die Readme/zum Teilen:
> `https://play.google.com/store/apps/details?id=org.dialos.mobil`
>
> **Der Console-Stand kam aus Stephans Screenshot** – die Browser-Steuerung
> war an diesem Nachfasslauf wieder nicht verbunden (gleiche
> Tab-Gruppen-Störung); die öffentliche Store-Seite selbst ist per anonymem
> Direktabruf geprüft. Letzte 100-%-Gewissheit gäbe der Produktions-Block in
> der Console (zeigt den Release als „live"/„wird eingeführt") – aber der
> anonyme Treffer ist bereits der aussagekräftigere Beleg als am 16.11.
>
> **Damit ist der ganze Veröffentlichungs-Faden geschlossen:**
> Produktionszugriff genehmigt (14.11.), Release 0.6.19 eingereicht (14.11.),
> veröffentlicht (18.11.), Store-Seite live (bestätigt 22.11.). Nächster
> unabhängiger Hebel ist der 16-KB-Fix für 0.6.20 (Stichtag 1.2.2027, siehe
> unten).
>
> **Offene Folgepunkte (unverändert, nur Erinnerung, nicht von selbst
> anstoßen):** Zweig `nach-der-testphase` (Punkt 2, unterscheidbare
> Vorschläge) darf nach `main`. Der **Übungsmodus** ist entworfen
> (`docs/uebungsmodus-entwurf.md`, größter Hebel der offenen Punkte). **Die
> Null am Anfang** – zweimal gemeldet – wartet auf eine Messung und auf die
> Antwort des Melders, ob sie auch bei langsamem Sprechen auftritt.

> **Stand 14.11.2026 – der Produktionszugriff ist GENEHMIGT. 🎉** Im
> Dashboard (Konto-Platz u/2) steht im Produktions-Block jetzt grün:
> „Glückwunsch! Deine App hat jetzt Produktionszugriff bei Google Play. Du
> hast Produktionszugriff bei Google Play für deine App beantragt und dieser
> wurde jetzt genehmigt." Beantragt am 12.11. um 11:28, genehmigt binnen rund
> zwei Tagen – deutlich innerhalb der angekündigten „bis zu sieben Tage". Die
> Mail an den Kontoinhaber (info@stephanphoto.berlin) sollte das bestätigen.
>
> **Die Sorge hat sich nicht bewahrheitet.** Der befürchtete Ablehnungsgrund
> „nicht ausreichend verwendet" (null aktive Nutzer, weil die App als
> Vordergrunddienst bewusst selten geöffnet wird) ist nicht gekommen. Die
> Nutzungs-Erklärung in Teil 1 des Antrags hat getragen – der Satz, der dort
> als der wichtigste des ganzen Antrags markiert war.
>
> **Noch am 14.11. hat Stephan den Produktions-Release 0.6.19 eingereicht –
> der Launch ist angestoßen. 🚀** Ablauf in der Console: alle Länder/Regionen
> ausgewählt (177 + „Rest der Welt"), dann den Produktions-Release mit dem
> schon vorhandenen Bundle 25 (0.6.19) angelegt, Versionshinweise gesetzt und
> zur Prüfung eingereicht. „Verwaltete Veröffentlichung" ist **aus**, Rollout
> **100 %** – die App geht also nach Googles Freigabe **automatisch live**,
> ohne weiteren Klick. Google nennt „in der Regel bis zu 7 Tage" (konservative
> Obergrenze für die erste Produktions-Prüfung; die Test-Releases kamen in
> unter einer Stunde zurück). Weil die Länder-Änderungen vorher schon einzeln
> in die Prüfung gegangen waren, wurde die laufende Prüfung beim Einreichen des
> Release abgebrochen und als **eine gemeinsame** neu gestartet – richtig so.
>
> **Ein Fehler stand im Weg und wurde bewusst übergangen: die
> 16-KB-Speicherseiten.** Die Vorschau meldete „Deine App unterstützt keine
> Speicherseiten mit 16 KB" als **Fehler** (nicht nur Warnung). Das ist aber
> **kein Prüfungs-Stopper**: Googles Hilfeseite nennt den **1. Februar 2027**
> als harte Grenze, und das Konto hat dafür eine **Verlängerung („Extension
> granted")**. Also „Trotzdem fortfahren" geklickt – 0.6.19 wird deswegen
> nicht abgelehnt. Die Behebung ist eine eigene Aufgabe für 0.6.20, siehe
> unten unter „Offen → Dringend".
>
> **Browser-Steuerung wieder ausgefallen** (die Tab-Gruppe fiel wie beim
> letzten Lauf jedes Mal heraus). Der Stand ist aus zwei Screenshots von
> Stephan abgelesen, nicht selbst in der Console navigiert.
>
> **Offene Folgepunkte (nur Erinnerung, nicht von selbst anstoßen):** Der
> Zweig `nach-der-testphase` (Punkt 2, unterscheidbare Vorschläge) darf jetzt
> nach `main`. Der **Übungsmodus** ist entworfen
> (`docs/uebungsmodus-entwurf.md`, größter Hebel der offenen Punkte). **Die
> Null am Anfang** – zweimal gemeldet – wartet auf eine Messung und auf die
> Antwort des Melders, ob sie auch bei langsamem Sprechen auftritt.

> **Stand 12.11.2026 – der Produktionszugriff ist beantragt (11:28 Uhr).**
> Nachdem die vierzehn Tage voll waren (alle drei Bedingungen
> durchgestrichen, Konto-Platz u/2), hat Stephan den Antrag gestellt. Das
> Dashboard bestätigt: „Wir haben deine Anfrage auf Produktionszugriff
> erhalten. Deine Angaben werden geprüft. Wir informieren den Kontoinhaber
> per E-Mail über das Ergebnis. Dies dauert in der Regel bis zu sieben Tage,
> manchmal aber auch länger." Produktion steht weiter auf „Inaktiv", bis die
> Freigabe kommt.
>
> **Die Freitexte in Teil 3** (300-Zeichen-Limit je Feld) wurden live
> gekürzt: Feld 1 zählt die Test-Änderungen auf (Verstummen behoben,
> Stimmschutz, Startansage, unterscheidbare Vorschläge – Punkt 2 gehört hier
> hin –, Erkennung bei lautem Sprechen/Auslandsnummern, alles durch Tests
> abgesichert); Feld 2 begründet die Reife (0.6.19 im Einsatz, Fehler
> behoben, 101 Tests grün, Lint sauber, bekannte Grenzen dokumentiert). Die
> ausführlichen Fassungen stehen weiter in
> `docs/produktionszugriff-fragen.md`.
>
> **Nächster Schritt: auf Googles Mail warten.** Sie geht an den
> Kontoinhaber. Kommt die Freigabe, kann der erste Produktions-Release raus;
> wird abgelehnt, nennt Google den Grund (wahrscheinlichster Angriffspunkt
> wäre „nicht ausreichend verwendet" – dagegen steht die Nutzungs-Erklärung
> aus Teil 1). Nicht von selbst anschieben, erst auf die Antwort reagieren.
>
> **Die Antworten in `docs/produktionszugriff-fragen.md` sind noch gültig**
> – gegengelesen, der Stand stimmt. Ein Punkt ist jetzt entschieden: Der
> Zweig **`nach-der-testphase` ist weiterhin nicht in `main`**. Damit zählt
> Punkt 2 (unterscheidbare Vorschläge bei gleich klingenden Namen) **zu
> Teil 3** als „daraus abgeleitete Änderung", nicht zu Teil 1. In Teil 1,
> Frage 2 steht er in der Aufzählung der im Test erprobten Änderungen – den
> einen Halbsatz dort beim Ausfüllen weglassen, sonst widerspricht sich der
> Antrag. Der Hinweis im Dokument (unter Frage 2 und ganz unten) sagt genau
> das. Alles andere – die Nutzungs-Erklärung in Teil 1 als wichtigster Satz,
> „schwierig" bei der Testersuche, die konservative Installations-Schätzung –
> bleibt wie beschrieben.
>
> **Antrag stellt Stephan selbst** – ein Schritt nach außen. Beim Ausfüllen
> die Freitexte nur bestätigen, die Nutzungs-Erklärung nicht kürzen, keine
> echten Namen.
>
> **Danach warten (nur zur Erinnerung, nicht jetzt tun):**
> `nach-der-testphase` darf nach `main` (Punkt 2, zehn Tests); der
> **Übungsmodus** ist
> entworfen (`docs/uebungsmodus-entwurf.md`, größter Hebel der offenen
> Punkte); **die Null am Anfang** – zweimal gemeldet – wartet auf eine
> Messung und auf die Antwort des Melders, ob sie auch bei langsamem
> Sprechen auftritt.

> **Stand 05.11.2026 – die 14 Tage sind noch nicht voll, niemand ist
> ausgestiegen.** In der Console abgelesen: „12 Tester für **7
> zusammenhängende Tage** angemeldet", die dritte Bedingung noch nicht
> durchgestrichen, der Knopf „Produktionszugriff beantragen" ausgegraut.
> Der Zähler lief von 4 (01.11.) sauber auf 7 (05.11.) – genau ein Tag pro
> Tag, bei durchgehend 12 Testern. Die vierzehn Tage laufen seit dem 28.10.
> und werden darum erst **um den 11.–12.11.2026** voll (Googles Zähler
> hinkt dem Kalender einen Tag nach). Dieser Termin war rund eine Woche zu
> früh – nur noch etwa eine Woche Geduld, kein Aussteiger.
>
> **Googles Fragen vorab gelesen und beantwortet** – in
> `docs/produktionszugriff-fragen.md`. Der Antrag verlangt drei Teile
> (geschlossener Test, deine App, Produktionsbereitschaft), alles Freitext;
> die Entwürfe liegen bereit, damit die Einreichung an einem Stück gelingt.
>
> **Die offene Frage vom 27.10. ist geklärt: Sieht Google echte Nutzung?**
> Zweigeteilt. Die automatische 14-Tage-Hürde zählt **Anmeldung, nicht
> Öffnen** – die Null bei den aktiven Nutzern sperrt den Antrag also nicht,
> die Hürde öffnet sich ~12.11. ganz von selbst. Die anschließende
> **manuelle Prüfung** gewichtet die Nutzung aber sehr wohl: „nicht
> ausreichend verwendet" ist ein ausdrücklicher Ablehnungsgrund, und Teil 1
> fragt direkt nach der Funktionsnutzung. Das eigentliche Risiko ist ein
> Prüfer, der nur die Engagement-Kurve sieht. Gegenmittel: Die Fragen sind
> Freitext – der Antragsentwurf erklärt die seltene Öffnung als
> **Entwurfsziel** (Hintergrunddienst, der auf das Aktivierungswort
> wartet) und belegt echte Nutzung über die konkreten Rückmeldungen. Der
> Nutzungs-Absatz in Teil 1 ist der wichtigste Satz des Antrags.
>
> **Antrag stellt Stephan selbst** – ein Schritt nach außen. Vorbereitet
> ist alles; der Klick wartet auf den Tag, an dem die dritte Bedingung
> durchgestrichen ist.

> **Stand 01.11.2026 – 0.6.19 ist eingereicht und in Googles Prüfung.** Der
> Stichtag vom 28.10. hält: Heute gebaut, versionCode 25, versionName
> 0.6.19 (im Bundle-Manifest nachgesehen, nicht geglaubt), 101 Tests grün,
> Lint grün. Das AAB (53 MB) liegt unter
> `app/build/outputs/bundle/release/app-release.aab`.
>
> **Die 14-Tage-Uhr läuft weiter.** Am 01.11. in der Console abgelesen:
> „12 Tester für 4 zusammenhängende Tage" – kein Aussteiger, die Frist ist
> nicht neu gestartet. Beide Häkchen stehen (geschlossener Test
> veröffentlicht, 12 Tester angemeldet).
>
> **Wie es lief:** Stephan hat das 53-MB-Bundle hochgeladen (das
> Browser-Werkzeug nimmt nur 10 MB). Es lag danach aber **nur in der
> Mediathek** (Status „Inaktiv") und war keinem Track zugeordnet –
> „hochgeladen" ist eben nicht „eingereicht". ClaudIA hat es an den
> Alpha-Track gehängt, die Versionshinweise gesetzt (354 Zeichen, im
> `<de-DE>`-Block) und zur Prüfung an Google gesendet. Die einzige Warnung
> war die bekannte, unkritische: keine Debug-Symbole für den nativen Code.
>
> **Was noch offen ist:** Sobald Google freigibt (bisher je unter 30 Min.),
> die universelle APK ans GitHub-Release (**beide Dateinamen**, mit Nummer
> und ohne) und die beiden dialos.org-Seiten samt Strichcode nachziehen.
>
> **Was 0.6.19 bringt:** die Reparatur gegen das Verstummen der App samt
> Vibrationsmeldung, der Schutz der eingestellten Stimme, und die
> erweiterte Startansage, die auch „Nummer wählen" nennt.
>
> **Nicht mit ausgeliefert:** Der Zweig `nach-der-testphase` (Punkt 2 der
> Praxis-Rückmeldung, unterscheidbare Vorschläge) bleibt liegen und wird
> **nach** den vierzehn Tagen zusammengeführt, nicht heute.

> **Stand 26.10.2026 – 0.6.18 ist draußen und überall nachgezogen.** Google
> gab sie am 24.10. um 17:13 frei; am 26.10. folgten das GitHub-Release mit
> beiden Dateinamen und beide dialos.org-Seiten samt Strichcode. Die
> Mail an die Testpersonen (`docs/mail-0.6.18.md`) kann raus.
>
> **Wie es dazu kam:** Der 24.10. begann
> mit der Freigabe, „0.6.17 in den geschlossenen Test zu geben", und endete
> woanders: 0.6.17 war längst draußen (seit 05.10., Installationsbasis
> 90 %), dafür kam ein Fehler ans Licht, der im Repo saß. Die Korrekturen
> vom 07.10. trugen keine neue Versionsnummer und waren deshalb **nie bei
> einer Testperson**. Sie heißen jetzt 0.6.18 (versionCode 24), sind
> eingereicht und gehen als vollständiger Roll-out raus – Update-Größe für
> die Testpersonen: 144 KB.
>
> **Drei Dinge, die daraus zu merken sind:**
>
> 1. **Wer am App-Code etwas ändert, erhöht den `versionCode` im selben
>    Commit.** Sonst entstehen zwei Programme mit demselben Namen, und das
>    Änderungsprotokoll behauptet Verbesserungen, die niemand hat.
> 2. **Die Testerliste gehört in genau einen Track.** Sie hing auch im
>    internen Test, und der lieferte 0.6.2 vom 20.08. Wer sich dort
>    angemeldet hat, bekommt geschlossene Tests gar nicht – Googles Regel,
>    nachgelesen. Die Liste ist entfernt, der Track steht auf inaktiv.
> 3. **Die Console ist die Wahrheit, nicht dieses TODO.** Beides stand hier
>    wochenlang falsch. Vor jeder Aussage über Fassungen nachsehen.
>
> **Offen und naheliegend:** Sobald Google 0.6.18 durchlässt, gehört die
> neue universelle APK ans GitHub-Release, sonst liefert der Strichcode
> weiter 0.6.17 ohne die Korrekturen. Und der Strichcode auf den
> dialos.org-Seiten ist seit dem 19.10. liegengeblieben; die Datenbank
> läuft wieder (HTTP 200 am 24.10. nachgeprüft).
>
> **Testpersonen:** 15 Mailadressen, 10 im Test angemeldet, **5 monatlich
> aktive Geräte**. Am 24.10. hat Stephan alle noch einmal angeschrieben.
> Einzelheiten unter „Testpersonen über Selbsthilfeverbände".
>
> **Beide Messungen sind durch, 0.6.17 ist nicht mehr gesperrt.** Die
> Auslandsnummer kommt vollständig an, und die Sprechweise ist geklärt:
> Lautes Sprechen ist die Ursache, die Entfernung nicht. Beides steht
> unter „Dringend", die Zahlen in `NummerMitEinleitungTest`.
>
> Wer hier wieder einsteigt, hat zwei Anknüpfungspunkte. Der leichtere:
> den Hinweis zur Sprechweise in die Prüfliste für die Testpersonen
> übernehmen – er steht inzwischen in der App und in beiden READMEs, aber
> nicht dort. Der wichtigere: das Galaxy A14 einer Testperson, das die App
> anderthalbmal täglich abräumt. Dort ist die Akku-Ausnahme geklärt (sie
> ist gesetzt und reicht nicht), offen sind Samsungs zusätzliche
> Sparmechanismen – und die brauchen zuerst ihre Android-Version.
>
> Ein Entwurf liegt dort auch noch nicht: Eine kurze Mail mit dem Angebot
> eines **Telefonats** statt einer weiteren Bitte. Sie kann die Einstellung
> nicht selbst vornehmen, sie braucht sehende Hilfe – eine vierte Mail mit
> einer Aufgabe wäre die falsche Antwort darauf.
>
> **Zum Einordnen neuer Rückmeldungen:** Die Testpersonen wechseln gerade
> auf **0.6.18** (Installationsbasis am 26.10.: 37,5 %). Wer noch nicht
> aktualisiert hat, sitzt auf 0.6.17 oder älter – bei 0.6.14 mit dem
> Selbstauslöser, dem
> ungefragten Lauterstellen und dem Absturz nach jedem Update. Was in
> dieser Zeit gemeldet wird, ist womöglich längst behoben. Immer zuerst
> die Fassung prüfen, dann den Befund.

## Testpersonen über Selbsthilfeverbände (Stand 06.10.2026)

- [x] **Der bvkm hat die App aufgenommen – 25.11.2026.** „Wir haben die
      App unter TIPPS in unsere App bvkm.aktiv aufgenommen." Der
      Bundesverband für körper- und mehrfachbehinderte Menschen war einer
      der fünf Verbände, die am 06.10.2026 angeschrieben wurden – also
      **sieben Wochen** zwischen Anfrage und Ergebnis.

      **Das ist der erste Kanal, über den die App Menschen erreicht, die
      uns nicht kennen.** Alles bisher lief über Direktkontakt: die
      Testpersonen über das Formular, die Rückmeldungen über
      kontakt@dialos.org, die Leser des Donaukuriers über einen Beitrag,
      den Stephan selbst geschrieben hat. Hier empfiehlt zum ersten Mal
      jemand anderes.

      Bemerkenswert daran: Der bvkm arbeitet mit **körperlich** behinderten
      Menschen, nicht mit blinden. Die App ist bisher fast ausschließlich
      über die Blindheit gedacht und beschrieben worden – die motorische
      Seite stand immer daneben, aber nie im Mittelpunkt. Wer über
      bvkm.aktiv kommt, kommt vermutlich wegen des Widgets und der großen
      Flächen, nicht wegen des Aktivierungsworts.

      **Daraus zwei Dinge, die sich lohnen:**

      - Für die nächsten Neuigkeiten auf dialos.org verwerten (Stephans
        Vorschlag vom 25.11.).
      - Bei Rückmeldungen, die ab jetzt hereinkommen, **nicht mehr
        automatisch Blindheit voraussetzen.** Wer über diesen Weg kommt,
        sieht den Bildschirm womöglich gut und kann ihn nur nicht
        bedienen. Das ändert, welche Rückfrage sinnvoll ist.

- [x] **NAKOS angeschrieben und eine Empfehlung erhalten.** Die Nationale
      Kontakt- und Informationsstelle zur Anregung und Unterstützung von
      Selbsthilfegruppen hat fünf bundesweit tätige Verbände benannt, die
      zu „Sehbehinderung" und „motorische Einschränkungen" arbeiten.

- [x] **Am 06.10.2026 alle fünf angeschrieben**, einzeln statt als
      Verteiler. Die Anschriften stehen bewusst nicht hier – sie sind
      zwar öffentlich, aber das Repo bleibt frei von echten Adressen.
      Angeschrieben wurden: BFS (Düsseldorf), DBSV (Berlin), BEBSK
      (Berlin/Rietberg), ABiD (Berlin), bvkm (Düsseldorf). Die
      Mailadressen wurden gegen NAKOS **und** die jeweiligen
      Verbandsseiten geprüft; bei zweien wich NAKOS ab.

- [x] **Nachgefasst am 24.10.2026** – Stephan hat alle noch einmal
      angeschrieben.

- [ ] **15 Mailadressen zusammen, aber nur 10 testen (Stand 24.10.2026).**
      Fünf sind also erreicht und doch nicht dabei. Die Zahl „10" ist
      bisher Stephans Eindruck, keine Messung – nachzusehen in der Console
      unter *Testen und veröffentlichen → Geschlossener Test* (wie viele
      die Einladung angenommen haben) und bei *Neueste Releases und
      Bundles* (Installationsbasis). Erst danach lässt sich sagen, ob die
      fünf nicht wollen oder nicht konnten.

      **Der wahrscheinlichste Grund ist nicht Desinteresse.** Die
      Einladung zum geschlossenen Test verlangt, einen Link mit *demselben
      Google-Konto* zu öffnen, mit dem das Telefon angemeldet ist, und
      dort zuzustimmen. Für jemanden, der den Bildschirm nicht sieht, ist
      das die größte Hürde des ganzen Vorgangs – größer als die App
      selbst, die ja gerade dafür gebaut ist, ohne Blick auf den Schirm zu
      laufen.

      **Seit dem 10.10. gibt es den Weg daran vorbei:** der Direkt-Download
      per Strichcode, ohne Konto, ohne Einladung, ohne Zustimmung. Das ist
      für diese fünf der naheliegende zweite Versuch.

- [x] **Erledigt am 24.10.2026, aber anders als gedacht.** Der Punkt hieß
      „0.6.17 in den geschlossenen Test geben" und stützte sich darauf, die
      zehn liefen auf 0.6.14. Beides war falsch: 0.6.17 ist seit dem
      05.10., 17:47 draußen, Installationsbasis 90 %. Ausgeliefert wurde
      stattdessen **0.6.18**, weil die Korrekturen vom 07.10. nie eine
      eigene Versionsnummer bekommen hatten. Alles dazu im Kopf dieser
      Datei und in `docs/veroeffentlichung.md`.

- [ ] **Mail zur 0.6.18 liegt fertig** in
      [docs/mail-0.6.18.md](mail-0.6.18.md) – Betreff und Text zum
      Kopieren, dazu die Begründung für den Aufbau. **Erst verschicken,
      wenn Google durch ist**, sonst sucht jemand ein Update, das es noch
      nicht gibt. Sie hat zwei Teile: der Einschalt-Hinweis für die, die
      die App schon haben, und die Anmeldung am Handy für die fünf, die
      noch nicht dabei sind. Der Direkt-Download steht bewusst nur als
      Notausgang drin – wer so installiert, zählt für Googles Zwölf nicht
      mit.

- [x] **Erledigt am 26.10.2026: 0.6.18 ist überall angekommen.** Google
      gab sie am 24.10. um 17:13 frei. Release `v0.6.18` mit beiden
      Dateinamen, Webseiten 720/721 auf die neue Fassung gezogen,
      Strichcodes erneuert. Von außen nachgeprüft: Die Datei hinter dem
      README-Strichcode und die Prüfsumme auf der Webseite sind dieselbe
      (`efeb395d…5a24`), und beide Bilder lesen sich als die versionsfeste
      0.6.18-Adresse. Neu dafür: `website/dialos_seite_fassung.py` – es
      tippt die Prüfsumme nicht ab, sondern holt die Datei und rechnet
      selbst nach.

- [ ] **Vorher klären, was neue Testpersonen bekommen sollen.** Zurzeit
      liegt im Store 0.6.14 vom 21.09., im Repo 0.6.17. Wer sich jetzt
      meldet, darf nicht auf der alten Fassung landen – sonst beginnt
      dasselbe Missverständnis wie bei der ersten Testperson von vorn.

## Verteilung außerhalb des Play Stores (Stand 06.10.2026)

- [x] **Direkt-Download auf dialos.org.** Zwei Seiten, deutsch und englisch,
      inzwischen zu vollen App-Seiten ausgebaut: **`/dialos-mobil/` (ID 720)
      und `/en/dialos-mobil/` (ID 721)**. Angelegt mit
      `website/dialos_seite.py`, umbenannt und ausgebaut mit
      `dialos_seite_ausbauen.py`. Die ersten Slugs
      (`/dialos-mobil-herunterladen/`, `/en/download-dialos-mobil/`) sind tot
      – am 06.10.2026 nachgeprüft: HTTP 404, keine Weiterleitung. Falls
      irgendwo noch darauf verlinkt wird, muss das weg.
- [x] **Im Menü verlinkt** – „Sprachsteuerung" → „DialOS Mobil" (Menü 7,
      Elterneintrag 35, Platz 3), gesetzt mit
      `website/dialos_seite_verlinken.py`. Nötig war das, weil Menü 7
      `auto_add = False` hat; neue Seiten hängen dort also in keinem Menü,
      solange niemand den Eintrag anlegt. Dazu Verweise auf beiden
      Startseiten (2 und 135).
- [x] **Die Datei liegt als GitHub-Release** (`v0.6.17`), nicht in der
      Mediathek. Es ist die **„Signierte universelle APK" aus der Play
      Console**, nicht unser eigener Build – nachgeprüft: `CN=Android,
      O=Google Inc.`, Zertifikat-SHA-256 `4219a932…77b0`. Nur damit lässt
      sich zwischen Webseiten- und Store-Installation wechseln, ohne zu
      deinstallieren. Sie steht im Bundle-Explorer bereit, auch wenn das
      Bundle nur ein Entwurf ist.
- [ ] **Das ist die erste öffentliche Verbreitung der App** – bisher kam man
      nur über die Einladung zum geschlossenen Test heran. Stephans
      Entscheidung vom 05.10.2026: durchziehen, auch wenn es noch keine 1.x
      ist. Die Seiten sagen das offen („Das ist eine Testfassung").
- [ ] **Noch nicht gemessen:** wie viele Gerätemodelle durch das Weglassen
      von x86_64 wegfallen. Bei NaturlustTrailGuide waren es 8 von 19.171,
      hier dürfte es weniger sein, weil die App ohnehin Telefonie-Hardware
      voraussetzt. Steht beim nächsten Einreichen auf der Prüfseite.
- [x] **Installationsanleitung auf beiden Seiten** – 06.10.2026, auf
      Stephans Frage hin. Vorher stand da ein Satz, und die Prüfsumme kam
      mit `sha256sum` daher – einem Befehl, den es auf dem Telefon gar
      nicht gibt, obwohl die Seite genau dort aufgerufen wird. Werkzeug:
      `website/dialos_seite_anleitung.py`. Fünf Schritte, eine Liste der
      Fehlermeldungen samt Bedeutung, und der Hinweis, dass die Anleitung
      sich an eine helfende Person richtet – das Installieren ist der
      einzige Teil, der Blicke auf den Bildschirm verlangt, und die
      Zielgruppe der App sind Menschen, die genau das nicht können.
- [x] **Alle Gerätetexte nachgesehen, nicht erinnert.** Dialogtexte mit
      `aapt2 dump resources` aus dem `GooglePackageInstaller` des Testgeräts
      (Motorola edge 50 neo, Android 16), deutsche und englische Fassung aus
      derselben Datei – deshalb passt die englische Seite zu einem
      englischsprachigen Telefon. Der Einstellungsbildschirm per
      `uiautomator`-Abzug: die Settings-Ressourcen sagen dort
      „Zugelassen/Nicht zugelassen", **angezeigt** wird aber
      „Zulässig/Nicht zulässig". Wer das nachbaut, glaubt dem Abzug, nicht
      der Ressourcendatei.
- [x] **Strichcode im README** – 10.10.2026, auf Stephans Vorschlag, nach dem
      Vorbild von HANDYHelfer. Er zeigt auf
      `releases/latest/download/DialOS-Mobil.apk`. Erzeugt mit
      `qrencode -s 10 -m 2 --foreground=1F6FB5` – dieselben Maße wie bei
      HANDYHelfer (410 px), nur in `dialos_blue` statt in der gemeinsamen
      Leitfarbe, weil DialOS seine Logofarbe hat. Zurückgelesen mit
      `zbarimg`, nicht nur angesehen.

      **Daran hängt eine Pflicht für jedes künftige Release:** Eine der
      angehängten Dateien muss `DialOS-Mobil.apk` heißen, ohne Nummer –
      GitHub kennt für `latest/download/` keine Platzhalter. Fehlt sie,
      läuft der Strichcode auf eine 404-Seite, und zwar lautlos. Der
      Ablauf samt Prüfbefehl steht in
      [docs/veroeffentlichung.md](veroeffentlichung.md) unter „Die Datei auf
      GitHub".

      **Warum die Webseite trotzdem versionsfest verlinkt:** Sie
      veröffentlicht daneben eine SHA-256-Summe. An einem „latest"-Link
      wäre die beim nächsten Release falsch, und eine falsche Prüfsumme ist
      schlimmer als keine. Der Strichcode gibt deshalb bewusst keine mit und
      verweist für den Vergleich auf die Seite.

- [ ] **Strichcode auf die beiden dialos.org-Seiten – Werkzeug fertig, Lauf
      steht aus.** `website/dialos_seite_strichcode.py` ist gebaut und im
      Probelauf durch (24.10.2026): Es liest die Adresse aus dem
      Download-Knopf der Seite, holt die Datei, vergleicht ihre Prüfsumme
      mit der auf der Seite, erzeugt den Strichcode und liest ihn mit
      `zbarimg` zurück. Der Schreiblauf wurde ClaudIA von der
      Berechtigungsprüfung gesperrt:

      ```
      cd "/mnt/raid/eigene Daten/GitHub/Stephan-Lefty/DialOS-Mobil/website" && python3 dialos_seite_strichcode.py --schreiben
      ```

      **Der Kniff, den man beim Nachbauen übersehen würde:** Die Adresse
      steht nicht als Konstante im Werkzeug, sondern wird aus dem Knopf der
      Seite gelesen. Damit kann der Strichcode gar nicht etwas anderes
      liefern als der Knopf daneben – nicht weil jemand daran denkt,
      sondern weil es keine zweite Quelle gibt. Nach einem Release also:
      Seite aktualisieren, Werkzeug noch einmal laufen lassen, fertig.

      Dort ist er sogar nützlicher als im Repo: Die Installationsanleitung
      richtet sich an eine helfende Person, und die liest die Seite oft am
      Rechner, während das Telefon in der Hand liegt. Genau dafür ist ein
      Strichcode da.

      **Er darf dort nicht auf `latest` zeigen.** Auf der Seite steht
      direkt daneben eine SHA-256-Summe. Ein Strichcode auf
      `latest/download/` würde beim nächsten Release eine andere Datei
      liefern, als die Prüfsumme auf derselben Seite beschreibt – die Seite
      würde sich selbst widersprechen, und zwar an der einen Stelle, die
      zum Prüfen gedacht ist. Also auf die versionsfeste Adresse, dieselbe,
      die `APK_URL` in `dialos_seite_ausbauen.py` schon trägt.

      **Daraus folgt, wo er erzeugt wird:** im Seitengenerator, nicht als
      Bild von Hand. `APK_URL`, `SHA256` und `VERSION` stehen dort pro
      Release beieinander; der Strichcode gehört als vierter Wert dazu und
      wird bei jedem Release mit erzeugt. Ein handgemaltes Bild würde beim
      zweiten Release vergessen.

      Dreierlei ist beim Bauen zu beachten:

      - **Das Bild in die Mediathek**, nicht von `raw.githubusercontent.com`
        einbinden. Sonst holt jeder Seitenaufruf ein Bild bei GitHub – ein
        Fremdaufruf auf einer Seite, deren Besucher gerade Wert auf
        Datenschutz legen. Weg: `POST /wp/v2/media` mit
        `Content-Disposition`, Zugang über `wp_zugang.py`.
      - **Der sichtbare Link muss daneben stehen bleiben.** Einem blinden
        Besucher nützt der Strichcode nichts; er ist für die helfende
        Person. Der Alternativtext sagt deshalb, was er tut, nicht dass er
        ein Strichcode ist – Vorbild ist die Formulierung im README.
      - Werkzeug passend zur Reihe benennen:
        `website/dialos_seite_strichcode.py`. Seiten-IDs 720 (deutsch) und
        721 (englisch).

- [ ] **Androids Entwicklerbestätigung liegt schon auf dem Gerät.** Beim
      Auslesen am 06.10.2026 mitgefunden: `cannot_install_app_blocked_title`
      („App-Entwickler nicht überprüft"), `install_without_verifying` und
      eine Variante `…_fail_closed_…` – lässt sich der Entwickler nicht
      prüfen, wird blockiert, nicht durchgelassen. In Deutschland greift es
      noch nicht, die Mechanik ist aber ausgeliefert. **Die Prüfung braucht
      Internet** – diese App hat nicht einmal die INTERNET-Berechtigung und
      wäre dann nur mit Netz installierbar. Vor jeder Aussage zum
      Direkt-Download neu prüfen, ob das Regime inzwischen greift.

## Offen

### Dringend

- [ ] **Tonwahl-Ziffern werden beim Wählen weggeworfen – gefunden am
      25.11.2026.** Ein blinder Leser des Donaukurier-Beitrags fragt, ob
      die App in einem laufenden Gespräch auf Zuruf eine Menüziffer
      wählen kann: „Ist ja auch unbedingt notwendig, weil ich sonst schon
      beim Tonband hängen bleibe."

      **Auf Zuruf im Gespräch: nein, und das lässt sich nicht beheben.**
      Während eines Anrufs gehört das Mikrofon der Telefonie, die App
      hört nichts (`DialogState.CALLING -> Unit`). Töne in ein laufendes
      Gespräch zu senden, ist zudem der Standard-Telefon-App
      vorbehalten.

      **Was dagegen ginge und heute nicht geht:** Rufnummern dürfen
      Wählpausen und Ziffern enthalten – Komma für eine kurze Pause,
      Semikolon für „warten bis bestätigt wird". Wer seine Bank immer über
      Taste 2 erreicht, könnte das einmal im Kontakt hinterlegen
      (`+4312345,,2`), und das Telefon sendet den Ton von selbst.

      **DialOS Mobil schneidet das weg.** In `VoiceService` wird die
      Nummer mit `PhoneNumberUtils.normalizeNumber` aufbereitet, der
      Ersatzweg filtert auf `isDigit() || it in "+*#"`. Komma und
      Semikolon überleben beides nicht. Wer eine solche Nummer im
      Adressbuch stehen hat, bekommt von dieser App **nur den vorderen
      Teil gewählt** – ohne Hinweis, dass etwas fehlt.

      Das ist dieselbe Art stiller Verlust wie die verschluckte Sieben:
      Es bleibt eine gültig klingende Nummer übrig.

      **Zu bauen wäre es klein**, aber es liegt im Wählpfad, also der
      heikelsten Stelle der App: Die Aufbereitung müsste `,` und `;`
      durchlassen, ohne die Leerzeichen-Behebung von 0.6.0 zu
      beschädigen. Gehört in eine eigene, testbare Funktion (Vorbilder:
      `StimmenWahl`, `Unterscheidung`) und **mit Gerätetest**, bevor es
      ausgeliefert wird.

      **Für unbekannte Menüs bleibt es ungelöst.** Wer zum ersten Mal
      irgendwo anruft, weiß nicht, welche Taste kommt. Das ehrlich zu
      sagen gehört in die Antwort.

- [ ] **Die App bringt ins Gespräch, aber nicht heraus – 24.11.2026.**
      Auf Stephans Frage „wie beende ich das Telefonat?" im Code
      nachgesehen: `DialogController` behandelt den Anrufzustand mit
      `DialogState.CALLING -> Unit`, ignoriert also **jede** Äußerung,
      solange telefoniert wird. Es gibt keinen Sprachbefehl zum Auflegen,
      und **die Hilfe erwähnt das Beenden mit keinem Wort** – in keiner
      der beiden Sprachen.

      Damit endet die Freihändigkeit mitten im Vorgang: Den Anruf startet
      man ohne Bildschirm, beenden muss man ihn mit dem roten Knopf. Für
      jemanden, der den Bildschirm nicht sieht, ist das die Hälfte.

      **Eine Sprachlösung scheidet vermutlich aus:** Während eines
      Gesprächs gehört das Mikrofon der Telefonie. Zu prüfen, aber nicht
      zu erhoffen.

      **Was realistisch hilft, kostet nichts:** Android kann die
      Ein/Aus-Taste zum Auflegen umwidmen
      (`secure incall_power_button_behavior`, 2 = Anruf beenden). Auf
      Stephans Gerät steht der Wert auf `null`, also auf der
      Voreinstellung „Bildschirm aus" – die Taste legt dort **nicht** auf.
      Eine physische Taste ist für diese Zielgruppe ein echter
      Unterschied zu einer Fläche auf Glas.

      **Zu tun:** Den Hinweis in die Hilfe der App aufnehmen (beide
      Sprachen), in die Einrichtungsanleitung auf dialos.org, und ins
      Video. Den Weg zu dieser Einstellung **am Gerät nachsehen**, nicht
      aus dem Gedächtnis schreiben.

- [ ] **Einrichtungsvideo: nur noch in Abschnitten aufnehmen – gemessen am
      10.12.2026.** Vier Takes am Stück, alle vier unbrauchbar. Der
      Drehplan dazu steht in
      [docs/video-drehplan.md](docs/video-drehplan.md).

      **Der Befund:** Nach einem Anruf kommt das Mikrofon **des
      Bildschirmrekorders** nicht zuverlässig zurück. In zwei von vier
      Takes blieb die Tonspur bis zum Ende leer – einmal 88 Sekunden,
      gemessen bei −85,9 dB RMS und −47,4 dB Spitze, also digitale Stille
      und nichts, was sich durch Verstärken retten ließe. In den anderen
      beiden Takes kam der Ton nach dem Auflegen zurück. Es ist nicht
      vorhersagbar.

      **Nicht zu verwechseln mit dem widerlegten Verdacht weiter unten:**
      Die App hört während einer Aufnahme normal weiter – das Protokoll
      schrieb Stephans Erzählung Wort für Wort mit, während der Rekorder
      nichts aufzeichnete. Betroffen ist der Rekorder, nicht die
      Erkennung.

      **Folge fürs Drehbuch:** Der Satz, man „hört das Klicken und das
      Ende der Verbindung" beim Auflegen per Ein/Aus-Taste, ist mit dieser
      Aufnahmeweise **nicht einlösbar**. Das Auflegen bleibt im Bild
      zeigbar, die Erklärung gehört in eine eigene Aufnahme.

      **Zweiter Befund, kleiner:** Ein `pm clear` kann das platzierte
      Widget verwaisen lassen – am 10.12.2026 verschwand dabei die ganze
      Startbildschirmseite. Erst zurücksetzen, dann das Widget platzieren.

      **Dritter Befund:** Einstufiges `loudnorm` übersteuert; die
      Gegenprobe ergab +0,59 dB. Zweistufig arbeiten (messen, dann mit den
      gemessenen Werten normalisieren).

- [ ] **„Alle Apps schließen" beendet die Sprachsteuerung lautlos –
      gefunden am 24.11.2026.** Beim Aufnehmen eines Videos fiel auf, dass
      die App auf „Heinz Müller" nicht mehr reagierte. Die Suche ging
      zuerst in die Erkennung; dort lag es nicht.

      **Gemessen am Gerät, nicht vermutet:** Alle Berechtigungen erteilt
      (auch `READ_CONTACTS`), der Kontakt vorhanden, die Protokolltexte im
      ausgelieferten Paket nachweisbar enthalten (`erkannt [` und
      `VoiceService` stehen in `classes.dex`) – aber `pidof
      org.dialos.mobil` leer, `dumpsys activity services` meldet
      „nothing", und der Absturzpuffer ist leer. **Der Dienst war also
      sauber beendet worden, nicht abgestürzt.**

      **Der Auslöser ist nicht bewiesen.** Im letzten Bild der Aufnahme
      stand der Übersichtsbildschirm mit „Alle Apps schließen", und daraus
      hatte ich eine Ursache gemacht – das war eine Schlussfolgerung aus
      einem Standbild, keine Messung. Gemessen ist nur: Der Dienst lief
      nicht, und er war nicht abgestürzt.

      **Eine naheliegende zweite Erklärung ist widerlegt.** Stephans
      Verdacht, die laufende Bildschirmaufnahme nehme der App das
      Mikrofon weg, ließ sich am Gerät prüfen und trifft nicht zu: Bei
      laufender Aufnahme mit Mikrofon-Ton stand im Protokoll
      `erkannt [CHOOSING_SIM]: eins`, danach `Zustand: CALLING` und
      `Anruf steht (nach 2001 ms)`. Die App hört während einer Aufnahme
      also normal weiter.

      Was auch immer den Dienst beendet hat – **dass man es nicht merkt,
      bleibt der eigentliche Befund.**

      **Das ist derselbe Fehlertyp wie die stumme Sprachausgabe von Ende
      Oktober:** Die App arbeitet nicht mehr und sagt es niemandem. Von
      außen ist es nicht von „sie versteht mich nicht" zu unterscheiden –
      und es ist sehr wahrscheinlich eine der Ursachen hinter genau
      dieser Meldung aus dem Testbetrieb.

      **Zu prüfen, und daraus folgt die Behebung:** Nach einem Neustart
      des Telefons legt die App eine antippbare Benachrichtigung an
      (`postTapToStartNotification`). Greift derselbe Weg auch, wenn der
      Dienst über den Übersichtsbildschirm beendet wird? Wenn nicht, ist
      das die Lücke. Ein beendeter Dienst kann sich nicht selbst melden –
      die Benachrichtigung müsste also beim Beenden gesetzt werden
      (`onTaskRemoved`), nicht danach.

      Nebenbefund für die Fehlersuche: Das Gerät schreibt rund **1250
      Protokollzeilen je Sekunde**. `logcat -t <n>` deckt damit nur
      Sekunden ab – wer dort nichts findet, hat meist zu kurz
      geschaut. Besser `logcat -c` und live mitschneiden, gefiltert auf
      `--pid`.

- [ ] **iPhone-Fassung: Stephans Absicht vom 22.11.2026, Start Ende Januar
      2027.** Die Vorüberlegungen stehen in
      [docs/ios-vorueberlegungen.md](ios-vorueberlegungen.md). **Zwei
      Befunde daraus können das Vorhaben kippen und gehören vor die erste
      Zeile Code:**

      1. **iOS erlaubt kein dauerhaftes Zuhören im Hintergrund.** Kein
         beliebiger Mikrofonzugriff; wer es trotzdem will, braucht das
         Entitlement für Hintergrund-Audio, und Apple prüft genau das
         streng, wenn der Zweck Spracherkennung ist – Ablehnungen sind
         berichtet. Ein eigenes Aktivierungswort auf Systemebene kann nur
         Siri. Damit wäre die App auf dem iPhone etwas anderes: eine, die
         man erst öffnen muss. Genau das Öffnen ist die Hürde, die wir
         wegnehmen wollten.
      2. **Auf iOS gibt es Siri.** „Hey Siri, ruf … an" funktioniert
         systemweit und ist mit VoiceOver verzahnt. Die Lücke, die diese
         App auf Android füllt, ist dort kleiner. **Vor dem Bauen zu
         beantworten: Wofür ist die App auf einem iPhone da?** Das klärt
         man nicht am Schreibtisch – der Kontakt aus der Praxis hat
         zweimal von sich aus geschrieben und wäre der richtige Adressat.

      Dazu zwei Punkte ohne Drama: Vosk läuft auf iOS, ist dort aber mehr
      Handarbeit als auf Android. Und das Entwicklerkonto kostet 99 USD im
      Jahr, **die Apple gemeinnützigen Organisationen erlässt** – passt
      zum Verein, muss aber **bei der Anmeldung** beantragt werden, und
      ob ein österreichischer Verein zählt, ist ungeprüft.

      **Terminkonflikt:** Der 16-KB-Fix muss bis **1.2.2027** live sein,
      also genau zum geplanten Apple-Start. Vorschlag: 16 KB im Dezember
      erledigen, dann ist Ende Januar frei.

- [ ] **16-KB-Speicherseiten: Umstellung für 0.6.20 – Stichtag 1.2.2027.**

      **Update 07.12.2026 – umgesetzt und am Build gemessen, auf dem Zweig
      `16-kb-speicherseiten`. Es fehlt nur noch die Gerätemessung, darum
      liegt es noch nicht in `main`.**

      Zuerst am **aktuellen** Build nachgeprüft, nicht dem drei Wochen alten
      Stand geglaubt (`readelf -lW`, arm64-v8a): `libvosk.so` aus 0.3.47 ist
      weiter 4-KB-ausgerichtet (alle LOAD `0x1000`), `libjnidispatch.so`
      (jna 5.13.0) schon 64-KB (`0x10000`). **Vosk ist unverändert der
      einzige Blocker.**

      Zwei Änderungen auf dem Zweig:

      - **`vosk-android` 0.3.47 → 0.3.75.** Deren `libvosk.so` ist mit
        `0x4000` = 16 KB ausgerichtet (0.3.70 wäre auch schon so). Nach dem
        Build im APK nachgemessen: arm64-v8a `libvosk.so` jetzt `0x4000`. Die
        Java-API ist eine echte **Obermenge** der 0.3.47 (nur
        `Recognizer.setEndpointerMode/‑Delays` und `TextProcessor` kamen
        dazu, nichts entfernt, was `VoiceEngine` nutzt) – der Code kompiliert
        unverändert.
      - **`jniLibs.useLegacyPackaging = false`.** Die `.so` liegen jetzt
        unkomprimiert (STORED) und 16-KB-zipalign-t im APK
        (`zipalign -c -P 16`: „Verification successful"). Kostet APK-Größe:
        rund 53 → 67 MB.

      `./gradlew assembleRelease test` grün, **101 Tests** ohne Fehler, Lint
      grün. **`versionCode` steht bereits auf 26 (0.6.20)** – nicht noch
      einmal hochsetzen, der Fix fährt in derselben, noch nicht
      veröffentlichten 0.6.20 mit.

      **Nur 64-Bit zählt:** `armeabi-v7a` bleibt bei 4 KB (`0x1000`) und das
      ist richtig – die 16-KB-Pflicht gilt nur für 64-Bit-Geräte, kein
      32-Bit-Gerät nutzt 16-KB-Seiten. x86_64 steckt ohnehin nur im
      Debug-Build.

      **Was noch fehlt und nur am Gerät geht – deshalb ein Zweig, keine
      `main`:** Der Sprung über 28 Versionen der Erkennungs-Engine macht die
      am 21.09.2026 gemessene Aktivierungswort-Schwelle
      (`CommandParser.WAKE_MIN_RATIO = 0.70`) hinfällig. Die Unit-Tests sind
      grün, prüfen aber gegen **aufgezeichnete 0.3.47-Ausgaben** (die
      Vosk-Regressionsfälle in `CommandParserTest`, die Zahlen in
      `NummerMitEinleitungTest`) – ob 0.3.75 am Gerät dieselben Texte
      liefert, ist ungemessen. Vor dem Zusammenführen und der
      Veröffentlichung von 0.6.20 zu tun:

      1. Aktivierungswort am Gerät **neu messen** (wie der Realtest vom
         21.09.2026 auf dem Motorola edge 50 neo), `WAKE_MIN_RATIO` und die
         Regressionsfälle an die neue Engine anpassen.
      2. Prüfen, dass Vosk in einer **16-KB-Umgebung** lädt (Emulator-Abbild
         mit 16-KB-Seiten) – das belegt den Betrieb, nicht nur die
         Ausrichtung.
      3. Die Verhörer-Tabelle gegen die neue Engine abgleichen.

      Erst wenn das grün ist: `16-kb-speicherseiten` nach `main` und 0.6.20
      bauen. Das ist ein eigener Mess-Schritt, kein Nebenbei-Update.

      ---

      _Ursprünglicher Befund vom 14.11.2026 (weiterhin gültig):_

      Beim ersten Produktions-Release (14.11.2026) meldete die Vorschau einen
      **Fehler**: „Deine App unterstützt keine Speicherseiten mit 16 KB."
      0.6.19 ging per „Trotzdem fortfahren" trotzdem raus, weil Googles
      Hilfeseite den **1. Februar 2027** als harte Grenze setzt und das Konto
      dafür eine **Verlängerung („Extension granted")** hat. **Bis dahin muss
      ein 16-KB-taugliches Update live sein**, sonst lassen sich danach gar
      keine Updates mehr veröffentlichen.

      **Ursache (am 14.11.2026 am Build nachgemessen, nicht vermutet):**
      Allein `libvosk.so` aus `com.alphacephei:vosk-android:0.3.47` ist
      4-KB-ausgerichtet (`readelf -lW`: alle LOAD-Segmente `0x1000`,
      arm64-v8a). Die JNA-Bibliothek `libjnidispatch.so` (jna 5.6.0, transitiv)
      ist dagegen **schon 64-KB-ausgerichtet** (`0x10000`) – **kein
      JNA-Problem**, es ist Vosk allein. Deckt sich mit der Messung vom
      21.09.2026.

      **Lösungsweg – kein Ein-Zeilen-Fix:** `vosk-android 0.3.75` bringt
      16-KB-ausgerichtete Libs, ist aber ein **Sprung über 28 Versionen der
      Spracherkennung** und macht die am 21.09. gemessene Schwelle
      (`CommandParser.WAKE_MIN_RATIO = 0.70`) und die Vosk-Regressionsfälle in
      `CommandParserTest` hinfällig. 0.6.20 ist deshalb ein **eigener Schritt
      mit erneuter Messung am Gerät** (wie der Aktivierungswort-Test vom
      21.09.), nicht nur ein Dependency-Bump. Die `.so` selbst neu auszurichten
      scheidet praktisch aus – Vosk liefert sie vorgebaut. Zusätzlich beim
      Build `jniLibs.useLegacyPackaging = false` setzen und in einer
      **16-KB-Umgebung** (Emulator-Abbild) prüfen, dass Vosk lädt.

      AGP 8.13.0, Gradle 8.14.3, compileSdk/targetSdk 36 stehen schon passend.
      **Reale Auswirkung heute gering** (Geräte mit 16-KB-Seiten sind noch
      selten, die Zielgruppe nutzt überwiegend 4-KB-Geräte), aber der
      Februar-2027-Termin ist hart – nicht bis kurz davor liegen lassen.

- [ ] **Der Direkt-Download findet niemanden – Befund vom 01.11.2026.** Der
      Melder der Praxis-Vorschläge, jemand der beruflich mit der Zielgruppe
      arbeitet und uns inzwischen zweimal ausführlich geschrieben hat,
      fragt:

      > Viele haben ggf. gar keinen Play Store. Wir könnten aber ggf. die
      > APK auch so auf das Smartphone installieren. Vielleicht besteht die
      > Möglichkeit eines APK-Downloads irgendwo.

      **Den gibt es seit dem 06.10.2026.** Zwei ausgebaute Seiten auf
      dialos.org, mit Installationsanleitung, Prüfsumme und seit dem
      10.10. einem Strichcode. Dazu das GitHub-Release mit Dauerlink.

      **Wenn er das nicht weiß, weiß es niemand.** Das ist kein Fehler der
      Seiten, sondern einer der Auffindbarkeit: Wir haben den Weg gebaut
      und nirgends ausgeschildert. Die Testpersonen kamen alle über die
      Play-Einladung, die Verbände haben wir angeschrieben, bevor die
      Seiten fertig waren, und im Store-Eintrag steht naturgemäß nichts
      davon.

      Zu klären, und zwar nicht nebenbei: **Wo erfährt jemand ohne Play
      Store überhaupt von dieser App?** Ein paar Ansatzpunkte, keiner
      geprüft:

      - Die fünf Verbände wissen es nicht – die Anschreiben vom 05./06.10.
        und 18.10. nannten den Opt-in-Link, nicht die Seite.
      - Die Seiten sind im Menü verlinkt (Menü 7), aber wer dorthin
        findet, sucht schon gezielt.
      - Er selbst ist Multiplikator und hat gefragt. Das ist die beste
        Gelegenheit, es ihm zu sagen – und die Frage, ob er es
        weitergeben mag.

      Das wiegt schwerer als die vier Vorschläge zusammen: Ein Weg, den
      niemand findet, ist kein Weg.

- [x] **0.6.19 ist am 01.11.2026 überall angekommen.** Eingereicht 13:45,
      von Google freigegeben **15:05** – vierzig Minuten. Danach das
      GitHub-Release `v0.6.19` mit beiden Dateinamen und beide
      dialos.org-Seiten samt Strichcode.

      Von außen geprüft, nicht angenommen: Die Datei hinter dem
      README-Strichcode, die Prüfsumme auf der Webseite und die aus der
      Play Console gemessene sind dieselbe (`7d302a86…8007`), und beide
      Bilder lesen sich als die versionsfeste 0.6.19-Adresse. Zusätzlich
      geprüft, dass **Punkt 2 nicht versehentlich mitgefahren** ist – der
      Text „Endziffern" kommt im Bundle nicht vor, es stammt aus `main`.

      **Eine Stolperstelle, die eine Runde gekostet hat:**
      `gh release create` mit mehrzeiligem `--notes "..."` scheiterte
      stillschweigend. Weil der Webseiten-Lauf per `&&` daranhing,
      passierte auch dort nichts, und es sah aus, als sei beides
      durchgelaufen. Ursache waren die Zeilenumbrüche in der Zeichenkette.
      **Ab jetzt `--notes-file`**, und danach mit `gh release view`
      nachsehen statt es zu glauben – steht in
      `docs/veroeffentlichung.md`.

- [ ] **Zwischenstand 29.10.2026 – die Zwölf halten, und eine Entscheidung
      über 0.6.19 steht an.** Dashboard nachgesehen (Konto-Platz u/2): Zwei
      der drei Bedingungen für den Produktionszugriff sind weiter
      durchgestrichen – ein Release im geschlossenen Test und mindestens
      12 angemeldete Tester. Die Zeile „Momentan sind N Tester angemeldet"
      ist **nicht** aufgetaucht; die Zahl ist also nicht unter zwölf
      gefallen, die 14-Tage-Uhr läuft ungestört weiter (frühestes Ende um
      den 10.11.2026). Geschlossener Test: aktiv, ein Track.

      **Installationsbasis 0.6.18: 75,00 %** (am 26.10. waren es 37,5 %) –
      die Testpersonen ziehen nach.

      **0.6.19 – entschieden am 29.10.2026: wir warten mit dem Bau.** Die
      Verstummungs-Reparatur (Commit `6d43c3f`) liegt im Repo, eine 0.6.19
      ist aber noch **nicht** gebaut, und das bleibt bis zum **01.11.2026**
      so. Stephan hat die Empfehlung bestätigt. Nach seiner Regel (sofort
      nur, wenn die Funktion mit der letzten Fassung nicht gewährleistet
      ist):
      - Mit 0.6.18 ist die Funktion für die Zwölf im Kern gewährleistet.
        Das Verstummen ist bisher eine einzige Meldung und ein Randfall –
        womöglich gar nicht der bestätigte Code-Fehler, sondern der Ton-Weg
        (Bluetooth, „Bitte nicht stören"). Das trägt kein „sofort".
      - **Jedes Update schaltet bei allen zwölf die Sprachsteuerung aus.**
        Wer die Benachrichtigung überhört, hat danach eine App, die nichts
        tut – genau das Bild, das zum Deinstallieren verleitet und die
        Zwölf kippen kann. Zwei Updates binnen einer Woche während der
        14 Tage sind selbst ein Risiko.
      - Der 01.11. ist drei Tage entfernt und liegt mitten im Test; ein
        Release dort setzt die 14-Tage-Uhr **nicht** zurück.

      **Was die Empfehlung kippt:** Melden mehrere Testpersonen Verstummen,
      oder ergibt die unten offene Rückfrage „bleibt stumm" (dann liegt es
      breit am Ton-Weg), ist die Funktion nicht mehr gewährleistet – dann
      sofort bauen. Die Entscheidung trifft Stephan.

      **Offen aus der Rückfrage zum Verstummen:** Ob die Testperson nach der
      Bitte, die Sprachsteuerung aus- und wieder einzuschalten, geantwortet
      hat, ist von hier aus nicht zu sehen – das läuft über Stephans Mail.
      Spricht sie danach → der gescheiterte Start ist bestätigt, die
      Reparatur trifft die Ursache. Bleibt sie stumm → Ton-Weg, ein eigener,
      noch ungelöster Befund. Keine Antwort → nicht drängen, ein Telefonat
      ist dort oft der bessere Weg als die nächste Mail.

- [ ] **Drei Zahlen, die wir bisher durcheinandergeworfen haben – gemessen
      am 27.10.2026 unter *Statistiken*.** Stephans Frage „sieht man denn,
      wie viele tatsächlich testen?" hat sie auseinandergezogen:

      | Messgröße | Wert |
      |---|---|
      | **Angemeldet** (Dashboard) | 12 – Bedingung erfüllt |
      | **Installiert** (Zielgruppe mit installierter App) | 8 bis 10, täglich schwankend |
      | **Aktive Nutzer pro Tag** | **null**, an jedem Tag im Oktober |

      Monatlich aktive Geräte: 5. Am 26.10. waren 10 Installationen
      gezählt, davon 5 Deutschland, 4 Österreich, 1 Schweiz. **Wer** das
      ist, zeigt die Console nicht – nur Summen und Länder.

      Angemeldet-sein heißt also weder installiert noch benutzt. Mindestens
      zwei Angemeldete haben die App nicht auf dem Telefon.

      **Der Vorbehalt, der alles daran unsicher macht:** Googles Zahl misst,
      wer die App *geöffnet* hat. Diese App ist dafür gebaut, **nicht**
      geöffnet zu werden – man ruft das Aktivierungswort und telefoniert,
      ohne den Bildschirm anzufassen. Die Messgröße sieht diese Nutzung
      womöglich bauartbedingt nicht.

      Das ist nicht beruhigend, sondern das Gegenteil: Wenn Googles Prüfung
      für den Produktionszugriff auf echte Nutzung schaut, schaut sie
      vielleicht auf eine Zahl, die hier konstruktionsbedingt null ist.
      **Vor dem Antrag klären**, was dort tatsächlich bewertet wird – und
      ob sich die Nutzung dieser App überhaupt in einer der verfügbaren
      Messgrößen zeigt. Siehe auch den Prüfauftrag unter „Aus dem
      geschlossenen Test".

- [ ] **Die Zwölf stehen – seit dem 27.10.2026.** Im Dashboard sind zwei der
      drei Bedingungen durchgestrichen: ein Release im geschlossenen Test,
      und **mindestens 12 angemeldete Tester**. Die Zeile „Momentan sind N
      Tester angemeldet" ist verschwunden; sie erscheint nur unterhalb von
      zwölf. Nach sieben Wochen Stillstand hat die Mail vom 26.10. die zwei
      Fehlenden gebracht.

      Übrig ist die dritte Bedingung: **den Test mit mindestens 12 Testern
      14 Tage laufen lassen.** Frühestes Ende damit um den 10.11.2026.

      **Was diese vierzehn Tage gefährdet, und zwar still:**

      - **Jeder Austritt setzt die Uhr zurück.** Zwölf ist kein Puffer,
        sondern die Untergrenze. Niemanden aus der Testerliste nehmen,
        niemanden zum Deinstallieren auffordern.
      - **Der interne Track bleibt aus.** Wer sich dort anmeldet, verliert
        den Zugang zum geschlossenen Test – siehe
        `docs/veroeffentlichung.md`, „Die Falle mit dem internen Test". Die
        Liste ist seit dem 24.10. entfernt, das muss so bleiben.
      - **Eine stumme App lädt zum Deinstallieren ein.** Genau deshalb ist
        der Verstummungs-Fehler jetzt mehr als ein Fehler: Er kann die
        Zwölf kippen.

      **Was sie nicht gefährdet:** ein Release mitten im Test. Gezählt
      wird, wie lange genug angemeldete Tester die App installiert haben,
      nicht wie lange eine Version liegt. Diese Annahme stand hier einmal
      falsch herum und hat ein Update wochenlang zurückgehalten.

      **Geklärt am 29.10.2026 – die Console zählt selbst mit.** Unter der
      dritten Bedingung steht seitdem eine Zeile, die es am 27.10. noch
      nicht gab:

      > *Momentan haben sich 12 Tester für 1 Tag angemeldet*

      Am 29.10. also **Tag 1 von 14**. Die Frist läuft damit seit dem
      28.10., das Ende liegt um den **11.11.2026**. Vor allem aber: Es gibt
      einen sichtbaren Fortschritt. **Fällt die Zahl der Tage zurück auf
      null, ist die Frist neu gestartet** – diese Zeile ist ab jetzt der
      eine Wert, den es zu beobachten gilt.

- [ ] **Die App kann verstummen, ohne es zu merken – gemeldet am
      27.10.2026, im Code bestätigt.** Eine Testperson schrieb: „Die
      Sprachsteuerung hat zwar den Befehl angenommen, aber ich habe keine
      Rückmeldung bekommen. Die Lautstärke ist auf 50 % … es hat mir keine
      akustischen Fragen gestellt. Die Befehle hat es aber verstanden, da
      ich noch einen Sehrest habe, konnte ich es lesen."

      **Ohne diesen Sehrest wäre die Meldung nie entstanden.** Von außen
      ist dieser Zustand von „die App hört mich nicht" nicht zu
      unterscheiden – und genau das ist das Fehlerbild, das diese
      Zielgruppe am härtesten trifft.

      Zwei Stellen, nachgelesen und nicht vermutet:

      1. **`VoiceService.kt:122` erzeugt `Speaker(this)` ohne den
         `onInitialized`-Rückruf.** Scheitert die Sprachausgabe beim
         Starten, erfährt der Dienst es nie: kein Protokolleintrag, keine
         Benachrichtigung, keine Statusänderung. Die
         `SettingsActivity.kt:196` nutzt den Rückruf – der Dienst, auf den
         es ankommt, nicht.
      2. **`Speaker.speak()` verschluckt nach einem gescheiterten Start
         jede weitere Ansage.** Bei `!ready` landet sie in `pending`, und
         `pending` wird nur im Init-Rückruf geleert – der genau einmal
         feuert. Damit wird auch `onDone` nie aufgerufen. Der
         `DialogController` hängt seine Übergänge aber daran
         (`say(…) { goIdle() }`, `say(…) { confirmDictatedNumber() }`), also
         bleibt der Ablauf zusätzlich stehen.

      **Noch nicht bewiesen ist, dass das ihre Ursache war.** Gleich
      plausibel: Ton auf ein Bluetooth-Gerät geleitet, oder „Bitte nicht
      stören". Unterscheiden lässt es sich mit einer einzigen Frage –
      **Sprachsteuerung aus- und wieder einschalten.** Spricht sie danach,
      war es der gescheiterte Start; bleibt sie stumm, liegt es am Ton-Weg.

      **Zu bauen ist es unabhängig von ihrer Antwort**, und der Entwurf
      muss eine Eigenart berücksichtigen: Das Scheitern der Sprachausgabe
      lässt sich nicht ansagen. Es braucht einen anderen Kanal –
      Benachrichtigungstext und Vibration – sowie einen zweiten Versuch,
      die Sprachausgabe zu starten, statt dauerhaft stumm zu bleiben.

- [x] **Der Klarname einer Testperson ist aus Arbeitsbaum und Historie
      entfernt – 07.10.2026.** Beim Prüfen vor einem Commit aufgefallen:
      43 Stellen in 8 Dateien, darunter beide READMEs (die sichtbarsten
      Dateien überhaupt), **`VoiceService.kt`**, `SelbstausloeserTest.kt`,
      `docs/veroeffentlichung.md` und `docs/blindzeln-magazin.md`. Dazu
      elf Commits im Inhalt und neunzehn Commit-Nachrichten.

      Das wog schwerer als eine Mailadresse: Aus dem Zusammenhang ging
      hervor, dass die Person blind ist, welches Telefon sie benutzt und
      wie sie damit zurechtkommt – Gesundheitsdaten im Sinne der DSGVO,
      und sie kann die Seite nicht einmal selbst nachlesen.

      Ersetzt durch „eine Testperson" beziehungsweise „sie", und zwar von
      Hand statt per Suchen-und-Ersetzen: Mechanisch wäre aus einem
      Genitiv wie „ihr zweiter Punkt" ein unlesbarer Satz geworden, weil
      der Name dort die Grammatik trägt. Die Sätze mussten lesbar
      bleiben, sonst hätte die Bereinigung die Begründungen beschädigt –
      und die sind der eigentliche Wert dieser Dateien.

      Die Historie wurde mit `git filter-repo` umgeschrieben
      (`--replace-text` für die Inhalte, `--replace-message` für die
      Nachrichten) und force-gepusht. Nachgeprüft: null Treffer in den
      Nachrichten, keine Datei in keinem Commit. In den alten Commits
      klingen die Sätze jetzt holprig – in Kauf genommen, sie liest
      niemand mehr.

      - [x] **Derselbe Lauf hat 1493 andere Stellen zerstört, und das
            war mein Fehler.** Die Regeldatei hatte einen
            Kommentarkopf, darin eine Zeile mit einem **nackten `#`** als
            optischem Trenner. `git filter-repo` hat sie als Suchmuster
            genommen und jedes `#` im Repo durch filter-repos
            Standard-Ersatztext ersetzt – drei Sternchen, das Wort
            REMOVED, drei Sternchen:
            Markdown-Überschriften, die Shell-Kommentare in `gradlew`,
            `.gitignore`-Einträge, die Farbwerte in `colors.xml`
            (`#FFB300`). Das Repo war nicht mehr baubar.

            **Warum das passieren konnte, obwohl die Doku gelesen
            wurde:** Die man-page erwähnt „Blank lines and lines starting
            with a # are ignored" – aber in der Beschreibung von
            `--paths-from-file`, nicht von `--replace-text`. Im Quellcode
            steht es eindeutig: `get_paths_from_file` überspringt
            `#`-Zeilen, `get_replace_text` **nicht**. Letzterer hat
            überhaupt keine Kommentarbehandlung. Jede Kommentarzeile ist
            dort ein Suchmuster; die langen Sätze trafen nur zufällig
            nichts.

            Behoben durch einen zweiten Lauf mit einer einzigen Regel,
            die in `~/marker-reparatur.txt` steht. Die Rückersetzung war
            eindeutig, weil die Zeichenkette `REMOVED` im Stand davor
            nirgends vorkam – im Sicherungsklon geprüft, nicht
            angenommen.

            **Der Suchtext steht hier bewusst nicht wörtlich**, sondern
            nur umschrieben. Sonst hätte dieser Abschnitt sich selbst
            zum Opfer gemacht: Ein Lauf, der ihn repariert, hätte die
            Erklärung mit zerstört. Wörtlich steht er allein in der
            Regeldatei außerhalb des Repos.

            Belegt ist die Wiederherstellung durch einen Vollvergleich
            gegen die Sicherung: Außer den beiden TODO-Dateien, die
            danach bearbeitet wurden, ist jede Datei byteweise identisch.
            Dazu 89 Tests mit `--rerun-tasks`, also ohne Gradle-Cache.

            **Die Lehre für das nächste Mal:** Regeldateien für
            `--replace-text` enthalten **keine Kommentare**, und jede
            Zeile beginnt mit `literal:`. Vorher trocken prüfen, was
            filter-repo daraus liest – das geht ohne Risiko:

            ```
            python3 -c "
            import sys; sys.path.insert(0, '/usr/lib/python3.14/site-packages')
            import git_filter_repo as fr
            r = fr.FilteringOptions.get_replace_text('/home/stephan/namen-ersetzungen.txt')
            print('Regex:', len(r['regexes']))
            for m, e in r['literals']: print(repr(m), '->', repr(e))
            "
            ```

            Die Regeldateien unter `~/namen-ersetzungen.txt` und
            `~/marker-reparatur.txt` sind inzwischen kommentarfrei und
            mit genau diesem Aufruf nachgeprüft.

      - [x] **Die Historie ist geheilt – 07.10.2026.** Es waren 97 von
            98 Commits und 21 Stellen in sechs Commit-Nachrichten
            (`##`-Überschriften im Fließtext, in einem Fall ein
            Farbwert). Nachgeprüft: kein Marker mehr, weder in einer
            Datei noch in einer Nachricht. Der älteste Commit hat seinen
            `#!/bin/sh` zurück, 89 Tests mit `--rerun-tasks` grün, Tag
            und Release unverändert.

            Gelaufen ist:

            ```
            cd "/mnt/raid/eigene Daten/GitHub/Stephan-Lefty/DialOS-Mobil"
            git bundle create ~/dialos-mobil-vor-marker-reparatur.bundle --all
            git filter-repo --replace-text ~/marker-reparatur.txt --replace-message ~/marker-reparatur.txt --force
            git remote add origin https://github.com/Stephan-Lefty/DialOS-Mobil.git
            git push --force origin main
            git push --force origin v0.6.17
            ```

            Die erste Zeile ist neu und Absicht: eine frische Sicherung,
            bevor wieder Historie umgeschrieben wird. Die alte
            (`~/dialos-mobil-vor-filter-repo.bundle`) hat heute den
            Schaden behoben – ohne sie wäre der Beweis der
            Wiederherstellung nicht zu führen gewesen.

            Zur Gegenprobe – und hier steckt ein Hinweis fürs nächste
            Mal. Der erste Entwurf suchte nach `REMOVED` und meldete
            danach **1** statt 0. Das war kein Rest, sondern das Wort im
            Fließtext einer Commit-Nachricht. Ein Prüfbefehl muss den
            Marker suchen, nicht ein Wort daraus, sonst erzeugt er
            falschen Alarm genau dann, wenn man ihm vertrauen will:

            ```
            git log --all --format='%s%n%b' | grep -c '\*\*\*REMOVED\*\*\*'
            git grep -l '\*\*\*REMOVED\*\*\*' $(git rev-list --all) | head
            ```
            Die erste Zeile muss `0` liefern, die zweite leer bleiben.
            Vor der Reparatur waren es 21 beziehungsweise 97 Commits.

            **Eine Stelle ist verstümmelt geblieben**, wie angekündigt
            und hingenommen: Die Nachricht von „Die Zerstoerung durch
            meine filter-repo-Regeldatei zuruecknehmen" nannte den
            Suchtext wörtlich und hat ihn dabei selbst verloren. Dort
            steht jetzt „ueberall war aus \"#\" die Zeichenkette #
            geworden" – zirkulär. Der Rest der Nachricht erklärt die
            Ursache unverändert vollständig, und die ausführliche
            Darstellung steht hier.

      Die 19 Bildschirmfotos wurden mit Texterkennung nachgesehen
      (`tesseract -l deu+eng`), denn `filter-repo --replace-text` greift
      in Bildern nicht. Gefunden wurde nur „Anna Berger" in
      `screenshots/verbaende/dialos-mobil-so-funktioniert-es-1500.png` –
      der erfundene Beispielkontakt aus dem Gesprächsablauf, kein echter
      Name.

- [x] **Gemessen am 07.10.2026: Lautes Sprechen ist die Ursache, die
      Entfernung nicht.** Eine Testperson am 01.10.2026: „Sie versteht
      mich nicht, obwohl ich das Gerät in der Hand halte und laut und
      deutlich spreche. […] Was mache ich falsch?"

      Dieselbe neunstellige Nummer siebenmal, Motorola edge 50 neo:
      **normal gesprochen 3 von 3 richtig, betont laut 1 von 4.** Aus einem
      Meter Entfernung lief es fehlerfrei – das Gerät nah ans Gesicht zu
      halten bringt also nichts. Die Vermutung mit dem verdeckten Mikrofon
      an der Unterseite hat sich damit nicht bestätigt; es ist allein die
      Lautstärke.

      Die Hälfte der Vermutung war also richtig und die Hälfte falsch, und
      beides zusammen hätte ungemessen in die Anleitung geschrieben einen
      nutzlosen Hinweis ergeben („näher ran und leiser").

      Im Programm nachgezogen: `say_help` und `help_body` in beiden
      Sprachen, Abschnitt „Bekannte Grenzen" in beiden READMEs. Messwerte
      als Regressionsfälle in `NummerMitEinleitungTest`
      (`laut gesprochen bleibt unvollstaendig`).

      - [ ] **Noch offen: in die Prüfliste für die Testpersonen.** Dort
            steht der Hinweis noch nicht, und er gehört an den Anfang –
            vor allen Befehlen. Erledigen, bevor die nächste Runde
            losgeht.

      - [ ] **Pegelrückmeldung erwägen.** Die Bedienhinweise erreichen nur
            den, der die Hilfe aufruft. Sie hat laut gesprochen, weil sie
            nicht verstanden wurde – und hatte keine Möglichkeit zu
            erfahren, dass genau das das Problem war. Vosk liefert die
            Audio-Puffer; die Amplitude ließe sich auslesen und bei
            Übersteuerung einmalig ansagen: „Bitte etwas leiser sprechen."

            Das ist die einzige Maßnahme, die den Fehler dort behebt, wo er
            entsteht. Zu klären: Schwelle (muss gemessen werden, nicht
            geschätzt) und wie oft die Ansage kommen darf, ohne zur Plage
            zu werden.

      **Was sich nicht lösen lässt, und warum:** Im lauten Fall zerfiel
      „eins sieben" zu „alles selber" und „einsehen sehen". Bis dahin lagen
      die Verhörer immer nah am Zahlwort und ließen sich nachtragen; diese
      hier nicht. „sehen" oder „alles" als Ziffer zu werten wäre nicht zu
      verantworten, und der Stamm von „sieben" ist „sie" – ein Pronomen.
      Eine Stamm- oder Ähnlichkeitsregel ist deshalb bewusst **nicht**
      gebaut. Wer sie später erwägt, sollte den Test
      `die Zerfallswoerter bleiben Woerter` gelesen haben.

- [x] **„nein" wurde als „ein" verstanden, und die App tat nichts.**
      Zweimal im Messlauf vom 07.10.2026. Die App wiederholte wortgleich
      dieselbe Frage – am Bildschirm ein Schulterzucken, für einen blinden
      Nutzer eine App, die auf gar nichts mehr reagiert.

      Behoben in `DialogController.alsNeinWennVerschluckt`: Im
      Bestätigungsschritt gilt ein alleinstehendes „ein" als Nein.

      **Warum die Umdeutung dort steht und nicht im `CommandParser`:**
      „ein" ist das Zahlwort für die Eins und muss es beim Diktieren
      bleiben – sonst verlöre jede diktierte Nummer ihre Einsen. Im
      Bestätigungsschritt wird nicht diktiert, nur Ja oder Nein erwartet;
      genau dort ist die Umdeutung gefahrlos und sonst nirgends. Die
      Gegenprobe steht als Test (`ein bleibt beim Diktieren die Eins`).

      Wer die Liste `VERSCHLUCKTES_NEIN` erweitert, sollte wissen: Jeder
      Eintrag macht aus einer unverstandenen Äußerung ein Nein, und ein
      falsches Nein wirft eine fertig diktierte Nummer weg. Deshalb steht
      dort nur das eine gemessene Wort.

      Nicht eingetragen wurde „nein" als Verhörer für „neun", obwohl es
      im selben Lauf gemessen wurde – es ist der wichtigste
      Ablehnungsbefehl der ganzen App. Festgehalten im Test
      `nein bleibt eine Ablehnung und wird keine Neun`.

- [ ] **Das Telefon räumt die App 1,6-mal am Tag ab – damit ist sie für
      diese Testperson unbenutzbar.** Das ist der schwerwiegendste offene
      Befund, und
      er wiegt mehr als alles, was in der Woche vom 01.10. behoben wurde.

      Ihre Angaben vom 06.10.2026: **Samsung Galaxy A14**, Zähler steht
      auf **23**, zuletzt am 05.10. um 9:23 Uhr. Sie hat 0.6.14 seit dem
      21.09., der Zähler lief davor nicht (0.6.2 kannte ihn noch nicht).
      Das sind rund **14 Tage für 23 Abschüsse**. Gezählt werden nur
      unerwartete – Updates und Telefon-Neustarts sind ausgenommen.

      Entscheidend ist, was danach passiert: Ab Android 14 darf ein Dienst
      mit Mikrofonzugriff nicht aus dem Hintergrund neu starten. Die App
      erkennt das, legt eine Benachrichtigung an und gibt auf
      (`VoiceService.istHintergrundstart`). **Jeder Abschuss bedeutet also
      manuelles Wiedereinschalten** – genau das, was sie berichtet: „Die
      App schaltet sich ab und ich muss diese dann per Hand wieder
      aktivieren."

      Eine Bedienhilfe, die anderthalbmal täglich sehend reaktiviert
      werden muss, verfehlt ihren Zweck vollständig. **Keine der
      Fassungen 0.6.15 bis 0.6.17 ändert daran etwas.**

      - [x] **Geklärt am 06.10.2026: Die Akku-Ausnahme ist gesetzt.** Bei
            ihr steht „Akku-Optimierung ist bereits ausgenommen" – und das
            Telefon räumt die App trotzdem ab. Die einfache Lösung ist
            damit vom Tisch.
      - [ ] **Samsung hat zusätzliche Sparmechanismen**, die die Ausnahme
            ignorieren: „Apps in den Ruhezustand versetzen" und „Nicht
            genutzte Apps automatisch deaktivieren". Laut
            dontkillmyapp.com/samsung greifen sie nach wenigen Tagen
            erneut – das passt zu 23 Abschüssen über zwei Wochen.

            Erschwerend: Das Galaxy A14 kam mit Android 13, hat inzwischen
            One UI 7 (Android 15) und **ist am Update-Ende**. Die
            Menüpfade unterscheiden sich zwischen diesen Versionen
            erheblich. **Erst ihre Android-Version erfragen**
            (Einstellungen → Telefoninfo), dann den Pfad nachschlagen –
            nicht aus dem Gedächtnis angeben.

            Und: Diese Einstellung kann sie nicht selbst vornehmen. Sie
            sitzt tief in den Systemeinstellungen und ist nicht per
            Sprache erreichbar. Sie braucht sehende Hilfe – entweder
            jemanden vor Ort oder ein Telefonat mit Stephan, der den Pfad
            vor Augen hat. **Keine weitere Mail mit einer Bitte**: Sie hat
            viermal berichtet und zweimal Daten herausgesucht; die nächste
            Nachricht sollte ihr etwas geben.

      - [ ] **Den App-Standby-Bucket auslesen und anzeigen.** Zurzeit
            raten wir: Die App merkt nur hinterher, dass sie weg war, und
            meldet „Akku-Optimierung ist ausgenommen" – was bei ihr
            stimmt und trotzdem in die Irre führt.

            `UsageStatsManager.getAppStandbyBucket()` verrät die eigene
            Einstufung (`ACTIVE` bis `RESTRICTED`). **Ohne Berechtigung**,
            ab API 28 – unser minSdk ist 26, also mit Versionsprüfung;
            `RESTRICTED` gibt es erst ab API 31. Damit könnte die
            Einstellungsseite sagen „Das Telefon hat mich eingeschränkt"
            statt einer Angabe, die nur die halbe Wahrheit ist.

            Das löst ihren Fall nicht, aber es beendet das Raten – und
            zwar bei allen zwölf Testpersonen gleichzeitig.
      - [ ] **Die Benachrichtigung ist der schwache Punkt.** Sie zu finden
            und anzutippen setzt voraus, dass man den Bildschirm bedienen
            kann. Für diese Zielgruppe wäre ein hörbares Signal beim
            Abschuss vermutlich hilfreicher. Noch nicht entschieden, weil
            es den Fall nicht löst, sondern nur erträglicher macht.
      - [ ] **Wir kennen die Zahl nur von einer Testperson.** Elf weitere
            Testpersonen haben denselben Zähler in den Einstellungen. Tritt
            das breiter auf, ist es das wichtigste offene Problem der App
            überhaupt. Die Frage gehört in die nächste Rundmail – sie
            kostet nichts und beantwortet viel.

- [x] **Die Auslandsnummer ist geprüft – am 07.10.2026 am Gerät belegt.**
      Gesprochen wurde, mit der Testfassung bei stiller Umgebung:

      ```
      Nummer wählen null null vier neun eins sieben sechs acht null
      ```

      Vorgelesen wurde **0 0 4 9 1 7 6 8 0**, ohne Zwischenfrage. Vor dem
      Fix kam `0 0 1 7 6 8 0` – „vielen" und „neuen" fehlten in der
      Verhörer-Tabelle, und die Vorwahl verschwand spurlos in einer
      Nummer, die völlig gültig klang. Damit ist die Empfehlung in der
      Hilfe gedeckt. **0.6.17 ist von dieser Seite frei.**

      Einschränkung, die dazugehört: Es gilt für **normal gesprochene**
      Ziffern. Derselbe Satz betont laut gesprochen lieferte dreimal
      hintereinander eine falsche Nummer – siehe den Messbefund zur
      Sprechweise weiter oben.

- [x] ~~**Nach jedem App-Update stürzte die App ab.**~~ **Gefunden und
      behoben am 01.10.2026**, nebenbei beim Prüfen der
      Unterbrechungsansage – ohne den Gerätetest wäre es niemand
      aufgefallen. Der `BootReceiver` stößt auf `MY_PACKAGE_REPLACED` den
      Dienst über `startForegroundService()` an; der Dienst erkennt den
      Hintergrundstart, zeigt die Benachrichtigung und ruft `stopSelf()` –
      aber nie `startForeground()`. Android hält ihn am Vertrag fest und
      beendet den Prozess mit `ForegroundServiceDidNotStartInTimeException`.
      **Das traf jeden Tester bei jedem Play-Update**, nicht nur den
      Entwickler. Behoben, indem der Vordergrundstart trotzdem versucht
      wird: Er scheitert sicher an einer `SecurityException` (Mikrofon-Typ
      aus dem Hintergrund), aber der gefangene Fehlschlag löst den Vertrag.
      Übrig bleibt die antippbare Benachrichtigung – was der Zweig immer
      erreichen wollte.

- [x] ~~**Test- und Play-Fassung sind am Icon nicht zu unterscheiden.**~~
      **Behoben am 01.10.2026.** Zum zweiten Mal hatte das einen Testlauf
      verfälscht: Am 01.10. sprach die parallel laufende 0.6.14 ihre
      Unterbrechungsansage, während die 0.6.15-Testfassung zuhörte und sie
      als Spracheingabe verarbeitete. Der Name unterscheidet sich seit
      0.6.15 („DialOS Mobil (Test)"), das Symbol nicht – und im
      Startbildschirm fällt der Name weit weniger auf als die Farbe.
      Die Testfassung hat jetzt einen Amber-Hintergrund
      (`app/src/debug/res/values/colors.xml`, überschreibt
      `ic_launcher_background`). Amber, weil es sich von Weiß am weitesten
      entfernt und das blau-grüne Symbol darauf lesbar bleibt; die Blau-
      und Grüntöne der Palette scheiden aus, weil sie unterscheiden sollen
      statt ähneln. Am Gerät nachgesehen.

      Nebenbefund daraus, der kein Fehler ist, sondern eine Eigenschaft:
      **Zwei DialOS-Instanzen in Hörweite wecken sich gegenseitig.** Das
      betrifft auch DialOS am PC, das auf dasselbe Wort hört, und steht
      schon als offener Punkt beim zweiten Aktivierungswort.

- [x] ~~**Die App aktiviert sich selbst – sie hört ihre eigene Ansage.**~~
      **Behoben und am Gerät bestätigt am 01.10.2026.**
      Die dritte Meldung (01.10.2026) nennt endlich den Wortlaut: „Sie
      redet, dass das Gerät die App abgeschaltet hat und nun wieder
      funktioniert, sie fragt dann wem möchten sie anrufen? Keine
      Aktivierung von mir." Damit ist die Ursache im Code lesbar, und es
      ist dieselbe wie bei ihrem „Eigenleben" vom 27.09.

      Die Kette:

      1. `VoiceService.onEngineReady()` ruft in Zeile 264 `engine.start()` –
         das Mikrofon läuft ab hier.
      2. Zeile 268 `sorgeFuerHoerbarkeit()` hebt die Lautstärke an.
      3. Zeile 276 bzw. 278 sprechen **direkt über `speaker.speak()`**, ohne
         das Mikrofon anzuhalten. Die Pause sitzt ausschließlich in
         `DialogController.say()` (Zeile 798) – die beiden Ansagen des
         Dienstes gehen daran vorbei.
      4. Und die Texte enthalten das Aktivierungswort wörtlich:
         `say_started_contacts` endet auf „**Sagen Sie: Sprachsteuerung
         starten.**", `say_after_interruption` beginnt mit „Die
         **Sprachsteuerung** wurde vom Telefon unterbrochen".
      5. Vosk hört mit, erkennt das Aktivierungswort aus dem eigenen
         Lautsprecher und aktiviert → „Sprachsteuerung bereit. Wen möchten
         Sie anrufen?" Genau der gemeldete Satz.

      **Gemessen am 01.10.2026 – und die Messung hat mehr gefunden als
      erwartet.** `SelbstausloeserTest` schickt die Ansagetexte durch
      `CommandParser.isWakePhrase`:

      | Ansage | Ähnlichkeit | weckt? |
      |---|---|---|
      | `say_started_contacts` | enthält „sprachsteuerung starten" wörtlich | ja |
      | `say_after_interruption` (alt) | „sprachsteuerung wurde" = **0,783** | **ja** |
      | `say_after_interruption` (neu) | – | nein |

      Der zweite Wert war die Überraschung: Die Unterbrechungsansage
      enthält gar kein „starten", und trotzdem weckte sie die App. Das
      Wortpaar „sprachsteuerung **wurde**" liegt gegen „sprachsteuerung
      **starten**" bei 0,783, die Schwelle steht auf 0,70. **Die
      Mikrofonpause allein hätte den Fehler also nicht behoben** – der
      Wortlaut war für sich genommen schon gefährlich.

      Die Schwelle anzuheben wäre der falsche Weg: Der einzige verpasste
      echte Ruf aus der Messung vom 21.09. („sprachstörungen starten") lag
      bei 0,78, also gleichauf. Dort ist keine Lücke.

      - [x] **Mikrofonpause nachgerüstet.** Neue Hilfsfunktion
            `VoiceService.sagOhneMitzuhoeren()`, beide Ansagen laufen jetzt
            darüber – dieselbe Logik wie `DialogController.say()`.
      - [x] **Wortlaut entschärft.** „Die Sprachsteuerung wurde vom Telefon
            unterbrochen" → „Ich wurde vom Telefon kurz unterbrochen und
            bin jetzt wieder da." Beide Sprachdateien.
      - [x] **Vier Tests dazu** (`SelbstausloeserTest`), darunter der alte
            Wortlaut als Mahnmal. 65 Tests gesamt, grün, Lint sauber.
      - [x] **Am Gerät gegengeprüft** (01.10.2026, 12:04 Uhr):
            ```
            12:04:17  Startgrund: AFTER_INTERRUPTION
            12:04:18  Modell bereit (sofort aktivieren: false)
            12:04:19  Wiederanlauf nach Unterbrechung - bleibt stumm
            ```
            Stephan hat bestätigt: läuft sauber, wenn er nichts sagt.
      - [x] **Gegenbeweis auf der alten 0.6.14**, die parallel lief – genau
            der Fassung, die bei den Testpersonen liegt:
            ```
            12:04:54  erkannt [ASKING_NAME]: "die sprachsteuerung wurde vom
                      telefon unterbrochen und läuft jetzt wieder ..."
            12:04:54  Antwort: "... habe ich in den Kontakten nicht gefunden."
            ```
            Die App hörte ihre eigene Ansage, verarbeitete sie als Namen und
            antwortete mit exakt dem gemeldeten Satz.
      - [ ] **Offen: die Startansage bleibt riskant.** Sie sagt bewusst
            „Sagen Sie: Sprachsteuerung starten" – als Anleitung für
            Blinde ist das wertvoll. Mit der Pause ist sie gedeckt, aber
            Nachhall oder ein zweites Gerät in Hörweite bleiben denkbar,
            und DialOS am PC hört auf dasselbe Wort. Nach der Gerätemessung
            entscheiden.

- [x] ~~**Die App dreht ungefragt die Lautstärke hoch.**~~ **Behoben am
      01.10.2026** – `sorgeFuerHoerbarkeit()` wird beim stillen
      Wiederanlauf übersprungen. Wer nichts sagt, muss auch nicht hörbar
      sein. Der zweite Punkt
      vom 01.10.: „Es ist zwar gut, dass sich die App die Lautstärke
      einstellt, aber sie geht automatisch auf laut, wenn man die App nicht
      öffnen möchte." `sorgeFuerHoerbarkeit()` läuft bei **jedem**
      `onEngineReady`, also auch beim stillen Wiederanlauf nach einem
      Abschuss durch Android – ohne jede Nutzeraktion. Der Grund dafür ist
      gut (eine unhörbare Ansage ist wertlos, siehe `VolumeController`
      Zeile 39–43), die Nebenwirkung ist es nicht: Wer das Telefon bewusst
      leise gestellt hat, wird überfahren.

      Hängt am Punkt darüber: Wenn die App nach einem Wiederanlauf gar
      nicht mehr ungefragt redet, braucht sie dort auch keine Lautstärke
      anzuheben. Dann löst sich das von selbst.

- [x] ~~**Entscheiden, ob die Unterbrechungsansage überhaupt bleiben
      soll.**~~ **Entschieden am 01.10.2026: ersatzlos gestrichen.** Sie
      meldete nicht die Störung, sondern deren Ende – da ist alles in
      Ordnung und es gibt nichts zu tun. Der Fall, für den sie gebaut war
      (Dienst weg und kommt nicht wieder), ließ sich damit gar nicht
      melden: Eine abgeräumte App kann nicht sprechen. `prefs.interruptions`
      zählt weiter und soll später ein Angebot auslösen – beim nächsten
      Einschalten durch den Nutzer, als Frage statt als Rat. Der
      ursprüngliche Punkt lautete:
      `say_after_interruption` erklärt den Akku-Optimierungs-Punkt in den
      Einstellungen. Für sie ist dieser Rat nicht umsetzbar, und die
      Ansage kommt unangekündigt aus einem stillen Telefon. Denkbar wäre:
      ganz weglassen und nur in der Mitteilung vermerken, oder einmal pro
      Tag statt bei jedem Wiederanlauf. Das ist eine Produktentscheidung –
      Stephan fragen, nicht selbst entscheiden.

- [x] ~~**Der ausgeschaltete Hotword-Schalter schweigt.**~~ **Gefunden und
      behoben am 21.09.2026 (0.6.14).** Die App erkannte „sprachsteuerung
      starten" zweimal einwandfrei – im Protokoll wörtlich nachzulesen – und
      tat nichts, weil in den Einstellungen „Auf ‚Sprachsteuerung starten'
      hören" ausgeschaltet war. Keine Ansage, kein Ton, keine Reaktion.
      Derselbe Fehlertyp wie 0.6.11, nur eine Ebene höher: Wer den Bildschirm
      nicht sehen kann, hat keine Möglichkeit, „hört mich nicht" von
      „ignoriert mich absichtlich" zu unterscheiden, und sucht den Fehler bei
      der eigenen Aussprache. Genau so ist die Meldung entstanden, das
      Aktivierungswort funktioniere nicht. Die Ansage beginnt deshalb mit
      „Ich habe Sie verstanden" und kommt einmal je Aus-Phase.

- [ ] **Anbieten, den Schalter per Sprache wieder einzuschalten.** Der
      Hinweis aus 0.6.14 nennt den Weg zum Schalter – aber das Navigieren
      dorthin ist genau das, was dieser Zielgruppe schwerfällt. Besser wäre:
      „Soll ich es wieder einschalten?" Das braucht einen neuen
      Dialogzustand und ist deshalb bewusst nicht mehr in 0.6.14 gegangen,
      das ohnehin 0.6.13 hinterherlief.

- [ ] **Überlegen, ob der Schalter so leicht erreichbar sein soll**, wenn
      sein Ausschalten die Kernfunktion der App stilllegt.

- [ ] **Die Testperson gezielt danach fragen**, ob bei ihr dieser Schalter
      aus ist.
      Ihre Meldung passt genau darauf, und es wäre die einfachste Erklärung.

- [ ] **Der Zähler der vergeblichen Versuche ist nur am Gerät prüfbar.**
      Der Kern von 0.6.15 – nach drei Fehlschlägen hört die App auf – hat
      **keinen** Unit-Test, weil `DialogController` einen Android-`Context`
      braucht und das Projekt nur `junit` als Testabhängigkeit hat. Der
      `CommandParser`-Teil derselben Änderung ist dagegen getestet
      (`EigenlebenTest`). Am Gerät zu prüfen: dreimal Unsinn sagen → Ansage
      und Ende; zweimal Unsinn, dann ein richtiger Name → Zählung beginnt von
      vorn; im Ziffernmodus dreimal Unsinn → die Ziffern bleiben erhalten und
      werden zur Bestätigung vorgelesen.

- [ ] **`DialogController` testbar machen.** Er ist das Herz der App und das
      einzige größere Stück ohne Test. Robolectric wäre der Weg; das ist eine
      eigene Aufgabe und keine, die man neben einer Fehlerbehebung mitmacht.

- [ ] **Es gibt keine CI.** Tests sind vorhanden, aber `.github/workflows/`
      existiert nicht – jeder Release hängt damit an einer Prüfung auf einem
      einzigen Rechner. Beim 0.6.13-Release hat sich gezeigt, wie schnell das
      schiefgeht: Ein durch `tail` geleiteter Gradle-Aufruf meldete Erfolg,
      und das begutachtete Bundle war fünf Wochen alt. Das Hindernis ist
      bekannt: `prepareVoskModel` lädt 46 MB, das braucht im Workflow einen
      Cache. Für `testDebugUnitTest` ist zu prüfen, ob das Modell überhaupt
      nötig ist – dann wäre ein schlanker Test-Workflow ohne Download möglich.

- [x] ~~**„MA40" wird nicht gefunden**~~ **Behoben in 0.6.15.** Zahlwörter
      werden jetzt zu Ziffern gemacht und zerlegte Namen wieder zusammen-
      gesetzt, beides zusätzlich und als Maximum. Offen bleibt allein „Heli",
      siehe unten.

- [ ] **„Heli" wird nicht gefunden** (Bericht einer Testperson,
      27.09.2026). Ausdrücklich **nicht** die Lautstärke: „Beidemale war es
      still in meiner Umgebung." Der Zähler aus 0.6.15 hilft hier also nicht –
      er verhindert nur das endlose Nachfragen, nicht das Nichtfinden.

      **Der Fall ist anders gelagert als MA40 – und deshalb offen.** Dort war
      nachweisbar, dass es nie funktionieren konnte. Hier trafen fast alle
      plausiblen Verhörer schon vor 0.6.15 (Schwelle ist
      `NameMatcher.THRESHOLD` = 0,62):

      | gesprochen | gegen „Heli" | |
      |---|---|---|
      | `heli`, `helli`, `helly`, `eli`, `heil`, `helle`, `hely` | 0,825–1,000 | Treffer |
      | `geli` | 0,750 | Treffer |
      | `he li` | 0,800 / zusammengezogen 1,000 | Treffer |
      | `hell ich` | 0,500 / zusammengezogen 0,571 | **daneben** |
      | `heidi` | 0,600 | daneben |

      Es müsste also ein deutlicher Verhörer gewesen sein – etwa eine
      Zerlegung in zwei vollwertige Wörter wie „hell ich". Das ist eine
      Vermutung, keine Messung. **Nicht ins Blaue ändern:** Die Schwelle zu
      senken, um 0,571 einzufangen, würde Falschtreffer erzeugen, und
      Kontaktnamen mit vier Buchstaben sind gegenüber Levenshtein ohnehin
      empfindlich (ein Fehler kostet dort 0,25).

      **Was fehlt, ist der Wortlaut.** Die App nennt vor „habe ich in den
      Kontakten nicht gefunden" genau das, was sie gehört hat – die Bitte,
      das einmal zu notieren, steht in der Mail an sie.

- [x] ~~**Eine im Namenszustand gesagte Rufnummer wird als Name gesucht.**~~
      **Behoben in 0.6.15:** Findet die App keinen Kontakt und ergeben die
      Wörter mindestens sechs Ziffern, liest sie die Nummer zur Bestätigung
      vor. Ursprünglicher Befund:
      Die Testperson hat die Nummer der MA40 angesagt und „das habe ich in den
      Kontakten nicht gefunden" gehört. Wer eine Nummer sprechen will, muss
      derzeit erst „Nummer wählen" sagen – ein Zauberwort vor der
      natürlichsten Handlung. `GermanNumbers.toDigits` erkennt die Ziffern
      bereits sicher (gemessen: „null eins sieben sieben drei vier fünf sechs
      sieben acht" → `0177345678`, zehn Ziffern), während „ma vierzig" nur
      zwei ergibt – eine Schwelle von etwa sechs Ziffern trennt beides sauber.

### Zu prüfen

- [ ] **Vosk verhört die Zahlwörter – und `GermanNumbers` kennt die Verhörer
      nicht.** Am 28.09.2026 am Gerät gemessen, zwei Versuche mit derselben
      gesprochenen Folge „null eins sieben acht vier sechs":

      | gesprochen | erkannt | fehlt |
      |---|---|---|
      | null eins sieben acht vier sechs | `null ein sieben acht vier sex` | eins, sechs |
      | null eins sieben acht vier sechs | `nur eins sieben acht viel sechs` | null, vier |

      Statt sechs Ziffern kamen beide Male nur vier zusammen – unter
      `DialogController.MIN_RUFNUMMER_ZIFFERN`. Die Folge wurde deshalb als
      Name gesucht („nur eins sieben acht viel sechs habe ich in den
      Kontakten nicht gefunden"), und der anschließende Test der
      Korrigieren-Funktion lief ins Leere, weil es gar keine Ziffern gab.

      **Betrifft auch das reguläre Diktieren**, nicht nur den neuen Weg: Dort
      wird jede verhörte Ziffer mit „Das war keine Ziffer" quittiert.

      Vor dem Beheben messen, nicht raten – so wie beim Aktivierungswort am
      21.09.2026:

      - Welche Verhörer kommen **systematisch** vor? Bisher belegt: `ein`→1,
        `sex`→6, `viel`→4, `nur`→0.
      - Welche davon sind **sicher genug**? `sex` und `viel` sind im
        Adressbuchkontext harmlos, `ein` und vor allem `nur` sind
        Alltagswörter. `GermanNumbers.toDigits` läuft seit 0.6.15 auch über
        gesprochene Namen – ein zu großzügiges `nur`→0 macht aus „nur ein
        Moment" eine Rufnummer.
      - Möglicher Ausweg statt einer längeren Wortliste: Verhörer nur
        akzeptieren, wenn sie **zwischen** sicher erkannten Ziffern stehen.
        Dann ist der Kontext der Schutz, nicht das Wort.

- [ ] **Eine am Stück gesprochene Ziffernfolge erkennt Vosk nicht
      verlässlich.** Am 28.09.2026 am Gerät gemessen, dieselbe Folge „null
      eins sieben acht vier sechs", vier Versuche:

      | erkannt | brauchbar? |
      |---|---|
      | `null ein sieben acht vier sex` | ja, mit Verhörerliste |
      | `nur eins sieben acht viel sechs` | ja, mit Verhörerliste |
      | `nun alles sie beim auch für sechs` | **nein** |
      | `nun nun als sieben acht für sechs` | **nein** |

      Die letzten beiden sind keine Verhörer einzelner Zahlwörter mehr – die
      Erkennung bricht ganz zusammen. Dagegen hilft keine Wortliste.

      **Vermutete Ursache:** Vosk baut aus dem Gehörten einen sinnvollen
      Satz, und eine Ziffernfolge ist sprachlich unsinnig. Beim regulären
      Diktieren nach „Nummer wählen" werden die Ziffern einzeln mit Pausen
      gesprochen; jede Äußerung ist kurz, und das Sprachmodell kann sie nicht
      zu Wörtern verbiegen. **Ungeprüft** – zu klären wäre, ob die Erkennung
      mit Pausen auch im Namenszustand zuverlässig ist.

      **Folge für 0.6.15:** Der neue Weg „Nummer einfach sagen" ist damit
      nicht verlässlich. Er steht bereits in beiden Hilfen. Entweder er wird
      belastbar (etwa: nur mit Pausen gesprochene Folgen, oder eine eigene
      Grammatik für Ziffern), oder er muss samt Hilfetext wieder raus. Eine
      Funktion, die in der Hilfe etwas verspricht und im Alltag scheitert,
      ist schlimmer als keine – das ist derselbe Fehlertyp wie der
      schweigende Hotword-Schalter aus 0.6.14.

      **Stephans Vorschlag vom 28.09.2026, als Erster zu prüfen:** einen
      einleitenden Satz verlangen – „wähle die Nummer 0 1 7 6 8 0". Das passt
      zur vermuteten Ursache: Das Sprachmodell bekommt einen sprachlich
      sinnvollen Rahmen und muss die Ziffern nicht zu Wörtern verbiegen.
      Messen, bevor gebaut wird – dieselbe Folge mehrfach mit und ohne
      Einleitung sprechen und die Vosk-Ausgaben vergleichen. Fällt die
      Erkennung damit nicht deutlich besser aus, ist der Weg tot und die
      Funktion muss samt Hilfetext zurück.

      **Nicht veröffentlichen, bevor das entschieden ist.**

- [ ] **Handy und PC hören auf dasselbe Aktivierungswort.** Am 28.09.2026 von
      Stephan bemerkt: [DialOS](https://github.com/Stephan-Lefty/DialOS) auf
      dem Rechner und DialOS Mobil reagieren beide auf „Sprachsteuerung
      starten". Wer beides nutzt – und das ist die erklärte Zielgruppe –
      startet mit einem Satz zwei Geräte, die dann gleichzeitig sprechen.

      **Das kann schon jetzt Testpersonen betreffen** und wäre eine
      Erklärung für Berichte über unerwartetes Verhalten. Bei der nächsten
      Rundmail danach fragen, wer DialOS auch auf dem Rechner hat.

      Randbedingungen für die Lösung:

      - Das bisherige Wort **darf nicht ersetzt werden**. Zwölf Testpersonen
        sind darauf eingespielt, und eine stille Änderung wäre genau der
        Fehlertyp, den wir schon zweimal hatten: Die App hört, tut aber
        nichts, und niemand kann sich das erklären.
      - Also eine **Auswahl in den Einstellungen**, Voreinstellung bleibt
        „Sprachsteuerung starten".
      - Der zweite Ruf muss **lang genug** sein. „Handy" allein fällt im
        Alltag zu häufig; die gemessene Sicherheit von 0,70 in
        `CommandParser.WAKE_MIN_RATIO` beruht darauf, dass „sprachsteuerung
        starten" ein langes, im Gespräch seltenes Gebilde ist. Ein kurzer
        Ruf braucht eine eigene Messung, keine Übernahme dieser Schwelle.
      - Kandidaten, noch nicht geprüft: „Telefon starten", „Mobil starten",
        „Sprachsteuerung Telefon". Vor der Entscheidung mit echtem
        Raumgeräusch messen, wie beim Aktivierungswort am 21.09.2026.

- [ ] **„Abschalten" und „Sprachsteuerung ausschalten" meinen Verschiedenes.**
      Am 28.09.2026 beim Gerätetest aufgefallen: Nach dem Sprachkommando
      „abschalten" stand auf dem Bildschirm weiterhin der Knopf
      „Sprachsteuerung ausschalten" – scheinbar ein Widerspruch.

      Es ist keiner. Das Kommando beendet das **Gespräch** (zurück ins Warten
      auf das Aktivierungswort), der Knopf beendet den **Dienst**. Dass der
      Dienst weiterläuft, ist richtig und darf nicht geändert werden: Wer den
      Bildschirm nicht sehen kann, käme sonst per Sprache nicht mehr zurück.

      Falsch ist nur die Sprache drumherum. „Abschalten" weckt die Erwartung
      „ganz aus", und die Ansage danach („Abgebrochen. Sagen Sie
      Sprachsteuerung starten …") benennt den Unterschied nicht. Zu prüfen,
      ob die Ansage nach einem ausdrücklichen Abschaltwort deutlicher sein
      sollte – etwa „Ich höre jetzt nur noch auf das Aktivierungswort" – und
      ob der Knopf anders heißen müsste.

- [ ] **Funktioniert die App mit Kopfhörern?** Am 28.09.2026 von Stephan
      gefragt, als es um den Gerätetest ging – und die Frage ist größer als
      sie klingt: Viele blinde Menschen haben den ganzen Tag ein Headset auf,
      weil der Screenreader sonst mithörbar wäre. Wenn die App damit nicht
      umgeht, trifft das einen erheblichen Teil der Zielgruppe.

      **Im Code steht dazu nichts** – kein `startBluetoothSco`, keine
      Audio-Route, kein `AudioSource`. Die App überlässt Android also die
      Wahl des Mikrofons. Was dabei tatsächlich passiert, ist ungeprüft, und
      zwar getrennt für zwei Fälle: Kabel-Headset mit Mikrofon und
      Bluetooth-Headset. Beim Bluetooth-Fall ist zusätzlich offen, ob die
      Sprachausgabe im Ohr landet und das Mikrofon trotzdem am Telefon
      bleibt – dann hörte die App sich selbst nicht, was gut wäre, oder der
      Nutzer die Ansage nicht, was schlecht wäre.

      Der reguläre Gerätetest läuft bewusst **ohne** Headset: Die Testpersonen
      halten das Telefon in der Hand, und alles andere wäre nicht vergleichbar.

- [ ] **Woher kamen die vier Zählungen am 21.09.2026?** Der Zähler stieg im
      Lauf des Tages von 18 auf 23, bei drei `installDebug`-Läufen und drei
      `force-stop`.

      **Am selben Tag gemessen, und zwei Vermutungen sind damit vom Tisch:**

      - Ein `install -r` zählt **nicht** – Zähler blieb bei 23. Aber nicht,
        weil die Ausnahme aus 0.6.7 greift, sondern weil der Dienst vorher
        aussteigt: Nach dem Update startet er aus dem Hintergrund, bekommt
        kein Mikrofon und beendet sich, bevor `noteStartCause` erreicht ist
        (Protokoll: „Hintergrundstart erkannt, Mikrofon laut System
        erlaubt: false"). Die dokumentierte Begründung stimmt also nicht mit
        dem tatsächlichen Weg überein.
      - Ein `force-stop` zählt – belegt (22 → 23). Das ist richtig so.

      Offen bleibt die Rechnung: drei `force-stop` erklären drei Zählungen,
      gezählt wurden fünf. Zwei sind unerklärt. Verdacht bleibt der Pfad
      über `START_STICKY`, bei dem `intent == null` ist – dann kann
      `expected` gar nicht true werden
      (`intent?.getBooleanExtra(…) == true` ergibt bei null immer false),
      und ein erwarteter Neustart würde als Unterbrechung gelten. Ob dieser
      Pfad je erreicht wird, ist ungeprüft: Die Hintergrundstart-Sperre aus
      0.6.11 könnte ihn abfangen, bevor gezählt wird.

      Warum das zählt: Der Zähler ist die einzige Zahl, mit der sich belegen
      lässt, dass ein Hersteller die App abräumt (siehe Michaelas Xiaomi).
      Zählt er zu großzügig, hält man ein Android-Problem für dringender als
      es ist.

- [x] ~~Kommt nach einem App-Update wirklich eine hörbare Aufforderung?~~
      **Am 21.09.2026 belegt.** Nach `installDebug` stand die
      Benachrichtigung mit `channel=voice_control_boot`, **`importance=4`**
      (also mit Ton und Einblendung) und `category=reminder` im System. Die
      Kernkorrektur aus 0.6.11 greift damit nachweislich – bisher war nur
      der Kanal belegt, nicht die Zustellung im Update-Fall.

      Dabei bestätigt, was für die Testpersonen praktisch wichtig ist: **Nach
      jedem Update ist die Sprachsteuerung aus** und muss über die
      Benachrichtigung neu eingeschaltet werden. Das ist kein Fehler,
      sondern Androids Hintergrundstart-Sperre – aber es gehört in die
      Ankündigung künftiger Updates.

- [ ] **Der Stop-Intent von außen greift nicht.** `am start-foreground-service
      -a org.dialos.mobil.action.STOP` beendete den Dienst am 21.09.2026
      nicht; es blieb nur `force-stop`. Für den Alltag belanglos (der Knopf
      in der App und die Benachrichtigung funktionieren), beim Testen am
      Gerät aber lästig, weil `force-stop` den Unterbrechungszähler
      verfälscht. Nachsehen, ob `onStartCommand` die Aktion beim Start aus
      dem Hintergrund überhaupt erreicht.

### Noch mit der Stimme zu prüfen

- [ ] **Kartenwahl im Gespräch** – die Erkennung der Karten ist auf dem
      Gerät bestätigt („1&1“ und „YELLLOW“), die gesprochene Abfrage selbst
      noch nicht. Prüfen, ob „Eins“ und der Anbietername beide greifen und
      der Anruf über die richtige Karte geht.
- [x] ~~**Aktivierungswort messen.**~~ **Erledigt am 21.09.2026** (Motorola
      edge 50 neo): fünf von sechs Rufen erkannt, der verpasste kam als
      „sprachstörungen starten“ mit 0,78 durch – knapp unter der geratenen
      Schwelle 0,82. Aus einer Viertelstunde Raumgeräusch kein einziger
      Fehlalarm, höchster Wert 0,26. Schwelle deshalb auf 0,70 gesenkt
      (`CommandParser.WAKE_MIN_RATIO`), die echten Sätze liegen als
      Regressionsfälle in `CommandParserTest`. Erschien in 0.6.13.

### Auf echter Hardware prüfen

- [x] ~~Erkennungsrate des Aktivierungsworts messen.~~ **Erledigt am
      21.09.2026**, siehe oben. Offen bleibt die Gegenprobe über einen
      längeren Zeitraum: Eine Viertelstunde Raumgeräusch ist eine Stichprobe,
      kein Alltag. Wenn aus dem Test Fehlalarme gemeldet werden, gehört die
      Schwelle noch einmal auf den Prüfstand.
- [ ] Prüfen, ob die Erkennung während der eigenen Sprachausgabe wirklich
      still ist (Echo-Problem) – besonders über Lautsprecher.
- [ ] Akkuverbrauch über einen ganzen Tag messen.
- [ ] Verhalten mit Bluetooth-Headset testen (dasselbe AIRHUG 01 wie bei
      DialOS?) – nimmt Vosk dann das Headset-Mikrofon?
- [x] ~~Autostart nach Neustart auf Android 14/15 prüfen.~~ **Geklärt am
      20.09.2026, und es war schlimmer als erwartet:** Der Dienst startet
      gar nicht (`ForegroundServiceStartNotAllowedException`) oder startet
      ohne Mikrofonzugriff. Die Ausweich-Benachrichtigung lief über den
      leisen Kanal und war damit unauffindbar. Behoben in 0.6.11.
- [ ] **Den Flugmodus-Weg am Gerät durchspielen** (0.6.12, ungetestet):
      Flugmodus an, Anruf per Sprache versuchen. Kommt die Ansage sofort?
      Erscheint die Benachrichtigung? Führt ein Tippen wirklich in die
      Flugmodus-Einstellungen? Braucht eine Stimme, ging beim Bauen nicht.
- [ ] **Die Lautstärke-Anhebung im Dienst isoliert prüfen.** Belegt ist nur
      der gemeinsame Weg (Startseite + Dienst). Ob der Dienst allein sie
      anhebt – also beim Aktivierungswort ohne Bildschirm –, ist ungeprüft.
- [ ] Überlegen, was bei aktivem „Bitte nicht stören" geschehen soll. Dann
      verweigert Android die Lautstärkeänderung, und ein Hinweis darüber
      wäre genauso unhörbar wie die Ansage, um die es geht. Vibration?
- [ ] **Am Gerät hören, ob die neue Benachrichtigung wirklich auffällt.**
      Kanal und Zustellung sind belegt, der Ton noch nicht – beim Test lief
      ein Videocall, deshalb ohne Audio geprüft.
- [ ] **Erkennen, wenn die App im laufenden Betrieb das Mikrofon verliert.**
      Der jetzige Schutz greift beim Start. Belegt ist aber auch der Fall,
      dass ein Dienst läuft und taub ist (Warnung „started from background
      can not have microphone access"). Denkbar: Wenn über längere Zeit kein
      einziges Erkennungsergebnis eintrifft, nachfragen statt schweigen.

### Funktionen

- [ ] Anruf annehmen per Sprache („Abheben“ / „Annehmen“) – aktuell kann
      die App nur anrufen, nicht abnehmen. Braucht `ANSWER_PHONE_CALLS`.
- [ ] Auflegen per Sprache.
- [ ] Lautsprecher automatisch einschalten (`EXTRA_START_CALL_WITH_SPEAKERPHONE`),
      damit ein blinder Nutzer das Telefon nicht ans Ohr halten muss –
      als Einstellung.
- [ ] Kurzwahl / Favoriten („Ruf meine Tochter an“) mit eigenen
      Bezeichnungen, die auf einen Kontakt zeigen.
- [ ] **Anrufweg wählbar machen: WhatsApp, Signal, Telegram statt Mobilfunk.**
      Gewünscht aus dem geschlossenen Test (10.09.2026): Im Büro schlechter
      Mobilfunkempfang, gutes WLAN – dort wird ohnehin über WhatsApp
      telefoniert. Denkbar als Voreinstellung oder als Rückfrage vor jedem
      Anruf.
      **Was dafür zu klären ist:** Diese Apps bieten Anrufe über einen
      Kontakt-Eintrag an (eigener MIME-Typ in `ContactsContract.Data`), nicht
      über eine offene Schnittstelle. Es funktioniert also nur für Kontakte,
      die dort auch verknüpft sind – und erfordert eine `<queries>`-Angabe im
      Manifest, um die Apps überhaupt zu sehen. **Nicht verwechseln mit dem
      SMS-Befund von 0.6.0:** Dort ging es ums Nachrichtenversenden, das
      tatsächlich keine Schnittstelle hat. Anrufe sind eine andere Frage und
      ungeprüft.
      Das Versprechen "keine Internetberechtigung" bleibt unberührt – den
      Anruf führt die andere App aus, nicht DialOS Mobil.
      Samuel selbst sieht es als Wunsch für eine spätere Version.
- [ ] Piep-Ton vor dem Zuhören (wie `dialos-start-ansage.py` bei DialOS –
      dort war ein fehlendes Startsignal ein echter Bug).

### Aus dem geschlossenen Test (ab 2026-09-05)

- [ ] **Vier Vorschläge aus der Praxis, 28.10.2026.** Von jemandem, der
      beruflich mit der Zielgruppe arbeitet („viele unserer Klienten") –
      die erste Rückmeldung, die nicht aus der eigenen Nutzung kommt,
      sondern aus der Beobachtung vieler. Entsprechend gewichtet.

      **1. Die Frage verschweigt die Hälfte der App.** „Wen möchten Sie
      anrufen?" klingt, als müsse ein Kontakt gespeichert sein. Nummern
      versteht die App aber auch. Sein Beispiel sitzt: Klienten bekommen
      „einen Zettel mit einer riesengroß aufgeschriebenen Nummer, die sie
      so aber nicht anrufen könnten". Das ist kein Schönheitsfehler,
      sondern eine halbe App, die niemand findet.

      Sein Vorschlag war „Welchen Kontakt oder welche Telefonnummer möchten
      Sie anrufen?". **Nicht ungeprüft übernehmen:** Dieser Satz fällt bei
      *jeder* Runde, und doppelte Länge bei jedem Mal ist für diese Gruppe
      ein echter Preis. Besser getrennt: `say_ready` (einmal beim
      Einschalten) nennt beide Wege, `say_ask_who` (jede Runde) bleibt
      kurz. Zwei Zeichenketten je Sprache.

      **2. Gleichnamige Vorschläge sind nicht unterscheidbar.** Gemeldet:
      „Möchten Sie X oder X zuhause anrufen?" – welche Nummer
      dahintersteckt, sagt die App nicht. `askWhichContact` liest nur
      `match.name` vor. Die Nummern liegen aber vor
      (`ContactMatch.entries`), die Ansage ist also machbar.

      **Nicht die ganze Nummer vorlesen.** Eine elfstellige Nummer je
      Vorschlag macht die Auswahl unzumutbar lang, und sie wird laut
      vorgelesen, womöglich in fremder Gegenwart. Besser die Art (mobil,
      privat, Arbeit) und – wenn die gleich oder leer ist – die letzten
      vier Ziffern. Sein Zusatz „zumindest ggf. in den Einstellungen
      aktivierbar" ist der richtige Instinkt.

      **3. „Die 0 wird am Anfang oft als 9 verstanden."** Das deckt sich
      mit der Messung vom 07.10.2026 auf einem anderen Gerät und mit einer
      anderen Stimme – damals wurde „wählen null" als „windeln neuen"
      erkannt. **Damit ist es kein Einzelfall mehr, sondern belegt.**

      Ein Gedanke dazu, der noch zu prüfen ist: Eine deutsche Rufnummer,
      die man wählt, beginnt praktisch nie mit einer Neun – Ortsnetze und
      Mobilfunk fangen mit Null an. Eine diktierte Nummer, die mit 9
      beginnt und Länge einer Vollnummer hat, ist also mit hoher
      Wahrscheinlichkeit ein verhörtes „null". Statt still zu raten könnte
      die App genau dann nachfragen: „Beginnt die Nummer mit neun oder mit
      null?" Eine Rückfrage nur im verdächtigen Fall, nicht immer.
      **Vor dem Bauen messen**, wie oft das vorkommt und ob die Annahme zu
      Ortsnummern ohne Vorwahl hält.

      **4. Ein Übungs- oder Demomodus.** Sein Argument: Wer nicht
      smartphone-gewohnt, älter und sehbehindert ist, braucht
      Eingewöhnung – kann zum Üben aber schlecht jedes Mal jemanden
      anrufen und fragen, ob es geklappt hat. Also ein Ablauf, der alles
      durchspielt und am Ende **keinen Anruf auslöst**.

      Das ist der aufwendigste der vier Punkte und zugleich der mit dem
      größten Hebel. Zwei Dinge sprechen zusätzlich dafür: Es gibt bisher
      **keine Möglichkeit, die App gefahrlos auszuprobieren** – jeder
      Versuch ruft jemanden an. Und es würde die Nutzung erhöhen, die
      zurzeit bei null aktiven Nutzern pro Tag liegt.

      **Stand 29.10.2026:**

      - **Punkt 1 ist gebaut** und geht am 01.11. mit 0.6.19 raus.
      - **Punkt 2 ist gebaut**, liegt aber auf dem Zweig
        `nach-der-testphase` und **nicht auf `main`** – sonst führe er am
        Sonntag mit. Zehn Tests, Logik in `Unterscheidung`. Zusammenführen,
        sobald die vierzehn Tage durch sind.
      - **Punkt 3, Antwort vom 01.11.2026:** „Wenn ich es besonders betone,
        versteht er es schon." Damit ist es **kein fester Verhörer**,
        sondern hängt an der Sprechweise – was zur Messung vom 07.10.
        passt, bei der die erste Ziffer beim schnellen Sprechen zerfiel.
        Folge für den Entwurf: An der Erkennung ist wenig zu holen, die
        Nachfrage bei einer führenden Neun bleibt der richtige Weg.
        Vorsicht bei „betonen": Lautes Sprechen macht es nachweislich
        schlechter (siehe 0.6.17). Gemeint ist vermutlich deutlicher und
        langsamer – das wäre vor dem Bauen zu trennen.
      - **Punkt 4 ist entworfen**, nicht gebaut:
        [docs/uebungsmodus-entwurf.md](uebungsmodus-entwurf.md). Der
        Entwurfspunkt dort ist nicht der Ablauf, sondern die Gefahr: Jemand
        übt, vergisst es und glaubt später, er habe angerufen.
      - **Antwort ist am 29.10.2026 raus**
        ([docs/mail-antwort-praxisvorschlaege.md](mail-antwort-praxisvorschlaege.md)).
        **Wir warten jetzt auf eine Angabe, die nur er liefern kann:** ob
        die Neun am Anfang auch bei *langsamem* Sprechen auftritt. Kommt
        keine Antwort, nicht nachfassen – er hat schon mehr gegeben als
        die meisten; dann eben ohne diese Angabe messen.

- [ ] **Die erste Rückmeldung ohne einen einzigen Fehler** – vom Wochenende
      25./26.10.2026. Eine Testperson schreibt sinngemäß: Sie nutze die App
      sehr selten, installiert habe sie sie aber, und wenn sie sie nutze,
      funktioniere es gut.

      **Was das klärt:** Die fünf monatlich aktiven Geräte bei zehn
      Anmeldungen sind kein technischer Befund. Wir haben die Lücke als
      mögliche Abstürze oder stille Aussetzer gelesen – mindestens in einem
      Fall ist es schlicht seltener Gebrauch. Bevor hier jemand eine
      Fehlersuche beginnt: erst fragen, ob überhaupt benutzt wurde.

      **Was offen bleibt, und das ist der ernstere Teil:** Googles Prüfung
      für den Produktionszugriff sieht sich seit 2026 **echte Nutzung** an,
      nicht nur Installationen. Zwölf Geräte, auf denen die App liegt und
      nichts tut, könnten zu wenig sein. Das ist bisher eine Annahme aus
      der Recherche, kein belegter Ablehnungsgrund – **vor dem Beantragen
      des Produktionszugriffs nachprüfen**, was dort tatsächlich verlangt
      wird, statt es zu vermuten.

      **Noch nicht gefragt:** auf welcher Fassung sie ist. Die Rückmeldung
      kam am Wochenende, die Mail zu 0.6.18 ging erst am 26.10. heraus.

- [x] ~~Widget auf einem Gerät prüfen.~~ **Erledigt am 09.09.2026** auf dem
      Motorola edge 50 neo: volle Breite, Farbe und Text wechseln
      zuverlässig, ein Tippen startet den Dialog (nicht nur die App),
      TalkBack liest die richtige Beschreibung. Dabei fiel auf, dass der
      Text „Jetzt sprechen" sachlich falsch war – behoben in 0.6.7.
- [ ] Widget auf einem **schmalen** Gerät prüfen. Getestet ist bisher nur
      ein 1200 px breiter Bildschirm.
- [x] ~~Das Anbieten des Widgets am Gerät prüfen.~~ **Erledigt am
      09.09.2026** auf dem Motorola: Knopf erscheint nur ohne vorhandenes
      Widget, der Launcher zeigt den Bestätigungsdialog mit Vorschau,
      „Hinzufügen“ legt den Balken hin, danach ist der Knopf weg.
- [ ] Dasselbe **auf einem Xiaomi** prüfen. Dort stand
      „Startbildschirmverknüpfungen“ auf rot – möglicherweise scheitert die
      Anfrage genau daran, und dann greift der Rückfallhinweis.
- [x] ~~Unterbrechungserkennung am Gerät gegenprüfen.~~ **Erledigt am
      09.09.2026:** Mit `adb shell am force-stop` ausgelöst, der Startgrund
      wurde korrekt als `AFTER_INTERRUPTION` erkannt und gezählt. Dabei fiel
      auf, dass auch App-Updates mitgezählt wurden – behoben in 0.6.7, weil
      der Zähler sonst als Diagnosewerkzeug wertlos wäre.
- [ ] Die **Ansage** nach einer Unterbrechung noch hören. Bisher ist nur
      belegt, dass der Fall erkannt und gezählt wird; dass die App es auch
      ausspricht, ist ungeprüft (beim Test lief die Erkennung noch nicht,
      als der Dienst neu startete).
- [x] ~~Klären, ob Michaelas Beobachtung der Fehlansage entspricht oder einem
      echten Abschuss.~~ **Geklärt am 09.09.2026: echter Abschuss.** Die App
      sagt nichts und wird einfach still, die Benachrichtigung verschwindet.
      Gerät ist ein **Xiaomi Redmi 13C**, die Akku-Optimierung war bereits
      ausgenommen – es ist also die MIUI-eigene Prozessverwaltung, nicht der
      Android-Standardmechanismus.
- [x] ~~Xiaomi/MIUI-Hinweis aufnehmen.~~ Steht seit 09.09.2026 in
      [docs/xiaomi-einstellungen.md](xiaomi-einstellungen.md), **abgelesen
      von einem echten Gerät**, nicht geraten. Die entscheidende Einstellung
      heißt „Hintergrund-Autostart“ und ist ab Werk für fast alle Apps aus.
- [ ] **Den Xiaomi-Hinweis in die App holen.** Die Datei hilft nur, wer sie
      liest – die Zielgruppe liest kein GitHub. Kurzfassung in „Infos &
      Einstellungen“, sinnvollerweise nur auf Xiaomi-Geräten eingeblendet
      (`Build.MANUFACTURER`), damit sie andere nicht verwirrt.
- [ ] **Prüfen, ob das Widget auf Xiaomi überhaupt platziert werden kann.**
      Auf dem geprüften Gerät steht „Startbildschirmverknüpfungen“ auf rot.
      Ob das auch Widgets betrifft, ist unklar – am Gerät nachsehen.
- [ ] Andere Hersteller ergänzen (Samsung, Huawei, Oppo, OnePlus), sobald
      jemand mit so einem Gerät seine Einstellungen zeigt. Nach demselben
      Verfahren: abgelesen, nicht geraten.
- [ ] Prüfen, ob die App die herstellereigene Einschränkung selbst erkennen
      kann, statt nur allgemein zu warnen. Wenn der Zähler in „Infos &
      Einstellungen“ hochläuft, obwohl die Akku-Optimierung ausgenommen ist,
      liegt genau dieser Fall vor – daraus ließe sich ein gezielter Hinweis
      ableiten.

- [ ] **Nachfragen, ob eine Nadine im Adressbuch steht.** Ein Tester meldete,
      „Nadine anrufen“ habe Martins vorgeschlagen. Der Code erklärt das
      nicht: Nadine bekommt 0,97, Martin 0,32, und die Klangcodes sind
      verschieden (626 gegen 6726). Vermutlich hat schon Vosk etwas anderes
      verstanden. Ohne Protokoll ist es Raten.
- [ ] **Erkennung von Vornamen mit Schweizer Akzent.** Derselbe Tester
      spricht Schweizerdeutsch und hatte auch auf Hochdeutsch
      Erkennungsprobleme bei Vornamen. Prüfen, ob das ein Akzent- oder ein
      Modellproblem ist.
- [ ] **Schweizerdeutsch klar in die Store-Beschreibung schreiben.** Wird
      nicht verstanden, das Vosk-Modell ist auf Hochdeutsch trainiert. Lieber
      vorher sagen als hinterher enttäuschen.
- [ ] Prüfen, ob die vier Tempostufen die richtigen sind – 1,6 könnte für
      geübte Sprachausgabe-Nutzer immer noch zu langsam sein.

### Technik

- [ ] **`TODO.en.md` hat Rückstand – rund 400 Zeilen.** Am 07.10.2026
      aufgefallen: Die englische Fassung hat 575 Zeilen, die deutsche 974.
      Ihr fehlen sämtliche Einträge ab dem 01.10. und der ganze Abschnitt
      zur Gewinnung von Testpersonen über die Selbsthilfeverbände.

      Die Einträge vom 07.10. und ein Kopfhinweis auf den Rückstand sind
      nachgetragen; der Rest nicht. Das ist eine eigene Sitzung wert, denn
      es geht nicht ums Übersetzen allein: Die Reihenfolge der Punkte soll
      in beiden Dateien übereinstimmen, sonst findet man nichts wieder.

      Die deutsche Fassung ist die maßgebliche. Wer am Rückstand arbeitet,
      sollte beide Dateien nebeneinander durchgehen und nicht abschnittweise
      übersetzen – beim abschnittweisen Vorgehen ist der Rückstand
      überhaupt erst entstanden.

- [ ] **Native Bibliotheken auf 16-KB-Speicherseiten ausrichten.** Die Play
      Console meldet das unter „Für deinen nächsten Release" als *Erfordert
      Aktion*: Auf Geräten mit 16-KB-Arbeitsspeicher-Seitengröße kann die App
      abstürzen oder sich gar nicht erst installieren. Für die Zielgruppe wäre
      ein stiller Absturz beim Start das schlimmste Fehlerbild.

      **Am 21.09.2026 gemessen statt geraten** (`readelf -lW` auf die
      `.so`-Dateien im Bundle, Architektur arm64-v8a):

      - `libjnidispatch.so` aus jna 5.13.0: `LOAD align 0x10000` = 64 KB.
        **Schon in Ordnung.** Das bisher hier vermutete JNA-Problem gibt es
        nicht, ein jna-Upgrade ist dafür nicht nötig.
      - `libvosk.so` aus vosk-android 0.3.47: `LOAD align 0x1000` = 4 KB.
        **Der alleinige Übeltäter.**
      - Zum Vergleich heruntergeladen und nachgemessen: vosk-android 0.3.75
        liefert `0x4000` = 16 KB. **Der Fix ist eine Zeile in
        `app/build.gradle.kts`.**

      Ebenfalls am 21.09.2026 richtiggestellt: Hier stand, das müsse „bewusst
      erst nach den 14 Tagen" geschehen, weil ein Release mitten im Test die
      Zählung störe. Das stimmt nicht. Google zählt, wie lange genug
      angemeldete Tester die App installiert haben, nicht wie lange eine
      bestimmte Version liegt. Der wirkliche Grund zu warten ist ein anderer,
      siehe nächster Punkt.
- [ ] `vosk-android` von 0.3.47 auf 0.3.75 heben. Behebt das 16-KB-Thema
      (siehe oben), ist aber **kein Einzeiler zum Nebenbei-Mitnehmen**: Es
      sind 28 Versionen der Spracherkennung selbst. Zwei Dinge gehören
      danach am Gerät geprüft, nicht angenommen:

      1. Ob das mitgelieferte deutsche Modell unverändert passt.
      2. Ob sich die Erkennungsqualität verschiebt. Die am 21.09.2026
         gemessenen Schwellwerte des Aktivierungsworts
         (`CommandParser.WAKE_MIN_RATIO`, Regressionsfälle in
         `CommandParserTest`) stammen aus Ausgaben von **0.3.47**. Mit einer
         neuen Erkennungs-Bibliothek ist diese Messung hinfällig und muss
         wiederholt werden.

      Dringend wird es, wenn Produktionszugriff beantragt wird; für den
      geschlossenen Test bleibt es eine Warnung.
- [ ] Prüfen, ob ein grammatikbeschränkter Erkenner im Wartezustand Akku
      spart, ohne beim Umschalten Sprache zu verlieren (siehe Begründung
      im README).
- [ ] Release-Build signieren und den Signaturschlüssel sichern.
- [ ] Entscheiden, ob die App in den Play Store soll. Falls ja:
      `REQUEST_IGNORE_BATTERY_OPTIMIZATIONS` und `CALL_PHONE` brauchen eine
      Begründung, und der Play Store verlangt für `CALL_PHONE` eine
      Kernfunktions-Erklärung.
- [ ] Verhalten prüfen, wenn während des Dialogs ein Anruf hereinkommt.

### Zusammenspiel mit DialOS

- [ ] Klären, ob Handy und Laptop dieselben Kontakte teilen sollen und wie
      (Nextcloud-Kontakte über CardDAV?).
- [ ] Einheitliche Befehlssprache zwischen DialOS-Desktop und DialOS Mobil –
      der Desktop nutzt hassil, hier ist die Erkennung handgeschrieben.
      Perspektivisch sollten beide dieselben Sätze verstehen.
- [ ] Im DialOS-Repo (README + `docs/`) auf DialOS Mobil verweisen.

## ✅ Erledigt

- [x] **Rufnummern diktieren ist brauchbar geworden** (0.6.4) – 2026-09-06.
      Die App las nach jedem Ziffernblock die ganze bisherige Nummer vor und
      war dabei taub; wer weiterdiktierte, verlor genau diese Ziffern. Dazu:
      45 statt 15 Sekunden Wartezeit beim Diktieren, keine kommentarlos
      verworfene Nummer mehr bei Zeitablauf, eine Anleitung an der Stelle,
      wo sie gebraucht wird, und „letzte Ziffer löschen“ statt alles oder
      nichts. Einzelheiten im [Änderungsprotokoll](README.md#änderungsprotokoll).

- [x] **Fünf Befunde aus dem geschlossenen Test behoben** (0.6.3) –
      2026-09-05. „Ja bitte“ und „nein danke“ werden verstanden, gleich
      klingende Namen verdrängen den gemeinten nicht mehr, Nummerntypen
      („privat“, „mobil“, „Arbeit“) funktionieren im Befehl und als Antwort,
      die Sackgasse nach „Das habe ich nicht verstanden“ ist weg, und die
      Ansage nach der Wartezeit behauptet nicht mehr, die App höre auf.
      Einzelheiten im [Änderungsprotokoll](README.md#änderungsprotokoll).

- [x] Sprechgeschwindigkeit und Stimme der Sprachausgabe einstellbar –
      2026-09-05. Vier Tempostufen und die deutschen Stimmen des Geräts,
      über Knöpfe zum Weiterschalten statt Schieberegler, mit Hörprobe nach
      jedem Tippen.

- [x] Lizenz festgelegt: Apache 2.0, mit NOTICE-Datei für Vosk, das
      Sprachmodell, JNA und AndroidX – 2026-08-19

- [x] **Erster vollständiger Anruf per Sprache auf echter Hardware**
      (Motorola edge 50 neo, Android 16) – 2026-08-19. Aktivierungswort,
      Namenserkennung („carola stören" → Carola Stern), Bestätigung,
      Kartenwahl und Gesprächsaufbau. Zwei Fehler dafür behoben, siehe
      Änderungsprotokoll 0.6.1.
- [x] Kartenwahl per Sprache bei zwei SIM/eSIM, Version und
      GitHub-Link in den Einstellungen, größeres Logo – 2026-08-19
- [x] **Kurznachrichten per Sprache** (SMS) – 2026-08-19. WhatsApp bewusst
      verworfen: keine Sende-Schnittstelle, auf dem Gerät nachgeprüft.
- [x] Kontrast-Umschalter (schwarz/gelb) und Lautstärke-Umschalter
      (50 %/100 %) in der Kopfzeile, auf dem Gerät geprüft – 2026-08-19
- [x] Schaltfläche „Jetzt sprechen“ entfernt (redundant zu Hauptschalter
      und Kachel) – 2026-08-19
- [x] **Erster Lauf auf echter Hardware** (Motorola edge 50 neo, Android 16)
      – 2026-08-19. Stephan hat den Ablauf durchgesprochen, er hat
      funktioniert. Belegt im Log: Vosk-Modell entpackt (91 MB im externen
      App-Ordner), `Background started FGS: Allowed` für den
      Mikrofon-Dienst, acht Zustandswechsel des Dialogs, sauberes
      Ausschalten.
- [x] Material-You-Farben (`DynamicColors`) wieder entfernt – sie hatten
      das DialOS-Blau durch vom Hintergrundbild abgeleitete Olivtöne
      ersetzt und den Kontrast dem Zufall überlassen – 2026-08-19
- [x] Projekt aufgesetzt (Kotlin, Gradle 8.14.3, AGP 8.13, minSdk 26,
      targetSdk 36) – 2026-08-19
- [x] Vosk offline eingebunden, deutsches Modell wird beim Build geladen
      und liegt nicht im Repo – 2026-08-19
- [x] Aktivierungswort „Sprachsteuerung starten“ – 2026-08-19
- [x] Kontaktsuche mit Kölner Phonetik, Levenshtein und wortweisem
      Vergleich, inklusive Rückfrage bei mehreren Treffern – 2026-08-19
- [x] Deutsche Zahlwörter → Ziffern, Nummer diktieren – 2026-08-19
- [x] Bestätigung vor dem Wählen, abschaltbar – 2026-08-19
- [x] Wählen über `TelecomManager.placeCall` statt `ACTION_CALL` – 2026-08-19
- [x] Schnelleinstellungs-Kachel, Startsymbol-Kurzbefehl, Assistenten-Aufruf
      als zusätzliche Startwege – 2026-08-19
- [x] Barrierefreie Oberfläche (große Schaltflächen, Live-Region) – 2026-08-19
- [x] Logo und Farben aus DialOS übernommen – 2026-08-19
- [x] 22 Unit-Tests für Namensvergleich, Zahlwörter und Befehlserkennung,
      alle grün – 2026-08-19
- [x] Debug-APK gebaut (63 MB), Lint ohne Fehler – 2026-08-19
