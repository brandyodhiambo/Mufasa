// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.android.library) apply false
    alias(libs.plugins.maven.publish) apply false
}
subprojects {
    afterEvaluate {
        project.apply("$rootDir/spotless.gradle.kt")
        project.apply("$rootDir/ktlint.gradle.kt")
    }
}