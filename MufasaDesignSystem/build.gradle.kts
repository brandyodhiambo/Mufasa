plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.spotless)
    alias(libs.plugins.ktlint)
    alias(libs.plugins.maven.publish)
}

val isJitPackBuild: Boolean = System.getenv("JITPACK") == "true"

val libraryVersion: String = System.getenv("VERSION_NAME") ?: System.getenv("VERSION") ?: "2.0.0"

android {
    namespace = "com.brandyodhiambo.mufasa.designsystem"
    compileSdk = 36

    defaultConfig {
        minSdk = 24
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        consumerProguardFiles("consumer-rules.pro")
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    buildFeatures {
        compose = true
    }

    testOptions {
        unitTests.isReturnDefaultValues = true
    }
}

kotlin {
    compilerOptions {
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
    }
}

dependencies {
    api(platform(libs.androidx.compose.bom))
    api(libs.androidx.compose.ui)
    api(libs.androidx.compose.ui.graphics)
    api(libs.androidx.compose.foundation)
    api(libs.androidx.compose.material3)

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.compose.material.icons.extended)
    implementation(libs.coil.compose)
    implementation(libs.coil.network.okhttp)

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
}

mavenPublishing {
    publishToMavenCentral()

    if (project.hasProperty("signingInMemoryKey")) {
        signAllPublications()
    }

    coordinates(
        groupId = if (isJitPackBuild) "com.github.brandyodhiambo" else "io.github.brandyodhiambo",
        artifactId = "mufasa-design-system",
        version = libraryVersion,
    )

    pom {
        name.set("Mufasa Design System")
        description.set("A themeable Jetpack Compose design system with ready-made UI components.")
        inceptionYear.set("2025")
        url.set("https://github.com/brandyodhiambo/Mufasa")
        licenses {
            license {
                name.set("The Apache License, Version 2.0")
                url.set("https://www.apache.org/licenses/LICENSE-2.0.txt")
                distribution.set("repo")
            }
        }
        developers {
            developer {
                id.set("brandyodhiambo")
                name.set("Brandy Odhiambo")
                url.set("https://github.com/brandyodhiambo")
            }
        }
        scm {
            url.set("https://github.com/brandyodhiambo/Mufasa")
            connection.set("scm:git:git://github.com/brandyodhiambo/Mufasa.git")
            developerConnection.set("scm:git:ssh://git@github.com/brandyodhiambo/Mufasa.git")
        }
    }
}
