plugins {
    alias(libs.plugins.android.library)
}

android {
    namespace = "com.danish.feed_api"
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
    //Modules
    api(projects.core.navigation)
    //Navigation
    implementation(libs.androidx.navigation3.runtime)
}