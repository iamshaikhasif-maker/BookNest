package com.example.booknest.core.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.booknest.features.onboarding.onBoardingScreen
import com.example.booknest.features.splash.SplashScreen

@Composable
fun AppNovHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = OnBoardingScreenRoute
    ) {
        composable<SplashScreenRoute> {
            SplashScreen(
                onSplashCompleted = {
                    navController.navigate(OnBoardingScreenRoute) {
                        popUpTo<SplashScreenRoute> { inclusive = true }
                    }
                }
            )
        }

        composable<OnBoardingScreenRoute> {
            onBoardingScreen(){}
        }
    }
}
