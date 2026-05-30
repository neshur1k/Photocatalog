package com.example.angatkinmirea.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
import com.example.angatkinmirea.presentation.detail.DetailScreen
import com.example.angatkinmirea.presentation.list.PhotoListScreen

@Composable
fun AppNavGraph() {

    val navController =
        rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.LIST
    ) {

        composable(
            Routes.LIST
        ) {

            PhotoListScreen(
                onPhotoClick = { photoId ->

                    navController.navigate(
                        Routes.detail(photoId)
                    )
                }
            )
        }

        composable(
            Routes.DETAIL
        ) { backStackEntry ->

            val photoId =
                backStackEntry.arguments
                    ?.getString("photoId")
                    ?: ""

            DetailScreen(
                photoId = photoId
            )
        }
    }
}