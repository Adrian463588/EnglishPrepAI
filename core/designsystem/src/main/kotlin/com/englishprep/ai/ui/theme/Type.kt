package com.englishprep.ai.ui.theme

import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.sp

val PassageTextStyle = TextStyle(
    fontFamily = FontFamily.Serif,
    fontSize = 18.sp,
    lineHeight = 29.sp,
)

fun readerBodyStyle(fontSizeSp: Float = 18f, useSerif: Boolean = false): TextStyle {
    val size = fontSizeSp.coerceIn(15f, 22f)
    return TextStyle(
        fontFamily = if (useSerif) FontFamily.Serif else FontFamily.SansSerif,
        fontSize = size.sp,
        lineHeight = (size * 1.6f).sp,
    )
}
