package com.example.angatkinmirea.data.repository

import com.example.angatkinmirea.data.remote.PhotoApi
import com.example.angatkinmirea.domain.model.Photo
import com.example.angatkinmirea.data.remote.toDomain

class PhotoRepositoryImpl(
    private val api: PhotoApi
) : PhotoRepository {
    override suspend fun getPhotos(): List<Photo> {
        return api.getPhotos().map { it.toDomain() }
    }

    override suspend fun getPhotoById(
        id: String
    ): Photo? {

        return api.getPhotos()
            .map { it.toDomain() }
            .find { it.id == id }
    }
}