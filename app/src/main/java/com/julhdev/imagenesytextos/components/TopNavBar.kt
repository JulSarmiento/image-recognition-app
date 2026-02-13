package com.julhdev.imagenesytextos.components

import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.NavController
import com.julhdev.imagenesytextos.navigation.models.NavItem
import com.julhdev.imagenesytextos.viewModel.ScannerViewModel

/**
 * Composable que representa la barra de navegación superior de la aplicación.
 * @param navController El controlador de navegación.
 * @param routes La lista de rutas de navegación.
 * @usage TopNavBar(navController, routes)
 */
@Composable
fun TopNavBar(
  navController: NavController,
  routes: List<NavItem>,
  scannerViewModel: ScannerViewModel
) {
  var selectedTab by remember { mutableIntStateOf(0) }.apply {
    scannerViewModel.cleanText()
  }

  PrimaryTabRow (
    selectedTabIndex = selectedTab,
  ) {
    routes.forEachIndexed { index, route ->
      Tab(
        selected = selectedTab == index,
        onClick = {
          selectedTab = index
          navController.navigate(route.route){
            popUpTo(navController.graph.startDestinationId)
            launchSingleTop = true
            restoreState = true
          }
        },
        text = { Text(route.route) }
      )
    }
  }
}