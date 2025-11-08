package com.kreggscode.german_ukrainianverbs.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.kreggscode.german_ukrainianverbs.data.model.UkrainianVerbPair
import com.kreggscode.german_ukrainianverbs.navigation.Screen
import com.kreggscode.german_ukrainianverbs.ui.components.*
import com.kreggscode.german_ukrainianverbs.ui.theme.*
import com.kreggscode.german_ukrainianverbs.viewmodel.UkrainianVerbsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UkrainianVerbsScreen(
    navController: NavController,
    viewModel: UkrainianVerbsViewModel = hiltViewModel()
) {
    val verbs by viewModel.verbs.collectAsState()
    var searchQuery by remember { mutableStateOf("") }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("🇺🇦 Ukrainian Verbs") },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(Icons.Default.ArrowBack, "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background.copy(alpha = 0.95f)
                )
            )
        },
        bottomBar = {
            FloatingNavigationBar(
                currentRoute = Screen.UkrainianVerbs.route,
                onNavigate = { route -> navController.navigate(route) }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 20.dp)
        ) {
            Spacer(modifier = Modifier.height(16.dp))
            
            // Search bar
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { 
                    searchQuery = it
                    viewModel.searchVerbs(it)
                },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Search Ukrainian verbs...") },
                leadingIcon = { Icon(Icons.Default.Search, null) },
                shape = MaterialTheme.shapes.large
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(verbs) { verbPair ->
                    UkrainianVerbCard(
                        verbPair = verbPair,
                        onClick = {
                            navController.navigate(
                                Screen.UkrainianVerbDetail.createRoute(verbPair.id)
                            )
                        }
                    )
                }
                item { Spacer(modifier = Modifier.height(80.dp)) }
            }
        }
    }
}

@Composable
fun UkrainianVerbCard(
    verbPair: UkrainianVerbPair,
    onClick: () -> Unit
) {
    GlassmorphicCard(onClick = onClick) {
        Column {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    // Imperfective
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = verbPair.imperfectiveCyrillic,
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        VerbTypeBadge(
                            type = "IMPF",
                            color = UkrainianBlue
                        )
                    }
                    Text(
                        text = verbPair.imperfectiveTranslit,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    // Perfective
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = verbPair.perfectiveCyrillic,
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        VerbTypeBadge(
                            type = "PERF",
                            color = GermanRed
                        )
                    }
                    Text(
                        text = verbPair.perfectiveTranslit,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    Text(
                        text = verbPair.english,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                    )
                    
                    if (verbPair.prefix != null) {
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Prefix: ${verbPair.prefix}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                        )
                    }
                }
                Icon(
                    Icons.Default.ChevronRight,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                )
            }
        }
    }
}
