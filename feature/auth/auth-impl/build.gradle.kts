plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.compose)

}

android {
    namespace = "com.danish.auth_impl"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        minSdk = 24

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

}

dependencies {
    //koin
    implementation(libs.koin.android)

    //Compose
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material.icons.extended)
    //Modules
    implementation(projects.core.shared)
    implementation(projects.core.designsystem)
    implementation(projects.domain.auth)
    implementation(projects.core.navigation)
    implementation(projects.feature.auth.authApi)

    //koin
    implementation(libs.koin.core)
    implementation(libs.koin.compose.viewmodel)

    //Navigation 3
    implementation(libs.androidx.navigation3.runtime)

    //Serialization
    implementation(libs.ktor.serialization.kotlinx.json)

    //Ktor
    implementation(libs.ktor.client.core)
}