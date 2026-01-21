package com.julhdev.imagenesytextos

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState

@Composable
fun currentRoute(navController: NavController): String {
  val current by navController.currentBackStackEntryAsState()
  return current?.destination?.route ?: ""
}

@Composable
fun TabNavigation(
  navController: NavController,
//  routes: List<NavItems>
){

}