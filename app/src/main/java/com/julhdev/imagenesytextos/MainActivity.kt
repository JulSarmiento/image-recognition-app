package com.julhdev.imagenesytextos

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddAPhoto
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.julhdev.imagenesytextos.components.TopNavBar
import com.julhdev.imagenesytextos.navigation.NavManager
import com.julhdev.imagenesytextos.navigation.Screens
import com.julhdev.imagenesytextos.ui.theme.ImagenesYTextosTheme
import com.julhdev.imagenesytextos.viewModel.ScannerViewModel

class MainActivity : ComponentActivity() {

  val scannerViewModel: ScannerViewModel by viewModels()

  @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      ImagenesYTextosTheme(
        darkTheme = false
      ) {
        val navController = rememberNavController()

        Scaffold { contentPadding ->
          Column(
            modifier = Modifier
              .padding(contentPadding)
              .fillMaxSize()
          ) {
            TopNavBar(navController, Screens.all, scannerViewModel)
            NavManager(navController, scannerViewModel)
          }
        }
      }
    }
  }
}


