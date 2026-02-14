package com.example.my_compose_garbage.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.my_compose_garbage.authentication.ui.LoginScreen
import com.example.my_compose_garbage.authentication.ui.SignupScreen
import com.example.my_compose_garbage.introduction.ui.IntroductionScreen


@Composable
fun GarbageAppNavHost(
    modifier: Modifier,
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Routes.INTRODUCTION.route,
        modifier = modifier
    ) {
        composable(Routes.INTRODUCTION.route) {
            IntroductionScreen(onClick = {navController.navigate(Routes.LOGIN.route)})
        }

        composable(Routes.LOGIN.route) {
            LoginScreen(
                onHighlightedSignup = {navController.navigate(Routes.SIGNUP.route)}
            )
        }

        composable(Routes.SIGNUP.route) {
            SignupScreen(
                onHighlightedLogin = {navController.navigate(Routes.LOGIN.route)}
            )
        }


    }
}