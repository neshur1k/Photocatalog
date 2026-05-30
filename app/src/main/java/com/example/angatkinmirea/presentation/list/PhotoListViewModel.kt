package com.example.angatkinmirea.presentation.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.angatkinmirea.data.remote.RetrofitInstance
import com.example.angatkinmirea.data.repository.PhotoRepositoryImpl
import com.example.angatkinmirea.domain.usecase.GetPhotosUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PhotoListViewModel : ViewModel() {

    private val repository =
        PhotoRepositoryImpl(RetrofitInstance.api)

    private val getPhotosUseCase =
        GetPhotosUseCase(repository)

    private val _state =
        MutableStateFlow<PhotoListState>(
            PhotoListState.Loading
        )

    val state: StateFlow<PhotoListState> = _state

    init {
        loadPhotos()
    }

    fun loadPhotos() {

        viewModelScope.launch {

            _state.value = PhotoListState.Loading

            try {

                val photos =
                    getPhotosUseCase()

                _state.value =
                    PhotoListState.Success(photos)

            } catch (e: Exception) {

                _state.value =
                    PhotoListState.Error(
                        e.message ?: "Unknown error"
                    )
            }
        }
    }
}