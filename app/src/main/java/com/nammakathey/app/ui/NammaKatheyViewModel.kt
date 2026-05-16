package com.nammakathey.app.ui
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.nammakathey.app.data.HeroRepository
import com.nammakathey.app.data.LearnerPreferences
import com.nammakathey.app.data.PreferencesRepository
import com.nammakathey.app.data.UserRepository
import com.nammakathey.app.model.AgeGroup
import com.nammakathey.app.model.AppLanguage
import com.nammakathey.app.model.District
import com.nammakathey.app.model.Hero
import com.nammakathey.app.model.UserProgress
import com.nammakathey.app.model.UserAccount
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class AppUiState(
    val preferences: LearnerPreferences = LearnerPreferences(),
    val progress: UserProgress = UserProgress(),
    val selectedDistrictId: String? = null,
    val selectedHeroId: String? = null,
    val search: String = "",
    val quizAnswers: Map<Int, Int> = emptyMap(),
    val rewardClaimed: Boolean = false,
    val currentUser: UserAccount? = null,
    val authMessage: String? = null
)

class NammaKatheyViewModel(
    private val heroRepository: HeroRepository,
    private val preferencesRepository: PreferencesRepository,
    private val userRepository: UserRepository
) : ViewModel() {
    private val localState = MutableStateFlow(AppUiState())

    val uiState: StateFlow<AppUiState> = combine(
        localState,
        preferencesRepository.preferences,
        heroRepository.observeProgress(),
        userRepository.currentUser
    ) { local, prefs, progress, user ->
        local.copy(preferences = prefs, progress = progress, currentUser = user)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), AppUiState())

    val districts: List<District> = heroRepository.districts

    fun setLanguage(language: AppLanguage) = viewModelScope.launch {
        preferencesRepository.setLanguage(language)
    }

    fun setAgeGroup(ageGroup: AgeGroup) = viewModelScope.launch {
        preferencesRepository.setAgeGroup(ageGroup)
    }

    fun signUp(
        username: String,
        email: String,
        password: String,
        confirmPassword: String,
        ageCategory: String,
        language: AppLanguage,
        onSuccess: () -> Unit
    ) = viewModelScope.launch {
        if (password != confirmPassword) {
            localState.value = localState.value.copy(authMessage = "Passwords do not match")
            return@launch
        }
        if (userRepository.signUp(username, email, password, ageCategory, language)) {
            preferencesRepository.setLanguage(language)
            localState.value = localState.value.copy(authMessage = null)
            onSuccess()
        } else {
            localState.value = localState.value.copy(authMessage = "Please fill all fields")
        }
    }

    fun login(login: String, password: String, remember: Boolean, onSuccess: () -> Unit) = viewModelScope.launch {
        if (userRepository.login(login, password)) {
            localState.value = localState.value.copy(authMessage = null)
            onSuccess()
        } else {
            localState.value = localState.value.copy(authMessage = "Invalid username/email or password")
        }
    }

    fun updateProfileImage(uri: String?) = viewModelScope.launch {
        val email = uiState.value.currentUser?.email ?: return@launch
        userRepository.updateProfileImage(email, uri)
    }

    fun selectDistrict(id: String) {
        localState.value = localState.value.copy(selectedDistrictId = id, search = "")
    }

    fun selectHero(id: String) {
        localState.value = localState.value.copy(selectedHeroId = id, quizAnswers = emptyMap(), rewardClaimed = false)
    }

    fun setSearch(query: String) {
        localState.value = localState.value.copy(search = query)
    }

    fun answerQuestion(index: Int, answer: Int) {
        localState.value = localState.value.copy(quizAnswers = localState.value.quizAnswers + (index to answer))
    }

    fun currentDistrict(): District? = uiState.value.selectedDistrictId?.let { heroRepository.districtById(it) }
    fun currentHero(): Hero? = uiState.value.selectedHeroId?.let { heroRepository.heroById(it) }

    fun heroesForCurrentDistrict(): List<Hero> {
        val selected = uiState.value.selectedDistrictId ?: return heroRepository.heroes.take(10)
        val query = uiState.value.search.trim()
        return heroRepository.heroesForDistrict(selected)
            .filter { query.isBlank() || it.name.contains(query, true) || it.kannadaName.contains(query, true) }
    }

    fun scoreCurrentQuiz(): Int {
        val hero = currentHero() ?: return 0
        return hero.quiz.indices.count { uiState.value.quizAnswers[it] == hero.quiz[it].answerIndex }
    }

    fun claimReward() = viewModelScope.launch {
        val hero = currentHero() ?: return@launch
        val score = scoreCurrentQuiz()
        val badge = when {
            score == hero.quiz.size -> "History Hero"
            uiState.value.preferences.language == AppLanguage.Kannada -> "Kannada Champion"
            else -> "Amazing Explorer"
        }
        heroRepository.completeHero(hero.id, score, badge)
        localState.value = localState.value.copy(rewardClaimed = true)
    }
}

class NammaKatheyViewModelFactory(
    private val heroRepository: HeroRepository,
    private val preferencesRepository: PreferencesRepository,
    private val userRepository: UserRepository
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return NammaKatheyViewModel(heroRepository, preferencesRepository, userRepository) as T
    }
}
