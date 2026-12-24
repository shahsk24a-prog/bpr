package com.example.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.AppLanguage

val OswaldFontFamily = FontFamily(
    Font(R.font.oswald, FontWeight.Normal),
    Font(R.font.oswald, FontWeight.Medium),
    Font(R.font.oswald, FontWeight.SemiBold),
    Font(R.font.oswald, FontWeight.Bold)
)

val JakartaFontFamily = FontFamily(
    Font(R.font.plus_jakarta_sans, FontWeight.Normal),
    Font(R.font.plus_jakarta_sans, FontWeight.Medium),
    Font(R.font.plus_jakarta_sans, FontWeight.SemiBold),
    Font(R.font.plus_jakarta_sans, FontWeight.Bold)
)

val UrduFontFamily = FontFamily(
    Font(R.font.noto_sans_arabic, FontWeight.Normal),
    Font(R.font.noto_sans_arabic, FontWeight.Medium),
    Font(R.font.noto_sans_arabic, FontWeight.SemiBold),
    Font(R.font.noto_sans_arabic, FontWeight.Bold)
)

fun bprTypography(language: AppLanguage): Typography {
    val isUr = language.isUrdu
    val display = if (isUr) UrduFontFamily else OswaldFontFamily
    val body = if (isUr) UrduFontFamily else JakartaFontFamily
    return Typography(
        displayLarge = TextStyle(
            fontFamily = display,
            fontWeight = FontWeight.Bold,
            fontSize = if (isUr) 34.sp else 40.sp,
            lineHeight = if (isUr) 46.sp else 44.sp,
            letterSpacing = if (isUr) 0.sp else 0.5.sp
        ),
        headlineMedium = TextStyle(
            fontFamily = display,
            fontWeight = FontWeight.Bold,
            fontSize = if (isUr) 24.sp else 26.sp,
            lineHeight = if (isUr) 36.sp else 30.sp,
            letterSpacing = if (isUr) 0.sp else 0.4.sp
        ),
        headlineSmall = TextStyle(
            fontFamily = display,
            fontWeight = FontWeight.SemiBold,
            fontSize = if (isUr) 20.sp else 22.sp,
            lineHeight = if (isUr) 30.sp else 26.sp
        ),
        titleLarge = TextStyle(
            fontFamily = body,
            fontWeight = FontWeight.Bold,
            fontSize = if (isUr) 18.sp else 19.sp,
            lineHeight = if (isUr) 28.sp else 24.sp
        ),
        titleMedium = TextStyle(
            fontFamily = body,
            fontWeight = FontWeight.SemiBold,
            fontSize = if (isUr) 15.sp else 16.sp,
            lineHeight = if (isUr) 24.sp else 22.sp
        ),
        titleSmall = TextStyle(
            fontFamily = body,
            fontWeight = FontWeight.SemiBold,
            fontSize = if (isUr) 13.sp else 14.sp,
            lineHeight = if (isUr) 22.sp else 19.sp
        ),
        bodyLarge = TextStyle(
            fontFamily = body,
            fontWeight = FontWeight.Normal,
            fontSize = if (isUr) 15.sp else 15.sp,
            lineHeight = if (isUr) 26.sp else 22.sp
        ),
        bodyMedium = TextStyle(
            fontFamily = body,
            fontWeight = FontWeight.Normal,
            fontSize = if (isUr) 13.5.sp else 13.5.sp,
            lineHeight = if (isUr) 23.sp else 19.sp
        ),
        bodySmall = TextStyle(
            fontFamily = body,
            fontWeight = FontWeight.Normal,
            fontSize = if (isUr) 12.sp else 12.sp,
            lineHeight = if (isUr) 20.sp else 16.sp
        ),
        labelLarge = TextStyle(
            fontFamily = body,
            fontWeight = FontWeight.Bold,
            fontSize = if (isUr) 13.sp else 13.5.sp,
            lineHeight = if (isUr) 20.sp else 18.sp
        ),
        labelMedium = TextStyle(
            fontFamily = body,
            fontWeight = FontWeight.SemiBold,
            fontSize = if (isUr) 11.5.sp else 11.5.sp,
            lineHeight = if (isUr) 18.sp else 15.sp
        ),
        labelSmall = TextStyle(
            fontFamily = body,
            fontWeight = FontWeight.Bold,
            fontSize = if (isUr) 10.5.sp else 10.5.sp,
            lineHeight = if (isUr) 16.sp else 13.sp
        )
    )
}
