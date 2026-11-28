plugins {
    alias(libs.plugins.android.application)
    id("org.jetbrains.kotlin.plugin.compose")
    id("org.jetbrains.kotlin.plugin.serialization")
    alias(libs.plugins.ksp)
}

    android {
    namespace = "com.example.littlelemon2"
        compileSdk {
            version = release(37)
        }

        defaultConfig {
      applicationId = "com.example.littlelemon2"
    minSdk = 24
    targetSdk = 37
    versionCode = 1
    versionName = "1.0"

      testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
          release {
              optimization {
                  enable = true
                  packageScope = setOf("androidx.**", "kotlin.**", "kotlinx.**")
              }
          }
      }
        compileOptions {
            sourceCompatibility = JavaVersion.VERSION_11
            targetCompatibility = JavaVersion.VERSION_11
        }
    }

  dependencies {
      implementation(libs.androidx.core.ktx)
      implementation(libs.androidx.activity.compose)
      implementation(libs.androidx.material3)
      implementation(libs.androidx.ui)
      implementation(libs.androidx.compose.ui.tooling.preview)
      implementation(libs.androidx.navigation.compose)
      implementation("io.ktor:ktor-client-android:2.1.3")
      implementation("io.ktor:ktor-client-content-negotiation:2.1.3")
      implementation("io.ktor:ktor-serialization-kotlinx-json:2.1.3")
      implementation("androidx.compose.runtime:runtime-livedata:1.7.8")
      implementation("androidx.compose.material:material-icons-core:1.7.8")
      implementation(libs.androidx.room.runtime)
      ksp(libs.androidx.room.compiler)
      implementation("com.github.bumptech.glide:compose:1.0.0-alpha.1")




      testImplementation(libs.junit)
      androidTestImplementation(libs.androidx.espresso.core)
      androidTestImplementation(libs.androidx.junit)
  }

