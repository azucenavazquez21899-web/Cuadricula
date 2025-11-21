package com.example.cuadricula.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Course(
    @StringRes val nameResId: Int,
    @DrawableRes val imageResId: Int
)
