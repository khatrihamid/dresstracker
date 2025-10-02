plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    id("com.google.dagger.hilt.android") // Hilt plugin moved up
    alias(libs.plugins.ksp)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.hamid.satindress"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.hamid.satindress"
        minSdk = 31  // Android 12 (API 31)
        targetSdk = 35  // Android 15 (API 35)
        versionCode = 1
        versionName = "1.0"
    }
    kotlinOptions {
        freeCompilerArgs += listOf("-opt-in=androidx.compose.material3.ExperimentalMaterial3Api")
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }

    buildFeatures {
        compose = true
    }

    // composeOptions block is removed as kotlin-compose plugin handles this.

    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {
    // Compose BOM for consistent versions - using alias from libs.versions.toml
    implementation(platform(libs.androidx.compose.bom))
    implementation("androidx.appcompat:appcompat:1.7.1")
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui.tooling.preview)
    debugImplementation(libs.androidx.compose.ui.tooling)
    implementation("com.google.dagger:hilt-android:2.57.2") // Use the same version as in settings.gradle.kts
    ksp("com.google.dagger:hilt-compiler:2.57.2") //
    // Using aliases from libs.versions.toml
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.lifecycle.runtime.ktx)

    // Lifecycle ViewModel Compose
    implementation(libs.androidx.lifecycle.viewmodel.compose)

    // Room
    implementation("androidx.room:room-runtime:2.8.1")
    ksp("androidx.room:room-compiler:2.8.1")
    implementation("androidx.room:room-ktx:2.8.1")

    // Coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.10.2")

    // Optional: Material icons
    implementation("androidx.compose.material:material-icons-extended:1.7.8")
}