package com.example.lab2android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.*
import com.example.lab2android.ui.theme.Lab2androidTheme
import com.example.lab2android.ui.screens.profile.SecondSubScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab2androidTheme {
                Lab2App()
            }
        }
    }
}
@PreviewScreenSizes
@Composable
fun Lab2App() {
    var currentDestination by rememberSaveable { mutableStateOf(AppDestinations.HOME) }
    val viewModel: MainViewModel = viewModel()
    val homeNavController = rememberNavController()

    NavigationSuiteScaffold(
        navigationSuiteItems = {
            AppDestinations.entries.forEach {
                item(
                    icon = { Icon(it.icon, contentDescription = it.label) },
                    label = { Text(it.label) },
                    selected = it == currentDestination,
                    onClick = { currentDestination = it }
                )
            }
        }
    ) {
        when (currentDestination) {
            AppDestinations.HOME -> {
                NavHost(
                    navController = homeNavController,
                    startDestination = "profile_main"
                ) {
                    composable("profile_main") {
                        ProfileMainSubScreen(
                            viewModel = viewModel,
                            onNavigateToOldLayout = {
                                homeNavController.navigate("old_layout")
                            },
                            onNavigateToSecond = {
                                homeNavController.navigate("second_sub")
                            }
                        )
                    }
                    composable("old_layout") {
                        OldLayoutScreen(
                            onNext = { homeNavController.navigate("second_sub") },
                            onBack = { homeNavController.popBackStack() }
                        )
                    }
                    composable("second_sub") {
                        SecondSubScreen(
                            onBack = { homeNavController.popBackStack() }
                        )
                    }
                }
            }
            AppDestinations.SERVICES -> FavoritesScreen(viewModel)
            AppDestinations.SETTINGS -> SettingsScreen(viewModel)
        }
    }
}

enum class AppDestinations(
    val label: String,
    val icon: ImageVector
) {
    HOME("Головна", Icons.Default.AccountBox),
    SERVICES("Послуги", Icons.Default.Favorite),
    SETTINGS("Налаштування", Icons.Default.Settings)
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: MainViewModel,
    onNavigateToBooking: () -> Unit,
    onNavigateToServices: () -> Unit
) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Салон краси") }) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = viewModel.profileMessage,
                style = MaterialTheme.typography.titleMedium
            )

            Button(
                onClick = { viewModel.updateProfile() },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Оновити")
            }

            Button(
                onClick = onNavigateToBooking,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Записатися")
            }

            Button(
                onClick = onNavigateToServices,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Послуги")
            }
        }
    }
}

