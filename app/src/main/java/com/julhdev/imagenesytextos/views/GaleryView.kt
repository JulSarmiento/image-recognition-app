package com.julhdev.imagenesytextos.views

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddPhotoAlternate
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.julhdev.imagenesytextos.viewModel.ScannerViewModel


/**
 * Vista de galería que permite al usuario seleccionar una imagen y extraer texto de ella.
 *
 * Esta función composable proporciona una interfaz para:
 * - Seleccionar imágenes desde la galería del dispositivo
 * - Visualizar la imagen seleccionada
 * - Extraer y mostrar el texto reconocido mediante OCR
 * - Copiar el texto reconocido al portapapeles
 *
 * @param navController Controlador de navegación para gestionar la navegación entre pantallas
 * @param scannerViewModel ViewModel que maneja la lógica de reconocimiento de texto y estado
 */
@Composable
fun GalleryView(
  navController: NavController,
  scannerViewModel: ScannerViewModel
) {

  var imageUri: Uri? by remember { mutableStateOf(null) }
  val context = LocalContext.current
  val scrollState = rememberScrollState()
  val clipboard = LocalClipboardManager.current


  val photoPicker = rememberLauncherForActivityResult(
    contract = ActivityResultContracts.PickVisualMedia()
  ) {
    if (it != null) {
      imageUri = it
      scannerViewModel.onRecognizedText(it, context)
    } else {
      scannerViewModel.showToast(context, "No se seleccionó ninguna imagen")
    }
  }

  Column(
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.Center,
    modifier = Modifier
      .fillMaxSize()
  ) {
    val modifier = Modifier
      .clickable {
        photoPicker.launch(
          PickVisualMediaRequest(
            ActivityResultContracts.PickVisualMedia.ImageOnly
          )
        )
      }
      .padding(16.dp, 8.dp)

    if (imageUri != null) {
      Image(
        modifier = modifier,
        painter = rememberAsyncImagePainter(imageUri),
        contentDescription = null
      )
    } else {
      Image(
        modifier = modifier,
        imageVector = Icons.Default.AddPhotoAlternate,
        contentDescription = null
      )
    }
    Spacer(
      modifier = Modifier
        .height(25.dp)
    )
    Text(
      text = scannerViewModel.recognizedText,
      textAlign = TextAlign.Center,
      modifier = Modifier
        .fillMaxWidth()
        .padding(16.dp)
        .verticalScroll(scrollState)
        .clickable {
          clipboard.setText(AnnotatedString(scannerViewModel.recognizedText))
          scannerViewModel.showToast(context, "Texto copiado al portapapeles")
        }

    )
  }
}