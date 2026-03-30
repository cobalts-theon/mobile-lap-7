package com.example.mycity.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.example.mycity.data.Category

data class Place(
    val id: Int,
    @StringRes val nameRes: Int,
    @StringRes val descriptionRes: Int,
    @DrawableRes val imageRes: Int,
    val category: Category
)