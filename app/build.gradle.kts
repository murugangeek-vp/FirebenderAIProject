plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.example.mvp_android_app"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        applicationId = "com.example.mvp_android_app"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "com.example.mvp_android_app.CustomTestRunner"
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
    buildFeatures {
        compose = true
    }

    testOptions {
        unitTests {
            isIncludeAndroidResources = true
            all {
                it.testLogging {
                    events("passed", "skipped", "failed", "standardOut", "standardError")
                    showExceptions = true
                    showCauses = true
                    showStackTraces = true
                }
            }
        }
        animationsDisabled = true

        managedDevices {
            localDevices {
                // Small Phone (4-inch device)
                create("smallPhone") {
                    device = "Pixel 2"
                    apiLevel = 33
                    systemImageSource = "google"
                }

                // Normal Phone (5.5-inch device)
                create("normalPhone") {
                    device = "Pixel 6"
                    apiLevel = 33
                    systemImageSource = "google"
                }

                // Large Phone (6.7-inch device)
                create("largePhone") {
                    device = "Pixel 6 Pro"
                    apiLevel = 33
                    systemImageSource = "google"
                }

                // Small Tablet (7-8 inch)
                create("smallTablet") {
                    device = "Nexus 7"
                    apiLevel = 30
                    systemImageSource = "google"
                }

                // Large Tablet (10+ inch)
                create("largeTablet") {
                    device = "Pixel C"
                    apiLevel = 30
                    systemImageSource = "google"
                }

                // Foldable Device
                create("foldable") {
                    device = "Pixel Fold"
                    apiLevel = 34
                    systemImageSource = "google"
                }
            }
        }
    }
    packaging {
        resources {
            excludes += setOf(
                "META-INF/LICENSE.md",
                "META-INF/LICENSE",
                "META-INF/NOTICE",
                "META-INF/LICENSE-notice.md"
            )
        }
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

    // Unit Testing
    testImplementation(libs.junit)
    testImplementation(libs.robolectric)
    testImplementation(libs.mockk)
    testImplementation(libs.kotlinx.coroutines.test)
    testImplementation(libs.turbine)

    // Android Instrumented Testing
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.espresso.intents)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.mockk.android)
    androidTestImplementation(libs.androidx.runner)
    androidTestImplementation(libs.androidx.rules)
    androidTestImplementation(libs.androidx.uiautomator)
    androidTestImplementation(libs.androidx.benchmark.macro.junit4)

    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
}