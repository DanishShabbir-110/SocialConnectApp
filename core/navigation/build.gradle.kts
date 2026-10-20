plugins {
    alias(libs.plugins.android.library)
}

android {
    namespace = "com.danish.navigation"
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
   //Navigation 3
    implementation(libs.androidx.navigation3.runtime)
}