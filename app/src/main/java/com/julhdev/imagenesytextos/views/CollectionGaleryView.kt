package com.julhdev.imagenesytextos.views

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.julhdev.imagenesytextos.viewModel.ScannerViewModel


@Composable
fun CollectionGalleryView(
  navController: NavController,
  scannerViewModel: ScannerViewModel
){
  Column(
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.Center,
    modifier = Modifier
      .fillMaxSize()
  ) {
    Text(
      text = "Coleccion" ,
      fontWeight = FontWeight.Bold,
      fontSize = 50.sp
    )
  }
}