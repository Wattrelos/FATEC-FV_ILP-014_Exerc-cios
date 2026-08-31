plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.aula001"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.example.aula001"
        // Dica: Não use um número de minSdk muito alto a menos que necessite de um recurso muito específico,
        // para garantir compatibilidade com a maioria dos aparelhos.
        // O Material Components (1.14.0+) exige no mínimo a API 23 (Android 6.0 Marshmallow),
        // que ainda abrange mais de 98,8% dos dispositivos ativos no mundo.
        minSdk = 23
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = false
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
}