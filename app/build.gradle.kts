plugins {
    id("com.android.application")
}

android {
    namespace = "com.example.playlistmaker"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.example.playlistmaker"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"
    }
}

dependencies {
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
    implementation("androidx.core:core-ktx:1.10.1")
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("com.google.android.material:material:1.10.0")
    implementation("androidx.activity:activity-ktx:1.13.0")
}
