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
import com.kreggscode.german_ukrainianverbs.viewmodel.UkrainianVerbDetailViewModel
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UkrainianVerbDetailScreen(
    verbId: Int,
    navController: NavController,
    viewModel: UkrainianVerbDetailViewModel = hiltViewModel()
) {
    val verbPair by viewModel.verbPair.collectAsState()
    val aiExplanation by viewModel.aiExplanation.collectAsState()
    val isLoadingAI by viewModel.isLoadingAI.collectAsState()
    
    val context = LocalContext.current
    val tts = remember {
        TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                it.language = Locale("uk", "UA")
            }
        }
    }
    
    DisposableEffect(Unit) {
        viewModel.loadVerbPair(verbId)
        onDispose {
            tts.shutdown()
        }
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Ukrainian Verb Pair") },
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
        verbPair?.let { vp ->
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item { Spacer(modifier = Modifier.height(8.dp)) }
                
                // Verb pair header
                item {
                    GlassmorphicCard {
                        Column {
                            // Imperfective
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Text(
                                            text = vp.imperfectiveCyrillic,
                                            style = MaterialTheme.typography.headlineMedium,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        VerbTypeBadge(type = "IMPERFECTIVE", color = UkrainianBlue)
                                    }
                                    Text(
                                        text = vp.imperfectiveTranslit,
                                        style = MaterialTheme.typography.bodyLarge,
                                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                                    )
                                }
                                IconButton(onClick = {
                                    tts.speak(vp.imperfectiveCyrillic, TextToSpeech.QUEUE_FLUSH, null, null)
                                }) {
                                    Icon(Icons.Default.VolumeUp, "Speak", tint = UkrainianBlue)
                                }
                            }
                            
                            Spacer(modifier = Modifier.height(12.dp))
                            Divider()
                            Spacer(modifier = Modifier.height(12.dp))
                            
                            // Perfective
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Text(
                                            text = vp.perfectiveCyrillic,
                                            style = MaterialTheme.typography.headlineMedium,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        VerbTypeBadge(type = "PERFECTIVE", color = GermanRed)
                                    }
                                    Text(
                                        text = vp.perfectiveTranslit,
                                        style = MaterialTheme.typography.bodyLarge,
                                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                                    )
                                }
                                IconButton(onClick = {
                                    tts.speak(vp.perfectiveCyrillic, TextToSpeech.QUEUE_FLUSH, null, null)
                                }) {
                                    Icon(Icons.Default.VolumeUp, "Speak", tint = GermanRed)
                                }
                            }
                            
                            Spacer(modifier = Modifier.height(12.dp))
                            
                            Text(
                                text = vp.english,
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                            )
                            
                            if (vp.prefix != null) {
                                Spacer(modifier = Modifier.height(8.dp))
                                VerbTypeBadge(
                                    type = "Prefix: ${vp.prefix}",
                                    color = Purple
                                )
                            }
                        }
                    }
                }
                
                // Ask AI button
                item {
                    AnimatedGradientButton(
                        text = if (isLoadingAI) "Loading..." else "🤖 Ask AI to Explain Aspects",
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
                
                // Present (Imperfective ONLY)
                item {
                    PremiumCard(gradient = listOf(UkrainianBlue, Teal)) {
                        Text(
                            text = "Present (Imperfective ONLY)",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "⚠️ Perfective verbs have NO present tense!",
                            style = MaterialTheme.typography.bodySmall,
                            color = GermanRed
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        
                        UkrainianConjugationRow("я", vp.impfPresentYa, tts)
                        UkrainianConjugationRow("ти", vp.impfPresentTy, tts)
                        UkrainianConjugationRow("він/вона/воно", vp.impfPresentVin, tts)
                        UkrainianConjugationRow("ми", vp.impfPresentMy, tts)
                        UkrainianConjugationRow("ви", vp.impfPresentVy, tts)
                        UkrainianConjugationRow("вони", vp.impfPresentVony, tts)
                    }
                }
                
                // Past (Both aspects with gender)
                item {
                    GlassmorphicCard {
                        Text(
                            text = "Past Tense (Both Aspects)",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        
                        Text(
                            text = "Imperfective (ongoing/habitual)",
                            style = MaterialTheme.typography.titleSmall,
                            color = UkrainianBlue
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        UkrainianConjugationRow("він (masc)", vp.impfPastMasc, tts)
                        UkrainianConjugationRow("вона (fem)", vp.impfPastFem, tts)
                        UkrainianConjugationRow("воно (neut)", vp.impfPastNeut, tts)
                        UkrainianConjugationRow("вони (plural)", vp.impfPastPlural, tts)
                        
                        Spacer(modifier = Modifier.height(12.dp))
                        Divider()
                        Spacer(modifier = Modifier.height(12.dp))
                        
                        Text(
                            text = "Perfective (completed)",
                            style = MaterialTheme.typography.titleSmall,
                            color = GermanRed
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        UkrainianConjugationRow("він (masc)", vp.perfPastMasc, tts)
                        UkrainianConjugationRow("вона (fem)", vp.perfPastFem, tts)
                        UkrainianConjugationRow("воно (neut)", vp.perfPastNeut, tts)
                        UkrainianConjugationRow("вони (plural)", vp.perfPastPlural, tts)
                    }
                }
                
                // Future
                item {
                    GlassmorphicCard {
                        Text(
                            text = "Future Tense",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        
                        Text(
                            text = "Perfective (Simple Future)",
                            style = MaterialTheme.typography.titleSmall,
                            color = GermanRed
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        UkrainianConjugationRow("я", vp.perfFutureYa, tts)
                        UkrainianConjugationRow("ти", vp.perfFutureTy, tts)
                        UkrainianConjugationRow("він/вона/воно", vp.perfFutureVin, tts)
                        
                        Spacer(modifier = Modifier.height(12.dp))
                        Divider()
                        Spacer(modifier = Modifier.height(12.dp))
                        
                        Text(
                            text = "Imperfective (Compound: буду + infinitive)",
                            style = MaterialTheme.typography.titleSmall,
                            color = UkrainianBlue
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        UkrainianConjugationRow("я", vp.impfFutureYa, tts)
                        UkrainianConjugationRow("ти", vp.impfFutureTy, tts)
                        UkrainianConjugationRow("він/вона/воно", vp.impfFutureVin, tts)
                    }
                }
                
                item { Spacer(modifier = Modifier.height(16.dp)) }
            }
        }
    }
}

@Composable
fun UkrainianConjugationRow(
    pronoun: String,
    form: String,
    tts: TextToSpeech
) {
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
