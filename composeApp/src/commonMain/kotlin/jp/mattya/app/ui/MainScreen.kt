package jp.mattya.app.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import jp.mattya.app.ui.chat.ChatScreen
import jp.mattya.app.ui.favorites.FavoritesScreen
import jp.mattya.app.ui.history.HistoryScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    navController: NavHostController = rememberNavController()
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    
    // Responsive layout based on window size
    BoxWithConstraints {
        val isLargeScreen = maxWidth > 600.dp
        
        if (isLargeScreen) {
            // Tablet/Desktop layout with sidebar
            Row(modifier = Modifier.fillMaxSize()) {
                // Sidebar navigation
                NavigationRail(
                    modifier = Modifier.fillMaxHeight()
                ) {
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    Screen.entries.forEach { screen ->
                        val selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true
                        
                        NavigationRailItem(
                            icon = {
                                Icon(
                                    imageVector = if (selected) screen.selectedIcon else screen.unselectedIcon,
                                    contentDescription = screen.title
                                )
                            },
                            label = { Text(screen.title) },
                            selected = selected,
                            onClick = {
                                navController.navigate(screen.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        )
                    }
                }
                
                // Main content
                NavHost(
                    navController = navController,
                    startDestination = Screen.Chat.route,
                    modifier = Modifier.weight(1f)
                ) {
                    composable(Screen.Chat.route) {
                        ChatScreen()
                    }
                    composable(Screen.History.route) {
                        HistoryScreen()
                    }
                    composable(Screen.Favorites.route) {
                        FavoritesScreen()
                    }
                }
            }
        } else {
            // Mobile layout with bottom navigation
            Scaffold(
                bottomBar = {
                    NavigationBar {
                        Screen.entries.forEach { screen ->
                            val selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true
                            
                            NavigationBarItem(
                                icon = {
                                    Icon(
                                        imageVector = if (selected) screen.selectedIcon else screen.unselectedIcon,
                                        contentDescription = screen.title
                                    )
                                },
                                label = { Text(screen.title) },
                                selected = selected,
                                onClick = {
                                    navController.navigate(screen.route) {
                                        popUpTo(navController.graph.findStartDestination().id) {
                                            saveState = true
                                        }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                }
                            )
                        }
                    }
                }
            ) { innerPadding ->
                NavHost(
                    navController = navController,
                    startDestination = Screen.Chat.route,
                    modifier = Modifier.padding(innerPadding)
                ) {
                    composable(Screen.Chat.route) {
                        ChatScreen()
                    }
                    composable(Screen.History.route) {
                        HistoryScreen()
                    }
                    composable(Screen.Favorites.route) {
                        FavoritesScreen()
                    }
                }
            }
        }
    }
}