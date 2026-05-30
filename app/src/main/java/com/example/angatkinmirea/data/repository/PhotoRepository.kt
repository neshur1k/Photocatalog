package com.example.angatkinmirea.data.repository

import com.example.angatkinmirea.domain.model.Photo

interface PhotoRepository {
    suspend fun getPhotos(): List<Photo>
    suspend fun getPhotoById(id: String): Photo?
}