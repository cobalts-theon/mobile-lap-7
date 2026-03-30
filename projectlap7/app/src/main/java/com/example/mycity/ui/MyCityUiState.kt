package com.example.mycity.ui

import com.example.mycity.data.Category
import com.example.mycity.model.Place

data class MyCityUiState(
    val currentCategory: Category? = null,
    val currentPlace: Place? = null,
    val isShowingHomePage: Boolean = true,
    val isShowingDetailPage: Boolean = false
)