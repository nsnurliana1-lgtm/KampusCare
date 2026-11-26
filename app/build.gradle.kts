plugins {
    alias(libs.plugins.android.application)
    id("org.jetbrains.kotlin.kapt")
    alias(libs.plugins.kotlin.android)
}


android {
    namespace = "id.antasari.p05.kampuscare"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "id.antasari.p05.kampuscare"
        minSdk = 26
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        buildFeatures {
            viewBinding = true
        }
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = true
                packageScope = setOf("androidx.**", "kotlin.**", "kotlinx.**")
            }
        }
        kotlin {
            compilerOptions {
                jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_11)
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(libs.androidx.activity.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.core.ktx)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)

    // Room Database
    implementation("androidx.room:room-runtime:2.8.5")
    implementation("androidx.room:room-ktx:2.8.5")
    kapt("androidx.room:room-compiler:2.8.5")
// Lifecycle ViewModel dan LiveData
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.9.2")
    implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.9.2")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.9.2")

// RecyclerView
    implementation("androidx.recyclerview:recyclerview:1.4.0")

// Fragment
    implementation("androidx.fragment:fragment-ktx:1.8.8")

// ConstraintLayout
    implementation("androidx.constraintlayout:constraintlayout:2.2.1")

// Material Components
    implementation("com.google.android.material:material:1.12.0")
    testImplementation(kotlin("test"))
}
