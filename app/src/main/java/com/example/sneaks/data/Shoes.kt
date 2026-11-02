package com.example.sneaks.data

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.example.sneaks.R


data class Shoe(
    @DrawableRes val shoesImageResourceId: Int,
    @StringRes val shoesNameResourceId: Int,
    @DrawableRes val shoesBrandResourceId: Int,
    @StringRes val description: Int
)


val shoes: MutableList<Shoe> = mutableListOf(
    Shoe(
        R.drawable.jordan_1retrohighstain,
        R.string.jordan_1_retro_high_stain,
        R.drawable.jordan_logo,
        R.string.jordan_1_retro_description
    ),
    Shoe(
        R.drawable.nike_air_monarch_iv,
        R.string.nike_air_monarch_iv,
        R.drawable.nike_logo,
        R.string.nike_air_description
    )
)