plugins {
    id("com.android.application") version "8.7.2"
    id("org.jetbrains.kotlin.android") version "2.0.21"
}

android {
namespace = "com.kilimahub.app"
    signingConfigs {
        create("release") {
            storeFile = file(System.getProperty("user.home") + "/kilimahub-android/keystore.jks")
            storePassword = providers.gradleProperty("KILIMAHUB_STORE_PASSWORD").orNull
            keyAlias = providers.gradleProperty("KILIMAHUB_KEY_ALIAS").orNull
            keyPassword = providers.gradleProperty("KILIMAHUB_KEY_PASSWORD").orNull
        }
    }

    namespace = "com.kilimahub.app"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.kilimahub.app"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "0.1.0"
    }

    // ✅ Keep Java & Kotlin in sync
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }

    buildTypes {
        release {
        signingConfig = signingConfigs.getByName("release")
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
        debug { isMinifyEnabled = false }
    }

    buildFeatures { viewBinding = true }

    packaging { resources.excludes.add("META-INF/*") }
}

// Kotlin toolchain = 17 (Gradle itself can still run on JDK 21)
kotlin {
    jvmToolchain(17)
}

dependencies {
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("com.google.android.material:material:1.12.0")
}
