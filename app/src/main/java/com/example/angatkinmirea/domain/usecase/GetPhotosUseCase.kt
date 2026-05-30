package com.example.angatkinmirea.domain.usecase

import com.example.angatkinmirea.data.repository.PhotoRepository
import com.example.angatkinmirea.domain.model.Photo

class GetPhotosUseCase(
    private val repository: PhotoRepository
) {
    suspend operator fun invoke(): List<Photo> {
        return repository.getPhotos()
    }
}