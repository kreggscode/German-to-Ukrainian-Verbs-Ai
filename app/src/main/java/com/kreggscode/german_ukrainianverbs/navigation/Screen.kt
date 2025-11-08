package com.kreggscode.german_ukrainianverbs.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object GermanVerbs : Screen("german_verbs")
    object GermanVerbDetail : Screen("german_verb_detail/{verbId}") {
        fun createRoute(verbId: Int) = "german_verb_detail/$verbId"
    }
    object UkrainianVerbs : Screen("ukrainian_verbs")
    object UkrainianVerbDetail : Screen("ukrainian_verb_detail/{verbId}") {
        fun createRoute(verbId: Int) = "ukrainian_verb_detail/$verbId"
    }
    object Scanner : Screen("scanner")
    object Chat : Screen("chat")
}
