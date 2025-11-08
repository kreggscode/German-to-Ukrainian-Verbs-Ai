package com.kreggscode.german_ukrainianverbs.data.repository

import com.kreggscode.german_ukrainianverbs.data.local.GermanVerbDao
import com.kreggscode.german_ukrainianverbs.data.local.UkrainianVerbDao
import com.kreggscode.german_ukrainianverbs.data.model.GermanVerb
import com.kreggscode.german_ukrainianverbs.data.model.UkrainianVerbPair
import com.kreggscode.german_ukrainianverbs.data.model.VerbType
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class VerbRepository @Inject constructor(
    private val germanVerbDao: GermanVerbDao,
    private val ukrainianVerbDao: UkrainianVerbDao
) {
    // German verbs
    fun getAllGermanVerbs(): Flow<List<GermanVerb>> = germanVerbDao.getAllVerbs()
    
    fun getGermanVerbsByType(type: VerbType): Flow<List<GermanVerb>> = 
        germanVerbDao.getVerbsByType(type)
    
    suspend fun getGermanVerbById(id: Int): GermanVerb? = 
        germanVerbDao.getVerbById(id)
    
    fun searchGermanVerbs(query: String): Flow<List<GermanVerb>> = 
        germanVerbDao.searchVerbs(query)
    
    suspend fun insertGermanVerbs(verbs: List<GermanVerb>) = 
        germanVerbDao.insertVerbs(verbs)
    
    // Ukrainian verbs
    fun getAllUkrainianVerbs(): Flow<List<UkrainianVerbPair>> = 
        ukrainianVerbDao.getAllVerbPairs()
    
    suspend fun getUkrainianVerbById(id: Int): UkrainianVerbPair? = 
        ukrainianVerbDao.getVerbPairById(id)
    
    fun searchUkrainianVerbs(query: String): Flow<List<UkrainianVerbPair>> = 
        ukrainianVerbDao.searchVerbPairs(query)
    
    suspend fun insertUkrainianVerbs(verbPairs: List<UkrainianVerbPair>) = 
        ukrainianVerbDao.insertVerbPairs(verbPairs)
    
    // Initialize with sample data
    suspend fun initializeSampleData() {
        insertGermanVerbs(getSampleGermanVerbs())
        insertUkrainianVerbs(getSampleUkrainianVerbs())
    }
    
    private fun getSampleGermanVerbs(): List<GermanVerb> = listOf(
        GermanVerb(
            infinitive = "aufstehen",
            english = "to get up, to stand up",
            type = VerbType.SEPARABLE,
            prefix = "auf-",
            stem = "stehen",
            frequencyRank = 1,
            presentIch = "stehe auf",
            presentDu = "stehst auf",
            presentEr = "steht auf",
            presentWir = "stehen auf",
            presentIhr = "steht auf",
            presentSie = "stehen auf",
            prateritumIch = "stand auf",
            prateritumDu = "standst auf",
            prateritumEr = "stand auf",
            prateritumWir = "standen auf",
            prateritumIhr = "standet auf",
            prateritumSie = "standen auf",
            perfectAuxiliary = "sein",
            pastParticiple = "aufgestanden",
            futureInfinitive = "aufstehen",
            examplePresent = "Ich stehe jeden Tag um 7 Uhr auf.",
            examplePast = "Gestern stand ich früh auf.",
            examplePerfect = "Ich bin heute früh aufgestanden."
        ),
        GermanVerb(
            infinitive = "verstehen",
            english = "to understand",
            type = VerbType.INSEPARABLE,
            prefix = "ver-",
            stem = "stehen",
            frequencyRank = 2,
            presentIch = "verstehe",
            presentDu = "verstehst",
            presentEr = "versteht",
            presentWir = "verstehen",
            presentIhr = "versteht",
            presentSie = "verstehen",
            prateritumIch = "verstand",
            prateritumDu = "verstandst",
            prateritumEr = "verstand",
            prateritumWir = "verstanden",
            prateritumIhr = "verstandet",
            prateritumSie = "verstanden",
            perfectAuxiliary = "haben",
            pastParticiple = "verstanden",
            futureInfinitive = "verstehen",
            examplePresent = "Ich verstehe Deutsch.",
            examplePast = "Ich verstand die Frage nicht.",
            examplePerfect = "Ich habe alles verstanden."
        ),
        GermanVerb(
            infinitive = "ankommen",
            english = "to arrive",
            type = VerbType.SEPARABLE,
            prefix = "an-",
            stem = "kommen",
            frequencyRank = 3,
            presentIch = "komme an",
            presentDu = "kommst an",
            presentEr = "kommt an",
            presentWir = "kommen an",
            presentIhr = "kommt an",
            presentSie = "kommen an",
            prateritumIch = "kam an",
            prateritumDu = "kamst an",
            prateritumEr = "kam an",
            prateritumWir = "kamen an",
            prateritumIhr = "kamt an",
            prateritumSie = "kamen an",
            perfectAuxiliary = "sein",
            pastParticiple = "angekommen",
            futureInfinitive = "ankommen",
            examplePresent = "Der Zug kommt um 10 Uhr an.",
            examplePast = "Wir kamen gestern an.",
            examplePerfect = "Ich bin gerade angekommen."
        ),
        GermanVerb(
            infinitive = "essen",
            english = "to eat",
            type = VerbType.REGULAR,
            prefix = null,
            stem = "essen",
            isIrregular = true,
            frequencyRank = 4,
            presentIch = "esse",
            presentDu = "isst",
            presentEr = "isst",
            presentWir = "essen",
            presentIhr = "esst",
            presentSie = "essen",
            prateritumIch = "aß",
            prateritumDu = "aßt",
            prateritumEr = "aß",
            prateritumWir = "aßen",
            prateritumIhr = "aßt",
            prateritumSie = "aßen",
            perfectAuxiliary = "haben",
            pastParticiple = "gegessen",
            futureInfinitive = "essen",
            examplePresent = "Ich esse gern Pizza.",
            examplePast = "Wir aßen zusammen.",
            examplePerfect = "Ich habe schon gegessen."
        ),
        GermanVerb(
            infinitive = "können",
            english = "can, to be able to",
            type = VerbType.MODAL,
            prefix = null,
            stem = "können",
            isIrregular = true,
            frequencyRank = 5,
            presentIch = "kann",
            presentDu = "kannst",
            presentEr = "kann",
            presentWir = "können",
            presentIhr = "könnt",
            presentSie = "können",
            prateritumIch = "konnte",
            prateritumDu = "konntest",
            prateritumEr = "konnte",
            prateritumWir = "konnten",
            prateritumIhr = "konntet",
            prateritumSie = "konnten",
            perfectAuxiliary = "haben",
            pastParticiple = "gekonnt",
            futureInfinitive = "können",
            examplePresent = "Ich kann Deutsch sprechen.",
            examplePast = "Ich konnte nicht kommen.",
            examplePerfect = "Ich habe das gekonnt."
        )
    )
    
    private fun getSampleUkrainianVerbs(): List<UkrainianVerbPair> = listOf(
        UkrainianVerbPair(
            imperfectiveCyrillic = "писати",
            imperfectiveTranslit = "pysaty",
            perfectiveCyrillic = "написати",
            perfectiveTranslit = "napysaty",
            english = "to write / to write (completely)",
            prefix = "на-",
            frequencyRank = 1,
            impfPresentYa = "пишу",
            impfPresentTy = "пишеш",
            impfPresentVin = "пише",
            impfPresentMy = "пишемо",
            impfPresentVy = "пишете",
            impfPresentVony = "пишуть",
            impfPastMasc = "писав",
            impfPastFem = "писала",
            impfPastNeut = "писало",
            impfPastPlural = "писали",
            perfPastMasc = "написав",
            perfPastFem = "написала",
            perfPastNeut = "написало",
            perfPastPlural = "написали",
            perfFutureYa = "напишу",
            perfFutureTy = "напишеш",
            perfFutureVin = "напише",
            perfFutureMy = "напишемо",
            perfFutureVy = "напишете",
            perfFutureVony = "напишуть",
            impfFutureYa = "буду писати",
            impfFutureTy = "будеш писати",
            impfFutureVin = "буде писати",
            impfFutureMy = "будемо писати",
            impfFutureVy = "будете писати",
            impfFutureVony = "будуть писати",
            exampleImperfective = "Я пишу листа щодня.",
            examplePerfective = "Я напишу листа завтра.",
            exampleImperfectiveEng = "I write letters every day.",
            examplePerfectiveEng = "I will write the letter tomorrow."
        ),
        UkrainianVerbPair(
            imperfectiveCyrillic = "читати",
            imperfectiveTranslit = "chytaty",
            perfectiveCyrillic = "прочитати",
            perfectiveTranslit = "prochytaty",
            english = "to read / to read (completely)",
            prefix = "про-",
            frequencyRank = 2,
            impfPresentYa = "читаю",
            impfPresentTy = "читаєш",
            impfPresentVin = "читає",
            impfPresentMy = "читаємо",
            impfPresentVy = "читаєте",
            impfPresentVony = "читають",
            impfPastMasc = "читав",
            impfPastFem = "читала",
            impfPastNeut = "читало",
            impfPastPlural = "читали",
            perfPastMasc = "прочитав",
            perfPastFem = "прочитала",
            perfPastNeut = "прочитало",
            perfPastPlural = "прочитали",
            perfFutureYa = "прочитаю",
            perfFutureTy = "прочитаєш",
            perfFutureVin = "прочитає",
            perfFutureMy = "прочитаємо",
            perfFutureVy = "прочитаєте",
            perfFutureVony = "прочитають",
            impfFutureYa = "буду читати",
            impfFutureTy = "будеш читати",
            impfFutureVin = "буде читати",
            impfFutureMy = "будемо читати",
            impfFutureVy = "будете читати",
            impfFutureVony = "будуть читати",
            exampleImperfective = "Я читаю книгу зараз.",
            examplePerfective = "Я прочитаю книгу завтра.",
            exampleImperfectiveEng = "I am reading a book now.",
            examplePerfectiveEng = "I will read the book tomorrow."
        ),
        UkrainianVerbPair(
            imperfectiveCyrillic = "робити",
            imperfectiveTranslit = "robyty",
            perfectiveCyrillic = "зробити",
            perfectiveTranslit = "zrobyty",
            english = "to do / to do (and finish)",
            prefix = "з-",
            frequencyRank = 3,
            impfPresentYa = "роблю",
            impfPresentTy = "робиш",
            impfPresentVin = "робить",
            impfPresentMy = "робимо",
            impfPresentVy = "робите",
            impfPresentVony = "роблять",
            impfPastMasc = "робив",
            impfPastFem = "робила",
            impfPastNeut = "робило",
            impfPastPlural = "робили",
            perfPastMasc = "зробив",
            perfPastFem = "зробила",
            perfPastNeut = "зробило",
            perfPastPlural = "зробили",
            perfFutureYa = "зроблю",
            perfFutureTy = "зробиш",
            perfFutureVin = "зробить",
            perfFutureMy = "зробимо",
            perfFutureVy = "зробите",
            perfFutureVony = "зроблять",
            impfFutureYa = "буду робити",
            impfFutureTy = "будеш робити",
            impfFutureVin = "буде робити",
            impfFutureMy = "будемо робити",
            impfFutureVy = "будете робити",
            impfFutureVony = "будуть робити",
            exampleImperfective = "Я роблю домашнє завдання.",
            examplePerfective = "Я зроблю це сьогодні.",
            exampleImperfectiveEng = "I am doing homework.",
            examplePerfectiveEng = "I will do it today."
        )
    )
}
