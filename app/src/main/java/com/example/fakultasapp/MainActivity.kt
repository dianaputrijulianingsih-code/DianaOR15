package com.example.fakultasapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.fakultasapp.ui.screens.AboutScreen
import com.example.fakultasapp.ui.screens.DetailScreen
import com.example.fakultasapp.ui.screens.HomeScreen
import com.example.fakultasapp.ui.screens.LoginScreen
import com.example.fakultasapp.ui.theme.FakultasAppTheme
import com.example.fakultasapp.viewmodel.FakultasViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FakultasAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    FakultasApp()
                }
            }
        }
    }
}

@Composable
fun FakultasApp() {
    val navController = rememberNavController()

    // ViewModel di-share ke HomeScreen dan DetailScreen
    val fakultasViewModel: FakultasViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {
        // ── Halaman Login ───────────────────────────────────────
        composable("login") {
            LoginScreen(navController = navController)
        }

        // ── Halaman Home ────────────────────────────────────────
        composable("home") {
            HomeScreen(
                navController = navController,
                viewModel = fakultasViewModel
            )
        }

        // ── Halaman Detail ──────────────────────────────────────
        composable(
            route = "detail/{fakultasId}",
            arguments = listOf(
                navArgument("fakultasId") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val fakultasId = backStackEntry.arguments?.getInt("fakultasId") ?: 1
            DetailScreen(
                navController = navController,
                fakultasId = fakultasId,
                viewModel = fakultasViewModel
            )
        }

        // ── Halaman About ───────────────────────────────────────
        composable("about") {
            AboutScreen(navController = navController)
        }
    }
}