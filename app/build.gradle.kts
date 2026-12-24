plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "eu.jakobit.shortmylinks"
    compileSdk = 36

    defaultConfig {
        applicationId = "eu.jakobit.shortmylinks"
        minSdk = 26
        targetSdk = 36
        versionCode = 3
        versionName = "0.2.1"
    }
    // Kein verschlüsselter Google-Abhängigkeitsblock in der APK-Signatur (IzzyOnDroid/F-Droid).
    dependenciesInfo {
        includeInApk = false
        includeInBundle = false
    }
    buildTypes {
        release { isMinifyEnabled = false }
    }
    // foss = GitHub/IzzyOnDroid/Obtainium (mit Kaffee-Knopf), play = Google Play (ohne Spendenlink).
    // Einziger Unterschied: res/values/vertrieb.xml im jeweiligen Flavor-Ordner.
    flavorDimensions += "vertrieb"
    productFlavors {
        create("foss") { dimension = "vertrieb" }
        create("play") { dimension = "vertrieb" }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
}
// Keine Fremdbibliotheken – nur Android-Framework.
