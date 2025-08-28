plugins {
    id("com.android.application")
    id("kotlin-android")
    // The Flutter Gradle Plugin must be applied after Android and Kotlin plugins
    id("dev.flutter.flutter-gradle-plugin")
    id("com.google.gms.google-services")
}

android {
    namespace = "com.example.jersey_house"
    compileSdk = 34 // Replace with flutter.compileSdkVersion if defined elsewhere
    ndkVersion = "29.0.13846066"

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    kotlinOptions {
        jvmTarget = JavaVersion.VERSION_11.toString()
    }

    defaultConfig {
        applicationId = "com.example.jersey_house"
        minSdk = 21 // Replace with flutter.minSdkVersion if defined elsewhere
        targetSdk = 34 // Replace with flutter.targetSdkVersion if defined elsewhere
        versionCode = 1 // Replace with flutter.versionCode if defined elsewhere
        versionName = "1.0.0" // Replace with flutter.versionName if defined elsewhere
    }

    buildTypes {
        release {
            // TODO: Replace with your actual signing config
            signingConfig = signingConfigs.getByName("debug")
        }
    }
}

flutter {
    source = "../.." // Path to your Flutter project root
}

dependencies {
    implementation("org.jetbrains.kotlin:kotlin-stdlib-jdk8:1.8.21")

    // Firebase BOM for version alignment
    implementation(platform("com.google.firebase:firebase-bom:32.1.0"))

    // Firebase modules (add as needed)
    implementation("com.google.firebase:firebase-auth")
    implementation("com.google.firebase:firebase-firestore")
    implementation("com.google.firebase:firebase-analytics")
}