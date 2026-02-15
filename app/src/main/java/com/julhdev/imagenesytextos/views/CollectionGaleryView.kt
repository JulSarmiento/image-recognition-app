package com.julhdev.imagenesytextos.views

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddAPhoto
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest

/**
 * Vista de colección de imágenes que permite al usuario seleccionar imágenes de la galería.
 */
@Composable
fun CollectionGalleryView() {
  val context = LocalContext.current

  var imagesUris by remember { mutableStateOf<List<Uri>>(emptyList()) }
  val multiplePhoto = rememberLauncherForActivityResult(
    contract = ActivityResultContracts.PickMultipleVisualMedia(maxItems = 3),
    onResult = {
      imagesUris = it
    }
  )

  Scaffold(
    floatingActionButton = {
      FloatingActionButton(
        onClick = {
          multiplePhoto.launch(
            PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
          )
        }
      ) {
        Icon(
          imageVector = Icons.Default.AddAPhoto,
          contentDescription = "Agregar imagen"
        )
      }
    }
  ) { innerPadding ->
    Column(
      modifier = Modifier
        .padding(innerPadding)
        .fillMaxSize()
    ) {
      FlowRow {
        imagesUris.forEach { uri ->
          AsyncImage(
            model = ImageRequest.Builder(context).data(uri)
              .crossfade(true)
              .build(),
            contentDescription = "Imagen de la galeria",
            contentScale = ContentScale.Crop,
            modifier = Modifier
              .size(120.dp)
              .padding(start = 5.dp, end = 5.dp, top = 10.dp),
          )
        }
      }
    }
  }
}