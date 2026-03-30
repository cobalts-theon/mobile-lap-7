package com.example.mycity.data // Nhớ thay đổi package name cho khớp với dự án của bạn

import androidx.annotation.StringRes
import com.example.mycity.R
import com.example.mycity.model.Place

enum class Category(@StringRes val titleRes: Int) {
    BRIDGES(R.string.category_bridges),
    BEACHES(R.string.category_beaches),
    CULTURE(R.string.category_culture)
}


object LocalMyCityDataProvider {
    val allPlaces = listOf(
        Place(1, R.string.place_dragon_bridge, R.string.desc_dragon_bridge, R.drawable.img_dragon_bridge, Category.BRIDGES),
        Place(2, R.string.place_han_river_bridge, R.string.desc_han_river_bridge, R.drawable.img_han_river, Category.BRIDGES),
        Place(3, R.string.place_my_khe_beach, R.string.desc_my_khe_beach, R.drawable.img_my_khe, Category.BEACHES),
        Place(4, R.string.place_non_nuoc_beach, R.string.desc_non_nuoc_beach, R.drawable.img_non_nuoc, Category.BEACHES),
        Place(5, R.string.place_marble_mountains, R.string.desc_marble_mountains, R.drawable.img_marble_mountains, Category.CULTURE),
        Place(6, R.string.place_linh_ung_pagoda, R.string.desc_linh_ung_pagoda, R.drawable.img_linh_ung, Category.CULTURE)
    )
}