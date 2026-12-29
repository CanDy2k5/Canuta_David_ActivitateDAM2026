import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
}

val localProperties = Properties()
val localFile = rootProject.file("local.properties")
if (localFile.isFile) {
    localFile.inputStream().use { localProperties.load(it) }
}
val weatherKey = localProperties.getProperty("ACCUWEATHER_API_KEY", "").trim()

android {
    buildFeatures {
        buildConfig = true
    }
    namespace = "com.example.dam_seminar9"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        buildConfigField("String", "ACCUWEATHER_API_KEY", "\"$weatherKey\"")
        applicationId = "com.example.dam_seminar9"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}
