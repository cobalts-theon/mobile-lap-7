package com.example.mycity.ui

import androidx.lifecycle.ViewModel
import com.example.mycity.data.Category
import com.example.mycity.model.Place
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update


class MyCityViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(MyCityUiState())
    val uiState: StateFlow<MyCityUiState> = _uiState

    fun updateCurrentCategory(category: Category) {
        _uiState.update {
            it.copy(
                currentCategory = category,
                isShowingHomePage = false,
                currentPlace = null
            )
        }
    }

    fun updateCurrentPlace(place: Place) {
        _uiState.update {
            it.copy(
                currentPlace = place,
                isShowingDetailPage = true
            )
        }
    }

    fun navigateBack() {
        _uiState.update {
            if (it.isShowingDetailPage) {
                it.copy(isShowingDetailPage = false)
            } else {
                it.copy(isShowingHomePage = true, currentCategory = null)
            }
        }
    }
}