package ru.dekabrsky.rfl.repos.presentation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.padding
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController

sealed class RootDest(val route: String) {
    data object Repos : RootDest("repos")
    data object Favorites : RootDest("favorites")
    data object Profile : RootDest("profile")
}

sealed class ReposDest(val route: String) {
    data object List : ReposDest("repos/list")
    data object Details : ReposDest("repos/details/{id}") {
        fun create(id: Long) = "repos/details/$id"
    }
}

@Composable
fun RootNav(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    val items = remember { listOf(RootDest.Repos, RootDest.Favorites, RootDest.Profile) }
    val backStackEntry by navController.currentBackStackEntryAsState()
    val current = backStackEntry?.destination?.route

    Scaffold(
        bottomBar = {
            NavigationBar {
                items.forEach { dest ->
                    val selected = current?.startsWith(dest.route) == true
                    val icon = when (dest) {
                        RootDest.Repos -> Icons.AutoMirrored.Filled.List
                        RootDest.Favorites -> Icons.Filled.Favorite
                        RootDest.Profile -> Icons.Filled.Person
                    }
                    NavigationBarItem(
                        selected = selected,
                        onClick = {
                            navController.navigate(dest.route) {
                                popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(icon, contentDescription = null) }
                    )
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = RootDest.Repos.route,
            modifier = modifier.padding(padding)
        ) {
            composable(RootDest.Repos.route) {
                ReposNav()
            }
            composable(RootDest.Favorites.route) {
                PlaceholderScreen("Favorites")
            }
            composable(RootDest.Profile.route) {
                PlaceholderScreen("Profile")
            }
        }
    }
}

@Composable
private fun ReposNav() {
    val nav = rememberNavController()
    val vm = androidx.lifecycle.viewmodel.compose.viewModel<ReposViewModel>()

    NavHost(navController = nav, startDestination = ReposDest.List.route) {
        composable(ReposDest.List.route) {
            ReposListScreen(vm) { id ->
                nav.navigate(ReposDest.Details.create(id))
            }
        }
        composable(ReposDest.Details.route) { backStack ->
            val id = backStack.arguments?.getString("id")?.toLongOrNull()
            if (id != null) vm.select(id)
            RepoDetailsScreen(vm)
        }
    }
}

@Composable
private fun PlaceholderScreen(title: String) {
    androidx.compose.material3.Text(text = title)
}

