plugins {
    alias(libs.plugins.android.application) apply false
    id("org.jetbrains.kotlin.kapt") version "2.0.21" apply false
    alias(libs.plugins.kotlin.android) apply false
}