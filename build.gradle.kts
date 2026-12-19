plugins { id("com.android.application") }

android {
    namespace = "com.muslim.smart"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.muslim.smart"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
}

dependencies {
    implementation("androidx.webkit:webkit:1.12.1")
}
