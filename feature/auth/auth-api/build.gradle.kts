plugins {
    alias(libs.plugins.android.library)
}

android {
    namespace = "com.danish.auth_api"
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
    //Navigation
    implementation(libs.androidx.navigation3.runtime)

    //Modules
    implementation(projects.core.navigation)
}