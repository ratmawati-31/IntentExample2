plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "id.ac.polbeng.ratmawati.intentexample2"
    compileSdk = 37

    defaultConfig {
        applicationId = "id.ac.polbeng.ratmawati.intentexample2"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"
    }

    buildFeatures {
        viewBinding = true
    }
}



dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}