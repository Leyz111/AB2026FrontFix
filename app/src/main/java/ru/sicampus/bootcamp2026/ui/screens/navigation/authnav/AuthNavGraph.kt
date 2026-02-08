package ru.sicampus.bootcamp2026.ui.screens.navigation.authnav

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.runBlocking
import ru.sicampus.bootcamp2026.data.source.AuthLocalDataSource
import ru.sicampus.bootcamp2026.ui.screens.auth.AuthorizationScreen
import ru.sicampus.bootcamp2026.ui.screens.profile.ProfileScreen

@RequiresApi(Build.VERSION_CODES.P)
@Composable
fun AuthNavGraph(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
) {
    // UseCase и Launched
    val currentToken = runBlocking { AuthLocalDataSource.getToken() }
    NavHost(
        modifier = modifier,
        navController = navController,
        startDestination = if (currentToken == null) "Auth" else "Profile" // Changed to String literals
    ) {
        composable("Auth") { // Changed to String literal
            AuthorizationScreen(
                navController = navController
            )
        }

        composable("Profile") { // Changed to String literal
            ProfileScreen()
        }
    }
}