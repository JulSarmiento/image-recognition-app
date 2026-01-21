package com.julhdev.imagenesytextos.navigation

import com.julhdev.imagenesytextos.navigation.models.NavItem

/**
 * Objeto que contiene una lista de todos los elementos de navegación en la aplicación.
 * @property all La lista de elementos de navegación.
 * @see com.julhdev.imagenesytextos.navigation.models.NavItem
 * @usage Screens.all
 */
object Screens {
  val all: List<NavItem> = listOf(
    NavItem("Home", "Home"),
    NavItem("Collection", "CollectionGalleryView"),
    NavItem("Gallery", "GalleryView"),
    NavItem("Camera", "CameraView")
  )
}



