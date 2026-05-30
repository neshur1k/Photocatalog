package com.example.angatkinmirea.presentation.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.angatkinmirea.data.remote.RetrofitInstance
import com.example.angatkinmirea.data.repository.PhotoRepositoryImpl
import com.example.angatkinmirea.domain.model.Photo
import com.example.angatkinmirea.domain.usecase.GetPhotoByIdUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class DetailViewModel : ViewModel() {

    private val repository =
        PhotoRepositoryImpl(
            RetrofitInstance.api
        )

    private val getPhotoByIdUseCase =
        GetPhotoByIdUseCase(repository)

    private val _state =
        MutableStateFlow<Photo?>(null)

    val state: StateFlow<Photo?> = _state

    fun loadPhoto(id: String) {
        viewModelScope.launch {
            try {
                _state.value = getPhotoByIdUseCase(id)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}