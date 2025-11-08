package com.kreggscode.german_ukrainianverbs.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "german_verbs")
data class GermanVerb(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val infinitive: String,
    val english: String,
    val type: VerbType,
    val prefix: String?,
    val stem: String,
    val isIrregular: Boolean = false,
    val frequencyRank: Int,
    
    // Present tense
    val presentIch: String,
    val presentDu: String,
    val presentEr: String,
    val presentWir: String,
    val presentIhr: String,
    val presentSie: String,
    
    // Past (Präteritum)
    val prateritumIch: String,
    val prateritumDu: String,
    val prateritumEr: String,
    val prateritumWir: String,
    val prateritumIhr: String,
    val prateritumSie: String,
    
    // Perfect
    val perfectAuxiliary: String, // haben or sein
    val pastParticiple: String,
    
    // Future
    val futureInfinitive: String,
    
    // Example sentences
    val examplePresent: String,
    val examplePast: String,
    val examplePerfect: String
)

enum class VerbType {
    SEPARABLE,      // Trennbare Verben (aufstehen)
    INSEPARABLE,    // Untrennbare Verben (verstehen)
    REGULAR,        // Regular verbs
    MODAL,          // Modal verbs (können, müssen)
    REFLEXIVE       // Reflexive verbs (sich freuen)
}

data class GermanVerbConjugation(
    val tense: String,
    val ich: String,
    val du: String,
    val erSieEs: String,
    val wir: String,
    val ihr: String,
    val sieSie: String
)
