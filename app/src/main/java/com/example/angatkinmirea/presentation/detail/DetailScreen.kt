package com.example.angatkinmirea.presentation.detail

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage

@Composable
fun DetailScreen(
    photoId: String,
    viewModel: DetailViewModel = viewModel()
) {

    val photo by viewModel.state.collectAsState()

    LaunchedEffect(photoId) {
        viewModel.loadPhoto(photoId)
    }

    if (photo == null) {

        Box(
            modifier = Modifier.fillMaxSize()
        ) {
            CircularProgressIndicator()
        }

        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(
                rememberScrollState()
            )
            .padding(16.dp)
    ) {

        AsyncImage(
            model = photo!!.downloadUrl,
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(400.dp),
            contentScale = ContentScale.Crop
        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        Text(
            text = "Автор: ${photo!!.author}"
        )

        Text(
            text =
            "Размер: ${photo!!.width} × ${photo!!.height}"
        )

        Text(
            text = "Ссылка:"
        )

        Text(
            text = photo!!.url
        )

        Spacer(
            modifier = Modifier.height(24.dp)
        )

        Button(
            onClick = {

            }
        ) {

            Text("Скачать фото")
        }
    }
}