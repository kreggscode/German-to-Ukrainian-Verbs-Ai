package com.kreggscode.german_ukrainianverbs.ui.screens

import android.speech.tts.TextToSpeech
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.kreggscode.german_ukrainianverbs.ui.components.*
import com.kreggscode.german_ukrainianverbs.ui.theme.*
import com.kreggscode.german_ukrainianverbs.viewmodel.GermanVerbDetailViewModel
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GermanVerbDetailScreen(
    verbId: Int,
    navController: NavController,
    viewModel: GermanVerbDetailViewModel = hiltViewModel()
) {
    val verb by viewModel.verb.collectAsState()
    val aiExplanation by viewModel.aiExplanation.collectAsState()
    val isLoadingAI by viewModel.isLoadingAI.collectAsState()
    
    val context = LocalContext.current
    val tts = remember {
        TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                it.language = Locale("de", "DE")
            }
        }
    }
    
    DisposableEffect(Unit) {
        viewModel.loadVerb(verbId)
        onDispose {
            tts.shutdown()
        }
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("German Verb") },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(Icons.Default.ArrowBack, "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background.copy(alpha = 0.95f)
                )
            )
        }
    ) { padding ->
        verb?.let { v ->
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item { Spacer(modifier = Modifier.height(8.dp)) }
                
                // Verb header
                item {
                    GlassmorphicCard {
                        Column {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = v.infinitive,
                                        style = MaterialTheme.typography.displaySmall,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = v.english,
                                        style = MaterialTheme.typography.titleLarge,
                                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                                    )
                                }
                                IconButton(onClick = {
                                    tts.speak(v.infinitive, TextToSpeech.QUEUE_FLUSH, null, null)
                                }) {
                                    Icon(Icons.Default.VolumeUp, "Speak", tint = Indigo)
                                }
                            }
                            
                            Spacer(modifier = Modifier.height(12.dp))
                            
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                VerbTypeBadge(
                                    type = v.type.name,
                                    color = when (v.type.name) {
                                        "SEPARABLE" -> UkrainianBlue
                                        "INSEPARABLE" -> GermanRed
                                        else -> Indigo
                                    }
                                )
                                if (v.prefix != null) {
                                    VerbTypeBadge(
                                        type = "Prefix: ${v.prefix}",
                                        color = Purple
                                    )
                                }
                            }
                        }
                    }
                }
                
                // Ask AI button
                item {
                    AnimatedGradientButton(
                        text = if (isLoadingAI) "Loading..." else "🤖 Ask AI to Explain",
                        onClick = { viewModel.explainWithAI() },
                        modifier = Modifier.fillMaxWidth(),
                        enabled = !isLoadingAI
                    )
                }
                
                // AI Explanation
                if (aiExplanation.isNotEmpty()) {
                    item {
                        PremiumCard(gradient = listOf(Teal, Indigo)) {
                            Text(
                                text = "AI Explanation",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = aiExplanation,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f)
                            )
                        }
                    }
                }
                
                // Present tense
                item {
                    ConjugationCard(
                        title = "Present (Präsens)",
                        conjugations = listOf(
                            "ich" to v.presentIch,
                            "du" to v.presentDu,
                            "er/sie/es" to v.presentEr,
                            "wir" to v.presentWir,
                            "ihr" to v.presentIhr,
                            "sie/Sie" to v.presentSie
                        ),
                        tts = tts
                    )
                }
                
                // Past tense
                item {
                    ConjugationCard(
                        title = "Past (Präteritum)",
                        conjugations = listOf(
                            "ich" to v.prateritumIch,
                            "du" to v.prateritumDu,
                            "er/sie/es" to v.prateritumEr,
                            "wir" to v.prateritumWir,
                            "ihr" to v.prateritumIhr,
                            "sie/Sie" to v.prateritumSie
                        ),
                        tts = tts
                    )
                }
                
                // Perfect
                item {
                    GlassmorphicCard {
                        Text(
                            text = "Perfect (Perfekt)",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "${v.perfectAuxiliary} + ${v.pastParticiple}",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = v.examplePerfect,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                        )
                    }
                }
                
                item { Spacer(modifier = Modifier.height(16.dp)) }
            }
        }
    }
}

@Composable
fun ConjugationCard(
    title: String,
    conjugations: List<Pair<String, String>>,
    tts: TextToSpeech
) {
    GlassmorphicCard {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
        Spacer(modifier = Modifier.height(12.dp))
        conjugations.forEach { (pronoun, form) ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "$pronoun $form",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                IconButton(
                    onClick = {
                        tts.speak(form, TextToSpeech.QUEUE_FLUSH, null, null)
                    },
                    modifier = Modifier.size(32.dp)
                ) {
                    Icon(
                        Icons.Default.VolumeUp,
                        contentDescription = "Speak",
                        modifier = Modifier.size(20.dp),
                        tint = Indigo
                    )
                }
            }
        }
    }
}
