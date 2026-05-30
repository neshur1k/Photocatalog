package com.example.angatkinmirea.data.remote

import com.example.angatkinmirea.domain.model.Photo

fun PhotoDto.toDomain(): Photo {
    return Photo(
        id = id,
        author = author,
        width = width,
        height = height,
        url = url,
        downloadUrl = download_url
    )
}