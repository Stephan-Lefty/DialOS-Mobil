# Drehplan: Schritt für Schritt aufnehmen

Stand 10.12.2026. Dies ist die **Ausführungsanleitung** zum Drehbuch
([video-nach-der-installation.md](video-nach-der-installation.md)). Das
Drehbuch sagt, *was* gesagt wird und warum; dieser Plan sagt, *wie* es
aufgenommen wird, damit es nicht wieder scheitert.

## Warum in Abschnitten und nicht am Stück

Am 10.12.2026 entstanden vier Takes am Stück. Alle vier sind unbrauchbar.
Zwei Ursachen, beide gemessen:

1. **Nach einem Anruf kommt das Mikrofon des Bildschirmrekorders nicht
   zuverlässig zurück.** In zwei von vier Takes blieb die Tonspur bis zum
   Ende leer – in einem davon 88 Sekunden lang, gemessen bei −85,9 dB RMS,
   also digitale Stille. Die Erzählung war gesprochen (das Protokoll der
   App hat sie mitgeschrieben), aber nicht aufgenommen. In den anderen
   beiden Takes kam der Ton zurück. **Es ist nicht vorhersagbar.**
2. **Sprechen und Bedienen gleichzeitig hält niemand drei Minuten durch.**
   In jedem der vier Takes brach die Erzählung nach dem Anruf ab, obwohl
   davor alles saß.

Daraus folgt die Regel, die diesen Plan trägt:

> **Jeder Abschnitt ist eine eigene Aufnahme. Der Anruf steht allein.
> Nach dem Anruf wird die Aufnahme beendet – immer.**

Kein Abschnitt dauert länger als etwa 40 Sekunden. Geht einer schief,
wird nur dieser eine wiederholt und nicht das ganze Video. Das Zusammen­
fügen übernehme ich; Schnitte zwischen den Abschnitten fallen nicht auf,
weil die App dazwischen ruhig steht.

## Rollenverteilung

- **Stephan spricht.** Mehr nicht, außer wo ausdrücklich „antippen" steht.
- **ClaudIA bedient per Kabel**, wo es ohne Hände geht (Widget antippen,
  App öffnen, Zustand setzen), und liest das Protokoll mit.
- **Die Aufnahme startet und stoppt Stephan** über die Kachel – das muss
  am Gerät passieren, weil `adb shell screenrecord` keinen Ton aufnimmt.

## Vorbereitung (einmalig, vor Abschnitt 1)

Am Gerät:

- Kachel **„Bildschirmaufzeichnung"**: Ton auf **Geräte-Audio und
  Mikrofon**, Kamera **aus**, Berührungspunkte **an**.
- **Widget muss auf einer eigenen Startbildschirmseite liegen**, auf der
  sonst nichts steht. Das Platzieren geht nur von Hand.
  **Achtung:** Ein Zurücksetzen der App (`pm clear`) kann das Widget
  verwaisen lassen – am 10.12.2026 verschwand dabei die ganze Seite.
  Deshalb **erst zurücksetzen, dann das Widget platzieren**, nicht
  umgekehrt.

Per Kabel (ClaudIA):

- `pm clear org.dialos.mobil` – stellt den Erstlauf her, damit die drei
  Einrichtungsknöpfe erscheinen. Gegenprobe: alle vier Berechtigungen
  stehen auf `granted=false`.
- Benachrichtigungsblasen aus, Bildschirm am Kabel wachhalten.
  Beides nach dem Dreh zurücksetzen.
- Protokoll mitlesen: `adb logcat -v time 'DialogController:*'
  'VoiceService:*' '*:S'`.

Kontakt **Heinz Müller** mit der Zweitkarte als Nummer muss stehen,
ebenso `incall_power_button_behavior = 2`.

## Abschnitt 1 – Was das hier ist (ca. 15 s)

**Bild:** Die App ist bereits geöffnet und zeigt „Ausgeschaltet" mit dem
Knopf „Sprachsteuerung einschalten". **Erst dann** die Aufnahme starten –
so kommt der private Startbildschirm nie ins Bild.

**Sprechen:**

> „DialOS Mobil – was nach der Installation passiert. Ich gehe die
> Einrichtung einmal durch, so wie sie beim ersten Start abläuft. Alles,
> was die App sagt, hören Sie mit."

**Aufnahme stoppen.**

## Abschnitt 2 – Berechtigungen (ca. 30 s)

**Aufnahme starten.** Bild: derselbe Startbildschirm der App.

**Sprechen, bevor etwas getippt wird:**

> „Beim ersten Start fragt die App nach drei Dingen. Zuerst die
> Berechtigungen: Mikrofon, Kontakte, Telefonieren und Benachrichtigungen.
> Der Knopf heißt ‚Berechtigungen erteilen'. Hier hilft einmalig eine
> sehende Person – danach nicht mehr."

Dann **antippen** und die Android-Abfragen einzeln bestätigen. Dabei
nichts sagen; die Dialoge sprechen nicht, das ist in Ordnung.

**Aufnahme stoppen.**

## Abschnitt 3 – Akku-Ausnahme und Einschalten (ca. 35 s)

**Aufnahme starten.**

> „Der zweite Knopf heißt ‚Akku-Optimierung ausnehmen'. Ohne ihn schläft
> die App nach einiger Zeit ein und hört das Aktivierungswort nicht mehr.
> Das ist kein Schönheitsfehler, sondern der häufigste Grund, warum sie
> später scheinbar nicht reagiert."

Antippen, bestätigen. Dann:

> „Und der dritte Knopf: ‚Sprachsteuerung einschalten'."

Antippen – und **schweigen**. Erst erscheint „Sprachmodell wird
vorbereitet …", dann spricht die App. Die Ansage **ungeschnitten stehen
lassen**; das ist der wichtigste Moment des Videos.

**Aufnahme stoppen**, sobald die Ansage zu Ende ist.

> **Zu prüfen:** Die bisherige Textfassung behauptet, die App sage hier
> „Sprachsteuerung eingeschaltet. Ich kenne … Kontakte. Sagen Sie:
> Sprachsteuerung starten." Im Protokoll vom 10.12.2026 folgte stattdessen
> direkt „Sprachsteuerung bereit. Sagen Sie einen Namen aus Ihren
> Kontakten …". Beim Dreh mitlesen, was wirklich kommt, und die
> Textfassung danach berichtigen – nicht nach dem Entwurf.

## Abschnitt 4 – Der Anruf (ca. 45 s)

Dieser Abschnitt steht **allein**. Danach wird die Aufnahme beendet,
ohne Ausnahme.

**Aufnahme starten.** Telefon hinlegen, Hände sichtbar weg.

**Die ganze Begleitung vor dem Wählen sprechen** – während des Anrufs
wird nichts aufgenommen:

> „Ab jetzt wird nichts mehr berührt. Ich sage jetzt ‚Sprachsteuerung
> starten', dann den Namen, dann bestätige ich. Weil in diesem Telefon
> zwei SIM-Karten stecken, fragt die App danach noch, über welche
> telefoniert werden soll – mit einer Karte entfällt dieser Schritt."

Dann nur noch die Befehle, dazwischen jede Ansage abwarten:

| Gesagt | Die App antwortet |
|---|---|
| „Sprachsteuerung starten" | „Sprachsteuerung bereit. Sagen Sie einen Namen aus Ihren Kontakten, oder sagen Sie: Nummer wählen. Wen möchten Sie anrufen?" |
| „Heinz Müller" | „Soll ich Heinz Müller anrufen? Sagen Sie Ja oder Nein." |
| „Ja" | „Über welche Karte soll ich anrufen? Für 1&1 sagen Sie 1. Für YELLLOW sagen Sie 2." |
| „Eins" | „Ich rufe Heinz Müller an." |

**Den Namen schlicht sagen, nicht in einem Satz.** Am 10.12.2026
scheiterte „ich möchte Heinz Müller anrufen" – die App antwortete
„… habe ich in den Kontakten nicht gefunden". „Heinz Müller" allein
wurde sofort erkannt.

Der Anruf steht. **Jetzt schweigen** – es wird ohnehin nichts
aufgezeichnet, und bei einem echten Gespräch redet man auch nicht.
Nach ein paar Sekunden mit der **Ein/Aus-Taste** auflegen.

**Aufnahme sofort stoppen.**

## Abschnitt 5 – Wie das Gespräch endet (ca. 40 s)

**Neue Aufnahme** – das ist der Punkt, an dem bisher alles verloren ging.
Der Neustart der Aufnahme holt das Mikrofon zurück.

**Bild:** die App, nicht der Anrufbildschirm.

> „Und wie beende ich das Gespräch wieder? Per Sprache geht das nicht:
> Während eines Anrufs gehört das Mikrofon dem Telefon, nicht der App.
> Wenn Sie TalkBack benutzen, brauchen Sie hier gar nichts – der
> Auflegen-Knopf lässt sich durch Wischen finden wie jeder andere.
> Diesen Abschnitt können Sie dann überspringen.
>
> Für alle anderen – wenig Sehkraft, unsichere Hand – gibt es einen
> besseren Weg als den roten Knopf: Android kann die Ein/Aus-Taste zum
> Auflegen umwidmen. Dann drücken Sie eine Taste, die Sie ertasten
> können, statt eine Fläche auf Glas zu treffen. Das ist eine Einstellung
> von Android, nicht von dieser App. Sie gilt für alle Gespräche – was
> kaum stört, denn den Bildschirm schaltet während eines Anrufs ohnehin
> der Näherungssensor aus."

**Aufnahme stoppen.**

> **Warum das Auflegen hier nicht vorgeführt wird:** Das Klicken der
> Taste und das Ende der Verbindung fallen in die stumme Anruf-Phase und
> sind mit dieser Aufnahmeweise nicht aufnehmbar (gemessen 10.12.2026).
> Das Drehbuch versprach das einmal – es ist nicht einlösbar. Im Bild
> **gezeigt** wurde es bereits in Abschnitt 4.

## Abschnitt 6 – Das Widget (ca. 30 s)

**Aufnahme starten.** ClaudIA wechselt per Kabel auf die Widget-Seite.

> „Es geht auch ohne das Aktivierungswort. Auf dem Startbildschirm liegt
> ein breiter Balken: einmal antippen, und die App fragt sofort, wen Sie
> anrufen möchten."

ClaudIA tippt das Widget an – **Ansage abwarten und stehen lassen.**

> „Wer das Sprechen des Aktivierungsworts umgehen möchte oder nur eine
> große Fläche zum Treffen braucht, nimmt diesen Weg. Der Balken zeigt
> außerdem an, ob die Sprachsteuerung gerade läuft."

**Aufnahme stoppen.**

## Abschnitt 7 – Der Satz, der Ärger spart, und Schluss (ca. 30 s)

**Aufnahme starten.** Bild: die App.

> „Eines noch, weil es die häufigste Rückmeldung ist: Nach jedem Update
> aus dem Play Store ist die Sprachsteuerung ausgeschaltet. Das macht
> Android so, nicht die App. Es erscheint dann eine Benachrichtigung –
> die einmal antippen, und es läuft weiter.
>
> Das war die Einrichtung. Sprechen Sie dabei in normaler Lautstärke –
> lauter zu sprechen macht die Erkennung schlechter, nicht besser."

**Aufnahme stoppen, solange die App im Bild ist.**

## Die drei Verbote

1. **Nicht mit „Alle Apps schließen" beenden.** Das beendet den
   Vordergrunddienst, und seit Android 14 startet er sich nicht von
   selbst wieder. Hat am 24.11.2026 eine Stunde Fehlersuche gekostet.
2. **Nicht über den privaten Startbildschirm sprechen.** Aufnahme erst
   starten, wenn die App oder die Widget-Seite im Bild ist.
3. **Nicht nach einem Anruf weitersprechen und hoffen.** Immer eine neue
   Aufnahme beginnen.

## Danach

- Dateien aus `/sdcard/Movies/Screenrecord` holen (ClaudIA).
- Je Abschnitt prüfen: Dauer, Tonspur vorhanden, Pegel, Pausen,
  Kontaktbogen aus zwölf Einzelbildern – so lässt sich ein Abschnitt
  beurteilen, ohne ihn abzuspielen.
- Zusammenfügen, Lautheit zweistufig angleichen
  (`loudnorm` messen, dann mit den gemessenen Werten normalisieren –
  einstufig übersteuert, am 10.12.2026 bei +0,59 dB nachgewiesen).
- **Textfassung** ([video-textfassung.md](video-textfassung.md)) mit dem
  abgleichen, was tatsächlich gesprochen und geantwortet wurde.
- Rohmaterial bleibt außerhalb des Repos – es enthält Stephans Stimme.
- Veröffentlichen in der Mediathek von dialos.org, eingebunden auf den
  Seiten 720 und 721.
