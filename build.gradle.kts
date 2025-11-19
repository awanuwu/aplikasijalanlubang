// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    // Plugin Android Application: Diperlukan untuk modul aplikasi
    alias(libs.plugins.android.application) apply false

    // Plugin Kotlin Android: Diperlukan untuk Kotlin. Plugin ini sudah mencakup Compose.
    alias(libs.plugins.kotlin.android) apply false

    // HAPUS BARIS INI: Plugin kotlin.compose tidak lagi diperlukan (atau menyebabkan error)
    // alias(libs.plugins.kotlin.compose) apply false
}