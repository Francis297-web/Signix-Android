package com.example.signix

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Emergency
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.signix.ui.screens.DictionaryScreen
import com.example.signix.ui.screens.EmergencyScreen
import com.example.signix.ui.screens.FeedScreen
import com.example.signix.ui.screens.LessonsScreen
import com.example.signix.ui.screens.PracticeScreen
import com.example.signix.ui.screens.ProfileScreen
import com.example.signix.ui.theme.SignixTheme

sealed class Screen(val route: String, val title: String, val icon: androidx.compose.ui.graphics.vector.ImageVector) {
    object Home : Screen("home", "Home", Icons.Default.Home)
    object Lessons : Screen("lessons", "Lessons", Icons.Default.School)
    object Practice : Screen("practice", "Practice", Icons.Default.CameraAlt)
    object Dictionary : Screen("dictionary", "Dictionary", Icons.Default.Book)
    object Profile : Screen("profile", "Profile", Icons.Default.Person)
}

@OptIn(ExperimentalMaterial3Api::class)
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SignixTheme {
                MainAppContent()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainAppContent() {
    val navController = rememberNavController()
    val items = listOf(
        Screen.Home,
        Screen.Lessons,
        Screen.Practice,
        Screen.Dictionary,
        Screen.Profile,
    )

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            val navBackStackEntry by navController.currentBackStackEntryAsState()
            val currentRoute = navBackStackEntry?.destination?.route
            if (currentRoute != Screen.Home.route) {
                TopAppBar(
                    title = { Text(items.find { it.route == currentRoute }?.title ?: "Signix") },
                )
            }
        },
        bottomBar = {
            NavigationBar {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination
                items.forEach { screen ->
                    NavigationBarItem(
                        icon = { Icon(screen.icon, contentDescription = null) },
                        label = { Text(screen.title) },
                        selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true,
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
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { navController.navigate("emergency") },
                containerColor = Color.Red,
                contentColor = Color.White
            ) {
                Icon(Icons.Default.Emergency, contentDescription = "Emergency")
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            NavHost(navController, startDestination = Screen.Home.route) {
                composable(Screen.Home.route) { FeedScreen() }
                composable(Screen.Lessons.route) { LessonsScreen() }
                composable(Screen.Practice.route) { PracticeScreen() }
                composable(Screen.Dictionary.route) { DictionaryScreen() }
                composable(Screen.Profile.route) { ProfileScreen() }
                composable("emergency") { EmergencyScreen() }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainAppPreview() {
    SignixTheme {
        MainAppContent()
    }
}
