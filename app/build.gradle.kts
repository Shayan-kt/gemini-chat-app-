plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)

    alias(libs.plugins.ksp)
    alias(libs.plugins.hilt)
    id("kotlin-parcelize")
    id("kotlinx-serialization")
}

android {
    namespace = "com.example.roomapp"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.roomapp"
        minSdk = 26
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
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        compose = true
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)


    //Room orm library for android
    implementation(libs.room.runtime)
    implementation(libs.room.ktx)
    ksp(libs.room.compiler)


    //dagger hilt library
    implementation(libs.hilt.android)
    ksp(libs.hilt.android.compiler)

    //retrofit
    implementation(libs.retrofit)
    implementation(libs.converter.gson)

    //coroutines
    implementation(libs.kotlinx.coroutines.core)
    implementation(libs.kotlinx.coroutines.android)

    //navigation
    implementation(libs.androidx.navigation.compose)
    // Kotlin Serialization (برای ارسال آرگومان‌های type-safe)
    implementation(libs.kotlinx.serialization.json) // آخرین نسخه رو چک کن

    // کتابخانه اصلی Coil برای Compose
    implementation(libs.coil.compose) // آخرین نسخه را از [صفحه رسمی Coil](https://coil-kt.github.io/coil/) بررسی کنید.

    // اگر می‌خواهید از GIF پشتیبانی کنید:
    implementation(libs.coil.gif)

    // اگر می‌خواهید از SVG پشتیبانی کنید:
    implementation(libs.coil.svg)

    //material icons
    implementation(libs.androidx.material.icons.extended)

    //این کتابخانه چون هم از دگر هیلت استفاده میکنم و هم از نویگیشن خیلی خفن تره از کتابخانه لایف سایکل
    implementation(libs.hilt.navigation.compose)

}