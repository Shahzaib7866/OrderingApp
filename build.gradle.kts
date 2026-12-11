// Top-level build file where you can add configuration options common to all sub-projects/modules.
//plugins {
//    alias(libs.plugins.android.application) apply false
//    alias(libs.plugins.kotlin.compose) apply false
//}

// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.compose) apply false

    // Firebase Google Services plugin
    id("com.google.gms.google-services") version "4.6.0" apply false

    // Hilt & KSP plugins for Dependency Injection
    id("com.google.dagger.hilt.android") version "2.59.2" apply false
    id("com.google.devtools.ksp") version "2.3.12" apply false
    kotlin("jvm") version "2.2.0"
    kotlin("plugin.serialization") version "2.2.0"
}