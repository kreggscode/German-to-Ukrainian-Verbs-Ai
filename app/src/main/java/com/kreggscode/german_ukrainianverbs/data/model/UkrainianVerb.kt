package com.kreggscode.german_ukrainianverbs.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "ukrainian_verbs")
data class UkrainianVerbPair(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    
    // Imperfective verb
    val imperfectiveCyrillic: String,
    val imperfectiveTranslit: String,
    
    // Perfective verb
    val perfectiveCyrillic: String,
    val perfectiveTranslit: String,
    
    val english: String,
    val prefix: String?,
    val frequencyRank: Int,
    
    // Imperfective Present (only imperfective has present!)
    val impfPresentYa: String,
    val impfPresentTy: String,
    val impfPresentVin: String,
    val impfPresentMy: String,
    val impfPresentVy: String,
    val impfPresentVony: String,
    
    // Past tense (both aspects)
    val impfPastMasc: String,
    val impfPastFem: String,
    val impfPastNeut: String,
    val impfPastPlural: String,
    
    val perfPastMasc: String,
    val perfPastFem: String,
    val perfPastNeut: String,
    val perfPastPlural: String,
    
    // Future (perfective = simple, imperfective = compound)
    val perfFutureYa: String,
    val perfFutureTy: String,
    val perfFutureVin: String,
    val perfFutureMy: String,
    val perfFutureVy: String,
    val perfFutureVony: String,
    
    val impfFutureYa: String, // буду + infinitive
    val impfFutureTy: String,
    val impfFutureVin: String,
    val impfFutureMy: String,
    val impfFutureVy: String,
    val impfFutureVony: String,
    
    // Examples
    val exampleImperfective: String,
    val examplePerfective: String,
    val exampleImperfectiveEng: String,
    val examplePerfectiveEng: String
)

enum class VerbAspect {
    IMPERFECTIVE,   // Недоконаний - has present tense
    PERFECTIVE      // Доконаний - NO present tense
}

data class UkrainianConjugation(
    val aspect: VerbAspect,
    val tense: String,
    val ya: String,
    val ty: String,
    val vinVonaVono: String,
    val my: String,
    val vy: String,
    val vony: String
)

data class UkrainianPastConjugation(
    val aspect: VerbAspect,
    val masculine: String,
    val feminine: String,
    val neuter: String,
    val plural: String
)
