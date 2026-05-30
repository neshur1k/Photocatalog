package com.example.angatkinmirea.presentation.navigation

object Routes {

    const val LIST = "list"

    const val DETAIL = "detail/{photoId}"

    fun detail(photoId: String): String {
        return "detail/$photoId"
    }
}