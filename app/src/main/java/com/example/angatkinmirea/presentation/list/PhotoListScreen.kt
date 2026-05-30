package com.example.angatkinmirea.presentation.list

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items

@Composable
fun PhotoListScreen(
    onPhotoClick: (String) -> Unit,
    viewModel: PhotoListViewModel = viewModel()
) {

    val state by viewModel.state.collectAsState()

    when (state) {

        PhotoListState.Loading -> {

            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        is PhotoListState.Error -> {

            val error =
                state as PhotoListState.Error

            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment =
                Alignment.CenterHorizontally,
                verticalArrangement =
                Arrangement.Center
            ) {

                Text(error.message)

                Spacer(
                    modifier = Modifier.height(16.dp)
                )

                Button(
                    onClick = {
                        viewModel.loadPhotos()
                    }
                ) {
                    Text("Повторить")
                }
            }
        }

        is PhotoListState.Success -> {

            val success =
                state as PhotoListState.Success

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier.fillMaxSize()
            ) {

                items(success.photos) { photo ->

                    PhotoCard(
                        photo = photo,
                        onClick = {
                            onPhotoClick(photo.id)
                        }
                    )
                }
            }
        }
    }
}