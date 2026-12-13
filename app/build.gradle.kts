plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.example.geminilite"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.geminilite"
        minSdk = 26
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    // 1. Сначала объявляем конфиг подписи внутри android { ... }
    signingConfigs {
        create("release") {
            storeFile = file(System.getProperty("user.home") + "/release.jks")
            storePassword = "123456"
            keyAlias = "geminilite"
            keyPassword = "123456"
        }
    }

    // 2. Затем используем его в buildTypes внутри android { ... }
    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            signingConfig = signingConfigs.getByName("release")
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"),
    "proguard-rules.pro")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    compileOnly("de.robv.android.xposed:api:82")
}
