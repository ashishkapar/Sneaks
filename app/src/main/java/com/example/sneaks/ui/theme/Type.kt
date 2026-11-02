package com.example.sneaks.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.sneaks.R

// Set of Material typography styles to start with


val Inter = FontFamily(
    Font(R.font.inter_18pt_medium),
    Font(R.font.inter_24pt_extrabold)
)
val Montserrat = FontFamily(
    Font(R.font.montserrat_medium)
)
val AbrilFatFace = FontFamily(
    Font(R.font.abrilfatface_regular)
)

val Typography = Typography(
    displayLarge  = TextStyle(
        fontFamily = Inter,
        fontWeight = FontWeight.Normal,
        fontSize = 36.sp,
        letterSpacing = 0.5.sp
    ),
    displayMedium  = TextStyle(
        fontFamily = Montserrat,
        fontWeight = FontWeight.Bold,
        fontSize = 20.sp,
        letterSpacing = 0.5.sp
    ),
        displaySmall  = TextStyle(
        fontFamily = AbrilFatFace,
        fontWeight = FontWeight.Bold,
        fontSize = 14.sp,
        letterSpacing = 0.5.sp
    )
)