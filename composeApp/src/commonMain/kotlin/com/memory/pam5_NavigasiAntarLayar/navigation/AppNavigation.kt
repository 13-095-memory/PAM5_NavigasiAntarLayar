package com.memory.pam5_NavigasiAntarLayar.navigation

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.memory.pam5_NavigasiAntarLayar.screens.favorites.FavoritesScreen
import com.memory.pam5_NavigasiAntarLayar.screens.notes.AddNoteScreen
import com.memory.pam5_NavigasiAntarLayar.screens.notes.EditNoteScreen
import com.memory.pam5_NavigasiAntarLayar.screens.notes.NoteDetailScreen
import com.memory.pam5_NavigasiAntarLayar.screens.notes.NoteListScreen
import com.memory.pam5_NavigasiAntarLayar.screens.profile.ProfileScreen
import com.memory.pam5_NavigasiAntarLayar.viewmodel.NoteViewModel
import com.memory.pam5_NavigasiAntarLayar.viewmodel.ThemeViewModel
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.unit.sp



data class BottomNavItem(
    val screen: Screen,
    val label: String,
    val icon: @Composable () -> Unit
)

@Composable
fun AppNavigation(themeViewModel: ThemeViewModel) {
    val navController = rememberNavController()
    val noteViewModel: NoteViewModel = viewModel()

    val bottomNavItems = listOf(
        BottomNavItem(Screen.Notes, "MyNotes", {
            Text("📖", fontSize = 18.sp)
        }),
        BottomNavItem(Screen.Favorites, "Favorites", {
            Text("✦", style = MaterialTheme.typography.titleMedium)
        }),
        BottomNavItem(Screen.Profile, "Profile", {
            Text("○", style = MaterialTheme.typography.titleMedium)
        })
    )

    Scaffold(
        bottomBar = {
            BottomNavigationBar(
                navController = navController,
                items = bottomNavItems
            )
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = Screen.Notes.route,
            modifier = Modifier.padding(paddingValues)
        ) {
            composable(Screen.Notes.route) {
                NoteListScreen(
                    onNoteClick = { noteId ->
                        navController.navigate(Screen.NoteDetail.createRoute(noteId))
                    },
                    onAddClick = {
                        navController.navigate(Screen.AddNote.route)
                    },
                    viewModel = noteViewModel
                )
            }
            composable(Screen.Favorites.route) {
                FavoritesScreen(
                    onNoteClick = { noteId ->
                        navController.navigate(Screen.NoteDetail.createRoute(noteId))
                    },
                    viewModel = noteViewModel
                )
            }
            composable(Screen.Profile.route) {
                ProfileScreen(themeViewModel = themeViewModel)
            }
            composable(
                route = Screen.NoteDetail.route,
                arguments = listOf(
                    navArgument("noteId") { type = NavType.IntType }
                )
            ) { backStackEntry ->
                val noteId = backStackEntry.arguments?.getInt("noteId") ?: 0
                NoteDetailScreen(
                    noteId = noteId,
                    onBack = { navController.popBackStack() },
                    onEditClick = { id ->
                        navController.navigate(Screen.EditNote.createRoute(id))
                    },
                    viewModel = noteViewModel
                )
            }
            composable(Screen.AddNote.route) {
                AddNoteScreen(
                    onBack = { navController.popBackStack() },
                    viewModel = noteViewModel
                )
            }
            composable(
                route = Screen.EditNote.route,
                arguments = listOf(
                    navArgument("noteId") { type = NavType.IntType }
                )
            ) { backStackEntry ->
                val noteId = backStackEntry.arguments?.getInt("noteId") ?: 0
                EditNoteScreen(
                    noteId = noteId,
                    onBack = { navController.popBackStack() },
                    viewModel = noteViewModel
                )
            }
        }
    }
}
@Composable
fun BottomNavigationBar(
    navController: NavController,
    items: List<BottomNavItem>
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    NavigationBar {
        items.forEach { item ->
            NavigationBarItem(
                selected = currentRoute == item.screen.route,
                onClick = {
                    navController.navigate(item.screen.route) {
                        popUpTo(Screen.Notes.route) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                icon = { item.icon() },
                label = { Text(item.label) }
            )
        }
    }
}