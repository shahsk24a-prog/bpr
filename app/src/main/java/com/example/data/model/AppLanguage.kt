package com.example.data.model

enum class AppLanguage(val code: String, val label: String) {
    ENGLISH("en", "EN"),
    URDU("ur", "اردو");

    val isUrdu: Boolean get() = this == URDU
}

data class LocalizedText(
    val en: String,
    val ur: String
) {
    fun get(lang: AppLanguage): String = if (lang.isUrdu) ur else en
}

data class LocalizedList(
    val en: List<String>,
    val ur: List<String>
) {
    fun get(lang: AppLanguage): List<String> = if (lang.isUrdu) ur else en
}
