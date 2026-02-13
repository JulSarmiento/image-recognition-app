package com.julhdev.imagenesytextos.views

import android.content.Context
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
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
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.julhdev.imagenesytextos.viewModel.ScannerViewModel
import java.io.File
import java.text.DateFormat.getDateInstance
import java.util.Date
import java.util.Objects


@Composable
fun CameraView(
  navController: NavController,
  scannerViewModel: ScannerViewModel
) {
  var imageUri: Uri? by remember { mutableStateOf(null) }
  val context = LocalContext.current
  val scrollState = rememberScrollState()
  val clipboard = LocalClipboardManager.current

  val file = remember { context.createImageFile() }
  val uri = remember {
    FileProvider.getUriForFile(
      Objects.requireNonNull(context),
      context.packageName + ".provider",
      file
    )
  }

  val cameraLauncher = rememberLauncherForActivityResult(
    contract = ActivityResultContracts.TakePicture()
  ) { success ->
    if (success) {
      imageUri = uri
    }
  }

  val permissionLauncher = rememberLauncherForActivityResult(
    contract = ActivityResultContracts.RequestPermission()
  ) { isGranted ->
    if (isGranted) {
      scannerViewModel.showToast(context, "Permiso concedido")
      cameraLauncher.launch(uri)
    } else {
      scannerViewModel.showToast(context, "Permiso denegado")
    }
  }

  LaunchedEffect(imageUri) {
    imageUri?.let {
      scannerViewModel.onRecognizedText(it, context)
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
        val permissionCheckResult =
          ContextCompat.checkSelfPermission(context, android.Manifest.permission.CAMERA)
        if (permissionCheckResult == android.content.pm.PackageManager.PERMISSION_GRANTED) {
          cameraLauncher.launch(uri)
        } else {
          permissionLauncher.launch(android.Manifest.permission.CAMERA)
        }
      }
      .padding(16.dp, 8.dp)

    if (imageUri != null) {
      Image(
        modifier = modifier,
        painter = rememberAsyncImagePainter(model = imageUri),
        contentDescription = null
      )
    } else {
      Image(
        modifier = modifier,
        imageVector = Icons.Default.CameraAlt,
        contentDescription = "Tomar foto"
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


/**
 * Crea un archivo de imagen temporal en el directorio de almacenamiento externo.
 *
 * @param context El contexto de la aplicación.
 * @return El archivo de imagen temporal creado.
 */
fun Context.createImageFile(): File {
  val timestamp = getDateInstance().format(Date())
  val imageFileName = "JPEG_${timestamp}_"
  return File.createTempFile(
    imageFileName,
    ".jpg",
    externalCacheDir
  )
}