package com.example.colorit.ui.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        composable(Screen.Splash.route) {
            PlaceholderScreen(title = "Splash Screen (Ph 2)") {
                navController.navigate(Screen.Home.route) {
                    popUpTo(Screen.Splash.route) { inclusive = true }
                }
            }
        }
        composable(Screen.Home.route) {
            PlaceholderScreen(title = "Home Screen (Ph 2)")
        }
        composable(Screen.ColoringBook.route) {
            PlaceholderScreen(title = "Coloring Book (Ph 3)")
        }
        composable(Screen.FreeDraw.route) {
            PlaceholderScreen(title = "Free Draw (Ph 4)")
        }
        composable(Screen.GlowDraw.route) {
            PlaceholderScreen(title = "Glow Draw (Ph 5)")
        }
        composable(Screen.Stickers.route) {
            PlaceholderScreen(title = "Sticker Mode (Ph 6)")
        }
        composable(Screen.Gallery.route) {
            PlaceholderScreen(title = "Gallery (Ph 7)")
        }
        composable(Screen.Settings.route) {
            PlaceholderScreen(title = "Settings (Ph 8)")
        }
    }
}

@Composable
private fun PlaceholderScreen(
    title: String,
    onTap: (() -> Unit)? = null
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .run {
                if (onTap != null) {
                    // Let user tap anywhere to proceed from splash in placeholder mode
                    clickable { onTap() }
                } else this
            },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.headlineMedium.copy(fontSize = 24.sp),
            color = MaterialTheme.colorScheme.primary
        )
    }
}
