package com.example.questapi_0097.uicontroller

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.questapi_0097.uicontroller.route.DestinasiDetail
import com.example.questapi_0097.uicontroller.route.DestinasiEdit
import com.example.questapi_0097.uicontroller.route.DestinasiEntry
import com.example.questapi_0097.uicontroller.route.DestinasiHome
import com.example.questapi_0097.uicontroller.view.DetailSiswaScreen
import com.example.questapi_0097.uicontroller.view.EditSiswaScreen
import com.example.questapi_0097.uicontroller.view.EntrySiswaScreen
import com.example.questapi_0097.uicontroller.view.HomeScreen

@Composable
fun DataSiswaApp(
    navController: NavHostController = rememberNavController(),
    modifier: Modifier = Modifier
) {
    HostNavigasi(navController = navController, modifier = modifier)
}

@Composable
fun HostNavigasi(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = DestinasiHome.route,
        modifier = modifier
    ) {
        composable(DestinasiHome.route) {
            HomeScreen(
                navigateToItemEntry = { navController.navigate(DestinasiEntry.route) },
                navigateToItemUpdate = {
                    navController.navigate("${DestinasiDetail.route}/$it")
                }
            )
        }
        composable(DestinasiEntry.route) {
            EntrySiswaScreen(
                navigateBack = { navController.navigateUp() }
            )
        }
        composable(
            route = DestinasiDetail.routeWithArgs,
            arguments = listOf(navArgument(DestinasiDetail.itemIdArg) {
                type = NavType.IntType
            })
        ) {
            DetailSiswaScreen(
                navigateToEditItem = {
                    navController.navigate("${DestinasiEdit.route}/$it")
                },
                navigateBack = { navController.navigateUp() },
                navigateToHome = { navController.navigateToHome() }
            )
        }
        composable(
            route = DestinasiEdit.routeWithArgs,
            arguments = listOf(navArgument(DestinasiEdit.itemIdArg) {
                type = NavType.IntType
            })
        ) {
            EditSiswaScreen(
                navigateBack = { navController.navigateToHome() },
                onNavigateUp = { navController.navigateUp() }
            )
        }
    }
}

private fun NavHostController.navigateToHome() {
    navigate(DestinasiHome.route) {
        popUpTo(DestinasiHome.route) {
            inclusive = true
        }
        launchSingleTop = true
    }
}