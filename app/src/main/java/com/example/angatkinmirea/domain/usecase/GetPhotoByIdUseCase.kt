package com.example.angatkinmirea.domain.usecase

import com.example.angatkinmirea.data.repository.PhotoRepository
import com.example.angatkinmirea.domain.model.Photo

class GetPhotoByIdUseCase(
    private val repository: PhotoRepository
) {

    suspend operator fun invoke(
        id: String
    ): Photo? {

        return repository.getPhotoById(id)
    }
}