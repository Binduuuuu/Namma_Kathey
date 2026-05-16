package com.nammakathey.app.model

import androidx.compose.ui.graphics.Color

enum class AppLanguage { English, Kannada }

enum class AgeGroup(val label: String, val quizChoices: Int) {
    SixToEight("6-8", 3),
    NineToEleven("9-11", 4),
    TwelveToFourteen("12-14", 4),
    SixToFourteen("6-14", 4)
}

data class District(
    val id: String,
    val name: String,
    val kannadaName: String,
    val color: Color,
    val x: Float,
    val y: Float
)

data class QuizQuestion(
    val question: String,
    val kannadaQuestion: String,
    val options: List<String>,
    val kannadaOptions: List<String>,
    val answerIndex: Int,
    val explanation: String,
    val kannadaExplanation: String
)

data class Hero(
    val id: String,
    val districtId: String,
    val name: String,
    val kannadaName: String,
    val imageUrl: String,
    val tagline: String,
    val kannadaTagline: String,
    val birth: String,
    val death: String?,
    val birthplace: String,
    val achievements: List<String>,
    val contributions: List<String>,
    val awards: List<String>,
    val story: String,
    val kannadaStory: String,
    val quiz: List<QuizQuestion>
)

data class UserProgress(
    val storiesCompleted: Int = 0,
    val quizScore: Int = 0,
    val xp: Int = 0,
    val streak: Int = 5,
    val badges: Set<String> = emptySet()
)

data class UserAccount(
    val username: String = "Young Explorer",
    val email: String = "",
    val ageCategory: String = "6-14",
    val preferredLanguage: AppLanguage = AppLanguage.English,
    val profileImageUri: String? = null
)
