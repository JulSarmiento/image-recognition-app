package com.julhdev.imagenesytextos.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.julhdev.imagenesytextos.viewModel.ScannerViewModel
import com.julhdev.imagenesytextos.views.CameraView
import com.julhdev.imagenesytextos.views.CollectionGalleryView
import com.julhdev.imagenesytextos.views.HomeView
import com.julhdev.imagenesytextos.views.GaleryView

/**
 * Composable que maneja la navegación de la aplicación.
 * @param navController El controlador de navegación.`
 * @param scannerViewModel El ViewModel del scanner.
 * @see NavHost
 * @see com.julhdev.imagenesytextos.navigation.models.NavItem
 * @usage NavManager(navController, scannerViewModel)
 */
@Composable
fun NavManager(navController: NavHostController, scannerViewModel: ScannerViewModel) {

  NavHost(
    navController = navController,
    startDestination = Screens.all[0].route
  ){
    Screens.all.forEach { screen ->
      composable(screen.route) {
        when (screen.route) {
          "Home" -> HomeView(navController, scannerViewModel)
          "Collection" -> CollectionGalleryView(navController, scannerViewModel)
          "Gallery" -> GaleryView(navController, scannerViewModel)
          "Camera" -> CameraView(navController, scannerViewModel)
        }
      }
    }
  }
}