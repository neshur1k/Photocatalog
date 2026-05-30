package com.example.angatkinmirea.presentation.list

import com.example.angatkinmirea.domain.model.Photo


sealed interface PhotoListState {

    data object Loading : PhotoListState

    data class Success(
        val photos: List<Photo>
    ) : PhotoListState

    data class Error(
        val message: String
    ) : PhotoListState
}