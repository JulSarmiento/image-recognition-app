package com.julhdev.imagenesytextos.navigation.models

import kotlinx.serialization.Serializable

/**
 * Clase que representa un elemento de navegación en la aplicación.
 * @property route La ruta asociada al elemento de navegación.
 * @property title El título asociado al elemento de navegación.
 * @constructor Crea un objeto NavItem con la ruta y el título especificados.
 * @see kotlinx.serialization.Serializable
 * @usage NavItem("route", "title")
 */
@Serializable
data class NavItem(
  val route: String,
  val title: String
)