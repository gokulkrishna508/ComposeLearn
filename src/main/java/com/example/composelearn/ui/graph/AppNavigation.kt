package com.example.composelearn.ui.graph

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.navigation.navDeepLink
import com.example.composelearn.SunRiseSet
import com.example.composelearn.ui.DeepLinkDetailScreen
import com.example.composelearn.ui.users.UserScreen

@Composable
fun AppNavigation(
    navController: NavHostController = rememberNavController()
) {

    NavHost(
        navController = navController,
        startDestination = "sunrise"
    ) {
        composable("sunrise") {
            SunRiseSet(
                onNavigateToDetail = {
                    navController.navigate("detail/InternalButtonTest")
                },
                onNavigateToUserList = {
                    navController.navigate("users")
                }
            )
        }
        composable("users") {
            UserScreen()
        }
        composable(
            route = "detail/{name}",
            arguments = listOf(
                navArgument("name") {
                    type = NavType.StringType
                    defaultValue = "Default"
                }
            ),
            deepLinks = listOf(
                navDeepLink {
                    uriPattern = "https://en.wikipedia.org/wiki/{name}"
                }
            )
        ) { backStackEntry ->
            val data = backStackEntry.arguments?.getString("name")
            DeepLinkDetailScreen(
                data = data,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}
