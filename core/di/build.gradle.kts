plugins {
    alias(libs.plugins.android.library)
}

android {
    namespace = "com.danish.di"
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
    //Koin
    implementation(libs.koin.core)
    //Modules
    implementation(projects.core.network)
    implementation(projects.data.auth)
    implementation(projects.data.feed)
    implementation(projects.core.cache.datastore)
    implementation(projects.feature.auth.authImpl)
    implementation(projects.feature.feed.feedImpl)

    //testing
    testImplementation(libs.junit)
}