package com.martin.devglossaryapp.navigation

import android.app.Application
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.martin.ticketmarketplace.data.repository.UserRepository


import com.martin.ticketmarketplace.screens.navigation.ROOT_SPLASH

@RequiresApi(Build.VERSION_CODES.Q)
@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = ROOT_SPLASH,
    onToggleTheme: () -> Unit
) {
    val context = LocalContext.current.applicationContext as Application

    // --- TERM VIEWMODEL ---
    // This is correct as TermViewModelFactory expects the Application context
    val termViewModel: TermViewModel = viewModel(
        factory = TermViewModelFactory(context)
    )

    // --- AUTH VIEWMODEL ---
    // Step 1: Get the database instance
    val appDatabase = UserDatabase.getDatabase(context)
    // Step 2: Create the UserRepository with the DAO
    val authRepository = UserRepository(appDatabase.userDao())
    // Step 3: Create the AuthViewModel, passing the repository to the factory
    val authViewModel: AuthViewModel = viewModel(
        factory = AuthViewModelFactory(authRepository)
    )

    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        // --- MAIN SCREENS ---
        composable(ROOT_HOME) {
            HomeScreen(navController)
        }

        composable(ROOT_LOGIN) {
            LoginScreen(
                authViewModel = authViewModel,
                navController = navController,
                onLoginSuccess = { role ->
                    if (role == "Admin") {
                        navController.navigate(ROOT_UPLOADTERMS) {
                            popUpTo(ROOT_LOGIN) { inclusive = true }
                            launchSingleTop = true
                        }
                    } else {
                        navController.navigate(ROOT_HOME) {
                            popUpTo(ROOT_LOGIN) { inclusive = true }
                            launchSingleTop = true
                        }
                    }
                }
            )
        }

        composable(ROOT_REGISTER) {
            RegisterScreen(
                authViewModel = authViewModel,
                navController = navController,
                onRegisterSuccess = {
                    navController.navigate(ROOT_LOGIN) {
                        popUpTo(ROOT_REGISTER) { inclusive = true }
                    }
                }
            )
        }

        composable(ROOT_SPLASH) {
            SplashScreenScreen(navController)
        }

        composable(ROOT_UPLOADTERMS) {
            UploadTermScreen(navController, termViewModel)
        }

        composable(ROOT_VIEWTERMS) {
            ViewTermsScreen(navController, termViewModel)
        }

        composable(ROOT_SETTINGS) {
            SettingsScreen(navController, onToggleTheme)
        }

        composable(ROOT_ADMINSVIEW) {
            AdminsviewScreen(authViewModel, navController)
        }
    }
}
