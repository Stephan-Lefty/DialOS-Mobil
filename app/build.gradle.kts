import java.io.File
import java.net.URI
import java.util.Properties
import java.util.UUID
import java.util.zip.ZipFile

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

// ---------------------------------------------------------------------------
// Vosk-Sprachmodell
//
// Das deutsche Modell (~46 MB) liegt bewusst NICHT im Git-Repo. Es wird beim
// ersten Build heruntergeladen und in die generierten Assets entpackt, damit
// die App vollstaendig offline arbeitet.
//
// Eigenes/lokales Modell verwenden:  ./gradlew assembleDebug -PvoskModelZip=/pfad/zum/modell.zip
// ---------------------------------------------------------------------------
val voskModelName = "vosk-model-small-de-0.15"
val voskModelUrl = "https://alphacephei.com/vosk/models/$voskModelName.zip"

/** Ordner, den AGP zusaetzlich als Asset-Quelle einliest. */
val generatedAssetsDir = layout.buildDirectory.dir("generated/assets")

val localModelZip = providers.gradleProperty("voskModelZip").orNull

val prepareVoskModel by tasks.registering {
    description = "Laedt das deutsche Vosk-Modell und entpackt es nach assets/model-de."
    group = "build setup"

    val modelDir = generatedAssetsDir.map { it.dir("model-de") }
    val cachedZip = layout.buildDirectory.file("vosk/$voskModelName.zip")
    val overrideZip = localModelZip

    outputs.dir(modelDir)

    doLast {
        val target = modelDir.get().asFile
        val marker = File(target, "uuid")
        if (marker.isFile && File(target, "am").isDirectory) {
            logger.lifecycle("Vosk-Modell bereits vorhanden: $target")
            return@doLast
        }

        val zip = if (overrideZip != null) {
            File(overrideZip).also {
                require(it.isFile) { "voskModelZip zeigt auf keine Datei: $overrideZip" }
            }
        } else {
            cachedZip.get().asFile.also { file ->
                if (!file.isFile || file.length() < 1_000_000L) {
                    file.parentFile.mkdirs()
                    logger.lifecycle("Lade Vosk-Modell herunter (~46 MB): $voskModelUrl")
                    URI(voskModelUrl).toURL().openStream().use { input ->
                        file.outputStream().use { output -> input.copyTo(output) }
                    }
                }
            }
        }

        target.deleteRecursively()
        target.mkdirs()

        ZipFile(zip).use { archive ->
            for (entry in archive.entries()) {
                // Oberste Ebene ("vosk-model-small-de-0.15/") abschneiden
                val relative = entry.name.substringAfter('/', "")
                if (relative.isEmpty()) continue
                val out = File(target, relative)
                require(out.canonicalPath.startsWith(target.canonicalPath)) {
                    "Verdaechtiger Pfad im Archiv: ${entry.name}"
                }
                if (entry.isDirectory) {
                    out.mkdirs()
                } else {
                    out.parentFile.mkdirs()
                    archive.getInputStream(entry).use { input ->
                        out.outputStream().use { output -> input.copyTo(output) }
                    }
                }
            }
        }

        // Vosks StorageService entpackt die Assets beim ersten Start ins interne
        // Dateisystem und vergleicht dafuer diese uuid-Datei. Deterministisch aus
        // dem Modellnamen abgeleitet: sie aendert sich nur bei einem Modellwechsel,
        // nicht bei jedem Build.
        marker.writeText(UUID.nameUUIDFromBytes(voskModelName.toByteArray()).toString())
        logger.lifecycle("Vosk-Modell entpackt nach $target")
    }
}

// ---------------------------------------------------------------------------
// Signierung fuer die Veroeffentlichung
//
// Der Schluessel liegt bewusst NICHT im Repo. Anlegen mit:
//
//   keytool -genkeypair -v -keystore dialos-mobil-release.jks \
//           -alias dialos -keyalg RSA -keysize 4096 -validity 10000
//
// Danach keystore.properties im Projektwurzelverzeichnis anlegen
// (steht in .gitignore):
//
//   storeFile=/absoluter/pfad/dialos-mobil-release.jks
//   storePassword=...
//   keyAlias=dialos
//   keyPassword=...
//
// Ohne diese Datei baut der Release-Zweig unsigniert weiter - praktisch
// zum Pruefen, aber nicht hochladbar.
// ---------------------------------------------------------------------------
val keystorePropertiesFile = rootProject.file("keystore.properties")
val keystoreProperties = Properties().apply {
    if (keystorePropertiesFile.exists()) {
        keystorePropertiesFile.inputStream().use { load(it) }
    }
}
val hasReleaseKeystore = keystoreProperties.getProperty("storeFile") != null

android {
    namespace = "org.dialos.mobil"
    compileSdk = 36

    defaultConfig {
        applicationId = "org.dialos.mobil"
        minSdk = 26
        targetSdk = 36
        versionCode = 26
        versionName = "0.6.20"
        resourceConfigurations += setOf("de", "en")

        // Nur die Architekturen echter Telefone. Spart rund 20 MB gegenüber
        // allen Varianten, die die Vosk- und JNA-Bibliotheken mitbringen.
        //
        // x86_64 steht seit 0.6.17 nur noch im Debug-Build (siehe unten).
        // Grund: Die APK soll auch direkt von dialos.org herunterladbar sein,
        // und dort zieht jeder die ganze Datei – anders als über den Play
        // Store, der aus dem AAB passgenaue Pakete schneidet. Gemessen an
        // 0.6.16 kostete x86_64 9,8 MB von 55 MB, ohne dass ein einziges
        // Telefon davon etwas hat.
        ndk {
            abiFilters += setOf("arm64-v8a", "armeabi-v7a")
        }
    }

    signingConfigs {
        if (hasReleaseKeystore) {
            create("release") {
                storeFile = file(keystoreProperties.getProperty("storeFile"))
                storePassword = keystoreProperties.getProperty("storePassword")
                keyAlias = keystoreProperties.getProperty("keyAlias")
                keyPassword = keystoreProperties.getProperty("keyPassword")
            }
        }
    }

    buildTypes {
        release {
            if (hasReleaseKeystore) signingConfig = signingConfigs.getByName("release")
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
        debug {
            applicationIdSuffix = ".debug"
            versionNameSuffix = "-debug"

            // x86_64 nur hier, damit der Android-Emulator weiter läuft.
            // abiFilters eines Build-Typs wird mit defaultConfig vereinigt,
            // nicht ersetzt – deshalb steht die Einschränkung oben und die
            // Ergänzung hier, und nicht umgekehrt.
            ndk {
                abiFilters += setOf("x86_64")
            }

            // Eigener Name auf dem Startbildschirm.
            //
            // Ohne ihn heißen Test- und Play-Fassung beide "DialOS Mobil" und
            // liegen ununterscheidbar nebeneinander. Am 28.09.2026 hat das
            // einen halben Gerätetest gekostet: Getestet wurde die Fassung aus
            // dem Play Store, während die frisch gebaute daneben lag - der
            // Fehler schien reproduzierbar, obwohl der Code ihn gar nicht
            // enthielt. Erst die Prozessliste hat es verraten.
            //
            // Für die eigentliche Zielgruppe wäre es schlimmer als lästig: Wer
            // den Bildschirm nicht sieht, hat zwei gleich benannte Symbole und
            // keine Möglichkeit, sie auseinanderzuhalten.
            resValue("string", "app_name", "DialOS Mobil (Test)")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlin {
        compilerOptions {
            jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
        }
    }

    buildFeatures {
        viewBinding = true
        buildConfig = true
    }

    // Das Modell bleibt komprimiert im APK (spart ~45 MB). Vosks
    // StorageService kopiert die Dateien beim ersten Start ohnehin über einen
    // Stream in den internen Speicher - dabei entpackt Android transparent.

    sourceSets["main"].assets.srcDir(generatedAssetsDir)

    packaging {
        // false ist fuer die 16-KB-Speicherseiten noetig: Die nativen
        // Bibliotheken werden dann unkomprimiert und auf 16 KB zipalign-t im
        // APK abgelegt und zur Laufzeit direkt per mmap geladen, statt beim
        // Installieren ausgepackt zu werden. Kostet etwas APK-Groesse (die
        // .so bleiben unkomprimiert), ist aber Teil der Pflicht ab 1.2.2027.
        jniLibs.useLegacyPackaging = false
    }

    bundle {
        // Das Sprachmodell muss in jedem Fall mitkommen - es ist der Kern
        // der Offline-Erkennung und darf nicht sprachabhaengig
        // wegoptimiert werden.
        language { enableSplit = false }
    }
}

tasks.named("preBuild") { dependsOn(prepareVoskModel) }
tasks.withType<com.android.build.gradle.tasks.MergeSourceSetFolders>().configureEach {
    dependsOn(prepareVoskModel)
}

dependencies {
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("androidx.activity:activity-ktx:1.9.3")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
    implementation("com.google.android.material:material:1.12.0")
    implementation("androidx.lifecycle:lifecycle-service:2.8.7")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.7")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.1")

    // Offline-Spracherkennung (dieselbe Engine wie im DialOS-Desktop)
    //
    // 0.3.75 statt 0.3.47 wegen der 16-KB-Speicherseiten (Pflicht ab
    // 1.2.2027): Erst ab 0.3.70 liefert Vosk eine libvosk.so, deren
    // LOAD-Segmente auf 16 KB (0x4000) ausgerichtet sind - 0.3.47 war auf
    // 4 KB (0x1000) ausgerichtet und war der einzige Blocker. Die Java-API
    // ist eine echte Obermenge der 0.3.47 (nur zwei neue Recognizer-Methoden
    // dazu, nichts entfernt, was VoiceEngine braucht). ACHTUNG: Das ist ein
    // Sprung der Erkennungs-Engine - die am Gerät gemessene Aktivierungswort-
    // Schwelle und die Vosk-Regressionsfaelle sind damit neu zu pruefen,
    // siehe TODO.md.
    implementation("com.alphacephei:vosk-android:0.3.75@aar")
    implementation("net.java.dev.jna:jna:5.13.0@aar")

    testImplementation("junit:junit:4.13.2")
}
