package com.kreggscode.german_ukrainianverbs.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.kreggscode.german_ukrainianverbs.navigation.Screen
import com.kreggscode.german_ukrainianverbs.ui.components.*
import com.kreggscode.german_ukrainianverbs.ui.theme.*
import com.kreggscode.german_ukrainianverbs.viewmodel.HomeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navController: NavController,
    isDarkTheme: Boolean,
    onThemeToggle: () -> Unit,
    viewModel: HomeViewModel = hiltViewModel()
) {
    BackHandler {
        // Do nothing - prevent back on home screen
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "German-Ukrainian Verbs AI",
                        style = MaterialTheme.typography.titleLarge
                    )
                },
                actions = {
                    IconButton(onClick = { navController.navigate(Screen.Scanner.route) }) {
                        Icon(Icons.Default.CameraAlt, "Scanner")
                    }
                    IconButton(onClick = onThemeToggle) {
                        Icon(
                            if (isDarkTheme) Icons.Default.LightMode else Icons.Default.DarkMode,
                            "Toggle Theme"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background.copy(alpha = 0.95f)
                )
            )
        },
        bottomBar = {
            FloatingNavigationBar(
                currentRoute = Screen.Home.route,
                onNavigate = { route -> navController.navigate(route) }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item { Spacer(modifier = Modifier.height(8.dp)) }
            
            // Stats Section
            item {
                Text(
                    "Your Progress",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
            
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    StatCard(
                        title = "German Verbs",
                        value = "100+",
                        icon = { Text("🇩🇪", style = MaterialTheme.typography.headlineMedium) },
                        modifier = Modifier.weight(1f),
                        gradient = listOf(GermanRed, GermanGold)
                    )
                    StatCard(
                        title = "Ukrainian Verbs",
                        value = "100+",
                        icon = { Text("🇺🇦", style = MaterialTheme.typography.headlineMedium) },
                        modifier = Modifier.weight(1f),
                        gradient = listOf(UkrainianBlue, UkrainianYellow)
                    )
                }
            }
            
            // German Section
            item {
                Text(
                    "🇩🇪 German Verbs",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
            
            items(getGermanFeatures()) { feature ->
                FeatureCard(
                    feature = feature,
                    onClick = { navController.navigate(Screen.GermanVerbs.route) }
                )
            }
            
            // Ukrainian Section
            item {
                Text(
                    "🇺🇦 Ukrainian Verbs",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
            
            items(getUkrainianFeatures()) { feature ->
                FeatureCard(
                    feature = feature,
                    onClick = { navController.navigate(Screen.UkrainianVerbs.route) }
                )
            }
            
            item { Spacer(modifier = Modifier.height(80.dp)) }
        }
    }
}

@Composable
fun FeatureCard(
    feature: Feature,
    onClick: () -> Unit
) {
    GlassmorphicCard(onClick = onClick) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = feature.icon,
                        style = MaterialTheme.typography.headlineMedium
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = feature.title,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = feature.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                )
            }
            Icon(
                Icons.Default.ChevronRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
            )
        }
    }
}

@Composable
fun FloatingNavigationBar(
    currentRoute: String,
    onNavigate: (String) -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 16.dp),
        shape = MaterialTheme.shapes.extraLarge,
        color = GlassWhite,
        tonalElevation = 8.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            NavItem(
                icon = Icons.Default.Home,
                label = "Home",
                selected = currentRoute == Screen.Home.route,
                onClick = { onNavigate(Screen.Home.route) }
            )
            NavItem(
                icon = Icons.Default.Book,
                label = "German",
                selected = currentRoute == Screen.GermanVerbs.route,
                onClick = { onNavigate(Screen.GermanVerbs.route) }
            )
            NavItem(
                icon = Icons.Default.MenuBook,
                label = "Ukrainian",
                selected = currentRoute == Screen.UkrainianVerbs.route,
                onClick = { onNavigate(Screen.UkrainianVerbs.route) }
            )
            NavItem(
                icon = Icons.Default.CameraAlt,
                label = "Scanner",
                selected = currentRoute == Screen.Scanner.route,
                onClick = { onNavigate(Screen.Scanner.route) }
            )
            NavItem(
                icon = Icons.Default.Chat,
                label = "Chat",
                selected = currentRoute == Screen.Chat.route,
                onClick = { onNavigate(Screen.Chat.route) }
            )
        }
    }
}

@Composable
fun NavItem(
    icon: ImageVector,
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .padding(8.dp)
            .then(
                if (selected) Modifier else Modifier
            )
    ) {
        IconButton(onClick = onClick) {
            Icon(
                icon,
                contentDescription = label,
                tint = if (selected) Indigo else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            )
        }
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = if (selected) Indigo else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
        )
    }
}

data class Feature(
    val icon: String,
    val title: String,
    val description: String
)

fun getGermanFeatures() = listOf(
    Feature(
        "🔀",
        "Separable Verbs",
        "Learn how prefixes split: aufstehen → ich stehe auf"
    ),
    Feature(
        "🔒",
        "Inseparable Verbs",
        "Prefixes that never split: verstehen → ich verstehe"
    ),
    Feature(
        "📚",
        "Common Verbs",
        "100+ most frequently used German verbs"
    ),
    Feature(
        "⚡",
        "Modal Verbs",
        "können, müssen, wollen, dürfen, sollen, mögen"
    ),
    Feature(
        "💪",
        "Strong vs Weak",
        "Master conjugation patterns"
    ),
    Feature(
        "⏰",
        "6 Tenses",
        "Present, Past, Perfect, Pluperfect, Future I & II"
    ),
    Feature(
        "🪞",
        "Reflexive Verbs",
        "Verbs with sich: sich freuen, sich erinnern"
    )
)

fun getUkrainianFeatures() = listOf(
    Feature(
        "🔄",
        "Verb Aspects",
        "Perfective/Imperfective pairs (like Polish)"
    ),
    Feature(
        "▶️",
        "Imperfective Verbs",
        "Ongoing actions - has ALL 3 tenses"
    ),
    Feature(
        "✅",
        "Perfective Verbs",
        "Completed actions - NO present tense!"
    ),
    Feature(
        "📚",
        "Common Verbs",
        "100+ essential Ukrainian verb pairs"
    ),
    Feature(
        "⏰",
        "3 Tenses",
        "Past, Present, Future (simpler than German!)"
    ),
    Feature(
        "👫",
        "Gender Agreement",
        "Past tense changes by gender: писав/писала/писало"
    ),
    Feature(
        "🔮",
        "Future Forms",
        "Simple (perfective) vs Compound (буду + infinitive)"
    )
)
