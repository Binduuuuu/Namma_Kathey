package com.nammakathey.app.ui

import android.speech.tts.TextToSpeech
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Celebration
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Login
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.material.icons.filled.QuestionAnswer
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Stars
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import com.nammakathey.app.model.AgeGroup
import com.nammakathey.app.model.AppLanguage
import com.nammakathey.app.model.District
import com.nammakathey.app.model.Hero
import com.nammakathey.app.R
import com.nammakathey.app.ui.theme.Coral
import com.nammakathey.app.ui.theme.Cream
import com.nammakathey.app.ui.theme.DeepTeal
import com.nammakathey.app.ui.theme.Ink
import com.nammakathey.app.ui.theme.Mint
import com.nammakathey.app.ui.theme.Sky
import com.nammakathey.app.ui.theme.Sunshine
import java.util.Locale
import kotlin.math.roundToInt

private object Routes {
    const val Onboarding = "onboarding"
    const val Login = "login"
    const val Signup = "signup"
    const val Home = "home"
    const val Heroes = "heroes"
    const val Story = "story"
    const val Quiz = "quiz"
    const val Profile = "profile"
}

@Composable
fun NammaKatheyApp(viewModel: NammaKatheyViewModel) {
    val navController = rememberNavController()
    val uiState by viewModel.uiState.collectAsState()
    val backStack by navController.currentBackStackEntryAsState()
    val route = backStack?.destination?.route
    val showNav = route !in listOf(Routes.Onboarding, Routes.Login, Routes.Signup)

    Scaffold(
        bottomBar = {
            if (showNav) {
                KidsBottomNavigation(route.orEmpty(), navController)
            }
        },
        containerColor = Cream
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = Routes.Onboarding,
            modifier = Modifier.padding(padding)
        ) {
            composable(Routes.Onboarding) {
                OnboardingScreen(
                    language = uiState.preferences.language,
                    ageGroup = uiState.preferences.ageGroup,
                    onLanguage = viewModel::setLanguage,
                    onAge = viewModel::setAgeGroup,
                    onLogin = { navController.navigate(Routes.Login) },
                    onSignup = { navController.navigate(Routes.Signup) }
                )
            }
            composable(Routes.Login) {
                LoginScreen(
                    language = uiState.preferences.language,
                    message = uiState.authMessage,
                    onLanguage = viewModel::setLanguage,
                    onLogin = { login, password, remember ->
                        viewModel.login(login, password, remember) {
                            navController.navigate(Routes.Home) {
                                popUpTo(Routes.Onboarding) { inclusive = true }
                            }
                        }
                    },
                    onSignup = { navController.navigate(Routes.Signup) }
                )
            }
            composable(Routes.Signup) {
                SignupScreen(
                    language = uiState.preferences.language,
                    message = uiState.authMessage,
                    onLanguage = viewModel::setLanguage,
                    onSignup = { username, email, password, confirm, age, preferred ->
                        viewModel.signUp(username, email, password, confirm, age, preferred) {
                            navController.navigate(Routes.Home) {
                                popUpTo(Routes.Onboarding) { inclusive = true }
                            }
                        }
                    },
                    onLogin = { navController.navigate(Routes.Login) }
                )
            }
            composable(Routes.Home) {
                HomeMapScreen(
                    districts = viewModel.districts,
                    language = uiState.preferences.language,
                    search = uiState.search,
                    onSearch = viewModel::setSearch,
                    onDistrict = {
                        viewModel.selectDistrict(it)
                        navController.navigate(Routes.Heroes)
                    }
                )
            }
            composable(Routes.Heroes) {
                HeroesListScreen(
                    district = viewModel.currentDistrict(),
                    heroes = viewModel.heroesForCurrentDistrict(),
                    language = uiState.preferences.language,
                    search = uiState.search,
                    onSearch = viewModel::setSearch,
                    onHero = {
                        viewModel.selectHero(it)
                        navController.navigate(Routes.Story)
                    }
                )
            }
            composable(Routes.Story) {
                StoryScreen(
                    hero = viewModel.currentHero(),
                    language = uiState.preferences.language,
                    onLanguage = viewModel::setLanguage,
                    onQuiz = { navController.navigate(Routes.Quiz) }
                )
            }
            composable(Routes.Quiz) {
                QuizScreen(
                    hero = viewModel.currentHero(),
                    language = uiState.preferences.language,
                    answers = uiState.quizAnswers,
                    score = viewModel.scoreCurrentQuiz(),
                    rewardClaimed = uiState.rewardClaimed,
                    onAnswer = viewModel::answerQuestion,
                    onClaim = viewModel::claimReward
                )
            }
            composable(Routes.Profile) {
                ProfileScreen(
                    user = uiState.currentUser,
                    progress = uiState.progress,
                    ageGroup = uiState.preferences.ageGroup,
                    language = uiState.preferences.language,
                    onProfileImage = viewModel::updateProfileImage
                )
            }
        }
    }
}

@Composable
private fun KidsBottomNavigation(currentRoute: String, navController: NavHostController) {
    val items = listOf(
        Routes.Home to (Icons.Default.Home to "Home"),
        Routes.Heroes to (Icons.Default.Explore to "Heroes"),
        Routes.Story to (Icons.Default.MenuBook to "Story"),
        Routes.Quiz to (Icons.Default.QuestionAnswer to "Quiz"),
        Routes.Profile to (Icons.Default.Person to "Profile")
    )
    NavigationBar(
        containerColor = Color.White,
        tonalElevation = 10.dp,
        modifier = Modifier.clip(RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp))
    ) {
        items.forEach { (route, iconLabel) ->
            val selected = route == currentRoute
            NavigationBarItem(
                selected = selected,
                onClick = { navController.navigate(route) { launchSingleTop = true } },
                icon = {
                    Surface(
                        shape = CircleShape,
                        color = if (selected) Sky else Color.Transparent,
                        modifier = Modifier.size(if (selected) 54.dp else 42.dp)
                    ) {
                        Icon(
                            iconLabel.first,
                            iconLabel.second,
                            modifier = Modifier.padding(12.dp),
                            tint = if (selected) Color.White else Sky
                        )
                    }
                },
                label = null
            )
        }
    }
}

// Splash/onboarding screen with language and age personalization.
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun OnboardingScreen(
    language: AppLanguage,
    ageGroup: AgeGroup,
    onLanguage: (AppLanguage) -> Unit,
    onAge: (AgeGroup) -> Unit,
    onLogin: () -> Unit,
    onSignup: () -> Unit
) {
    val floating by rememberInfiniteTransition(label = "float").animateFloat(
        initialValue = -8f,
        targetValue = 8f,
        animationSpec = infiniteRepeatable(tween(1600), RepeatMode.Reverse),
        label = "mascotFloat"
    )
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(Color(0xFFEFFFF8), Color(0xFFE8F7FF), Cream)))
            .padding(24.dp)
    ) {
        DottedMagicBackground()
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(18.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            LanguageToggle(language, onLanguage)
            Spacer(Modifier.height(10.dp))
            BookLogo(Modifier.offset { IntOffset(0, floating.roundToInt()) })
            Text(
                "NAMMA-KATHEY",
                color = DeepTeal,
                fontSize = 34.sp,
                fontWeight = FontWeight.Black,
                fontStyle = FontStyle.Italic
            )
            Text(
                t("opening_quote", language),
                color = Ink.copy(.72f),
                fontSize = 19.sp,
                textAlign = TextAlign.Center
            )
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                listOf(AgeGroup.SixToFourteen).forEach { group ->
                    AssistChip(
                        onClick = { onAge(group) },
                        label = { Text(group.label, fontWeight = FontWeight.Bold) },
                        border = null,
                        colors = androidx.compose.material3.AssistChipDefaults.assistChipColors(
                            containerColor = if (ageGroup == group) Sunshine else Color.White
                        )
                    )
                }
            }
            Button(
                onClick = onLogin,
                shape = RoundedCornerShape(24.dp),
                contentPadding = PaddingValues(horizontal = 42.dp, vertical = 18.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(8.dp, RoundedCornerShape(24.dp))
            ) {
                Icon(Icons.Default.Login, null)
                Spacer(Modifier.width(8.dp))
                Text(t("login", language), fontSize = 21.sp, fontWeight = FontWeight.Black)
            }
            Button(
                onClick = onSignup,
                shape = RoundedCornerShape(24.dp),
                contentPadding = PaddingValues(horizontal = 42.dp, vertical = 18.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.PersonAdd, null)
                Spacer(Modifier.width(8.dp))
                Text(t("signup", language), fontSize = 21.sp, fontWeight = FontWeight.Black)
            }
            Text(
                t("interactive_history", language),
                color = Ink.copy(.55f),
                fontSize = 16.sp,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun LoginScreen(
    language: AppLanguage,
    message: String?,
    onLanguage: (AppLanguage) -> Unit,
    onLogin: (String, String, Boolean) -> Unit,
    onSignup: () -> Unit
) {
    var login by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var rememberMe by remember { mutableStateOf(true) }
    AuthShell(title = t("login_title", language), language = language, onLanguage = onLanguage) {
        OutlinedTextField(
            login,
            { login = it },
            leadingIcon = { Icon(Icons.Default.Person, null) },
            label = { Text(t("username_email", language)) },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp)
        )
        OutlinedTextField(
            password,
            { password = it },
            leadingIcon = { Icon(Icons.Default.Lock, null) },
            label = { Text(t("password", language)) },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp)
        )
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
            Checkbox(checked = rememberMe, onCheckedChange = { rememberMe = it })
            Text(t("remember_me", language), modifier = Modifier.weight(1f))
            Text(t("forgot_password", language), color = DeepTeal, fontWeight = FontWeight.Bold)
        }
        message?.let { Text(it, color = Coral, fontWeight = FontWeight.Bold) }
        Button(
            onClick = { onLogin(login, password, rememberMe) },
            shape = RoundedCornerShape(22.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(t("login", language), fontWeight = FontWeight.Black, fontSize = 18.sp)
        }
        Button(
            onClick = onSignup,
            shape = RoundedCornerShape(22.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(t("create_account", language), fontWeight = FontWeight.Black)
        }
    }
}

@Composable
private fun SignupScreen(
    language: AppLanguage,
    message: String?,
    onLanguage: (AppLanguage) -> Unit,
    onSignup: (String, String, String, String, String, AppLanguage) -> Unit,
    onLogin: () -> Unit
) {
    var username by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirm by remember { mutableStateOf("") }
    var preferred by remember { mutableStateOf(language) }
    AuthShell(title = t("signup_title", language), language = language, onLanguage = onLanguage) {
        OutlinedTextField(
            username,
            { username = it },
            leadingIcon = { Icon(Icons.Default.Person, null) },
            label = { Text(t("username", language)) },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp)
        )
        OutlinedTextField(
            email,
            { email = it },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp)
        )
        OutlinedTextField(
            password,
            { password = it },
            leadingIcon = { Icon(Icons.Default.Lock, null) },
            label = { Text(t("password", language)) },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp)
        )
        OutlinedTextField(
            confirm,
            { confirm = it },
            leadingIcon = { Icon(Icons.Default.Lock, null) },
            label = { Text(t("confirm_password", language)) },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp)
        )
        Text(t("age_category", language), fontWeight = FontWeight.Black, color = DeepTeal)
        AssistChip(
            onClick = {},
            label = { Text("6-14", fontWeight = FontWeight.Black) },
            border = null
        )
        Text(t("preferred_language", language), fontWeight = FontWeight.Black, color = DeepTeal)
        LanguageToggle(preferred) { preferred = it }
        message?.let { Text(it, color = Coral, fontWeight = FontWeight.Bold) }
        Button(
            onClick = { onSignup(username, email, password, confirm, "6-14", preferred) },
            shape = RoundedCornerShape(22.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(t("signup", language), fontWeight = FontWeight.Black, fontSize = 18.sp)
        }
        Button(
            onClick = onLogin,
            shape = RoundedCornerShape(22.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(t("already_account", language), fontWeight = FontWeight.Black)
        }
    }
}

@Composable
private fun AuthShell(
    title: String,
    language: AppLanguage,
    onLanguage: (AppLanguage) -> Unit,
    content: @Composable ColumnScope.() -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(Color(0xFFEFFFF8), Color(0xFFE8F7FF), Cream)))
            .padding(22.dp)
    ) {
        DottedMagicBackground()
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp),
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                LanguageToggle(
                    language,
                    onLanguage
                )
            }
            BookLogo(Modifier.size(128.dp))
            Text(
                title,
                color = DeepTeal,
                fontSize = 30.sp,
                fontWeight = FontWeight.Black,
                textAlign = TextAlign.Center
            )
            content()
        }
    }
}

// Home screen with an interactive SVG-like Karnataka district map.
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun HomeMapScreen(
    districts: List<District>,
    language: AppLanguage,
    search: String,
    onSearch: (String) -> Unit,
    onDistrict: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        AppHeader(title = "Pick a District", subtitle = "Choose a place to start your adventure")
        OutlinedTextField(
            value = search,
            onValueChange = onSearch,
            leadingIcon = { Icon(Icons.Default.Search, null) },
            placeholder = { Text("Search Karnataka districts") },
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier.fillMaxWidth()
        )
        InteractiveKarnatakaMap(
            districts = districts.filter {
                search.isBlank() || it.name.contains(
                    search,
                    true
                ) || it.kannadaName.contains(search, true)
            },
            language = language,
            onDistrict = onDistrict
        )
        MascotHint("Tap any colorful district to meet local heroes.")
    }
}

// Heroes list screen for a selected district.
@Composable
private fun HeroesListScreen(
    district: District?,
    heroes: List<Hero>,
    language: AppLanguage,
    search: String,
    onSearch: (String) -> Unit,
    onHero: (String) -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(18.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            AppHeader(
                title = district?.let { if (language == AppLanguage.Kannada) it.kannadaName else it.name }
                    ?: "Heroes",
                subtitle = "Pick a real legend to start the story"
            )
            Spacer(Modifier.height(12.dp))
            OutlinedTextField(
                value = search,
                onValueChange = onSearch,
                leadingIcon = { Icon(Icons.Default.Search, null) },
                placeholder = { Text("Search heroes") },
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier.fillMaxWidth()
            )
        }
        items(heroes, key = { it.id }) { hero ->
            HeroCard(hero, language, onClick = { onHero(hero.id) })
        }
    }
}

// Hero story screen with real image, bilingual copy, narration, bookmark and progress.
@Composable
private fun StoryScreen(
    hero: Hero?,
    language: AppLanguage,
    onLanguage: (AppLanguage) -> Unit,
    onQuiz: () -> Unit
) {
    if (hero == null) {
        EmptyState("Choose a hero first from the map.")
        return
    }
    val context = LocalContext.current
    var speaking by remember { mutableStateOf(false) }
    var storyLanguage by remember(hero.id) { mutableStateOf(language) }
    var tts by remember { mutableStateOf<TextToSpeech?>(null) }
    DisposableEffect(Unit) {
        val engine = TextToSpeech(context) { }
        tts = engine
        onDispose {
            engine.stop()
            engine.shutdown()
        }
    }
    val story = if (storyLanguage == AppLanguage.Kannada) hero.kannadaStory else hero.story
    LazyColumn(
        contentPadding = PaddingValues(18.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    hero.name,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Black,
                    color = DeepTeal,
                    modifier = Modifier.weight(1f)
                )
                LanguageToggle(language, onLanguage)
            }
            Spacer(Modifier.height(8.dp))
            Text(
                t("story_language", language),
                color = Ink.copy(.65f),
                fontWeight = FontWeight.Bold
            )
            LanguageToggle(storyLanguage) { storyLanguage = it }
        }
        item {
            Box {
                HeroImage(
                    hero,
                    Modifier
                        .fillMaxWidth()
                        .aspectRatio(1.05f)
                        .clip(RoundedCornerShape(32.dp))
                )
                IconButton(
                    onClick = {
                        speaking = !speaking
                        if (speaking) {
                            tts?.language = if (storyLanguage == AppLanguage.Kannada) Locale(
                                "kn",
                                "IN"
                            ) else Locale.US
                            tts?.speak(story, TextToSpeech.QUEUE_FLUSH, null, hero.id)
                        } else {
                            tts?.stop()
                        }
                    },
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(18.dp)
                        .size(72.dp)
                        .background(Sunshine, CircleShape)
                ) {
                    Icon(
                        if (speaking) Icons.Default.Pause else Icons.Default.VolumeUp,
                        null,
                        tint = DeepTeal,
                        modifier = Modifier.size(36.dp)
                    )
                }
            }
        }
        item {
            ElevatedCard(
                shape = RoundedCornerShape(28.dp),
                colors = CardDefaults.elevatedCardColors(containerColor = Color.White)
            ) {
                Column(Modifier.padding(22.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    LinearProgressIndicator(
                        progress = { .68f },
                        color = DeepTeal,
                        trackColor = Mint.copy(.35f),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(CircleShape)
                    )
                    Text(
                        hero.tagline,
                        fontWeight = FontWeight.Bold,
                        color = DeepTeal,
                        fontSize = 20.sp
                    )
                    Text(
                        story.substringBefore(".") + ".",
                        color = Ink,
                        fontSize = 20.sp,
                        lineHeight = 30.sp,
                        modifier = Modifier
                            .background(
                                Sunshine.copy(.28f),
                                RoundedCornerShape(14.dp)
                            )
                            .padding(12.dp)
                    )
                    Text(
                        story.substringAfter(".", ""),
                        color = Ink,
                        fontSize = 18.sp,
                        lineHeight = 30.sp
                    )

                    Button(
                        onClick = onQuiz,
                        shape = RoundedCornerShape(22.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Default.QuestionAnswer, null)
                        Spacer(Modifier.width(8.dp))
                        Text(
                            t("take_quiz", language),
                            fontWeight = FontWeight.Black,
                            fontSize = 18.sp
                        )
                    }
                }
            }
        }
    }
}

// Quiz screen generated from the selected hero story with feedback, stars and reward claim.
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun QuizScreen(
    hero: Hero?,
    language: AppLanguage,
    answers: Map<Int, Int>,
    score: Int,
    rewardClaimed: Boolean,
    onAnswer: (Int, Int) -> Unit,
    onClaim: () -> Unit
) {
    if (hero == null) {
        EmptyState("Read a story first, then the quiz unlocks.")
        return
    }
    var page by remember(hero.id) { mutableIntStateOf(0) }
    val questions = hero.quiz
    val done = answers.size == questions.size
    if (done) {
        QuizResultScreen(hero, language, score, questions.size, rewardClaimed, onClaim)
        return
    }
    val question = questions[page]
    LazyColumn(
        contentPadding = PaddingValues(18.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            AppHeader(
                "${t("question", language)} ${page + 1} ${
                    t(
                        "of",
                        language
                    )
                } ${questions.size}", t("quiz_subtitle", language)
            )
            LinearProgressIndicator(
                progress = { (page + 1f) / questions.size },
                color = Sunshine,
                trackColor = Sky.copy(.25f),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(10.dp)
                    .clip(CircleShape)
            )
        }
        item {
            Text(
                if (language == AppLanguage.Kannada) question.kannadaQuestion else question.question,
                color = DeepTeal,
                fontSize = 28.sp,
                fontWeight = FontWeight.Black,
                lineHeight = 26.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }
        item {
            HeroImage(
                hero,
                Modifier
                    .fillMaxWidth()
                    .aspectRatio(1.8f)
                    .clip(RoundedCornerShape(28.dp))
            )
        }
        items(
            (if (language == AppLanguage.Kannada) question.kannadaOptions else question.options).withIndex()
                .toList()
        ) { indexed ->
            val selected = answers[page] == indexed.index
            val correct = indexed.index == question.answerIndex
            val bg by animateColorAsState(
                targetValue = when {
                    selected && correct -> Mint
                    selected && !correct -> Color(0xFFFFD6D6)
                    else -> Color.White
                },
                label = "answerColor"
            )
            Card(
                onClick = { onAnswer(page, indexed.index) },
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = bg),
                elevation = CardDefaults.cardElevation(6.dp)
            ) {
                Row(
                    Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "${'A' + indexed.index}",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Black,
                        color = DeepTeal,
                        modifier = Modifier
                            .size(42.dp)
                            .border(3.dp, DeepTeal, CircleShape)
                            .padding(top = 6.dp),
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.width(16.dp))
                    Text(
                        indexed.value,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.weight(1f)
                    )
                    AnimatedVisibility(selected) {
                        Icon(
                            if (correct) Icons.Default.CheckCircle else Icons.Default.Celebration,
                            null,
                            tint = if (correct) DeepTeal else Coral
                        )
                    }
                }
            }
        }
        item {
            AnimatedVisibility(answers.containsKey(page)) {
                MascotHint(if (answers[page] == question.answerIndex) "Great Job! ${question.explanation}" else "Nice try. ${question.explanation}")
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                Button(
                    onClick = { if (page < questions.lastIndex) page++ },
                    enabled = answers.containsKey(page) && page < questions.lastIndex,
                    shape = RoundedCornerShape(20.dp)
                ) { Text(t("next", language)) }
            }
        }
    }
}

@Composable
private fun QuizResultScreen(
    hero: Hero,
    language: AppLanguage,
    score: Int,
    total: Int,
    rewardClaimed: Boolean,
    onClaim: () -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Box(Modifier.fillMaxWidth()) {
                Confetti()
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    MascotCard(Modifier.size(140.dp))
                    Text(
                        t("achievement_unlocked", language),
                        color = DeepTeal,
                        fontWeight = FontWeight.Black
                    )
                    Text(
                        appreciationMessage(score, total, language),
                        color = Ink,
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Black,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        "${t("score", language)}: $score/$total • +${80 + score * 20} XP",
                        color = DeepTeal,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
        item { RewardPanel(hero.name, score, total, rewardClaimed, onClaim) }
    }
}

// Profile screen with progress, streaks, badges and level dashboard.
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ProfileScreen(
    user: com.nammakathey.app.model.UserAccount?,
    progress: com.nammakathey.app.model.UserProgress,
    ageGroup: AgeGroup,
    language: AppLanguage,
    onProfileImage: (String?) -> Unit
) {
    val launcher =
        rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
            onProfileImage(uri?.toString())
        }
    LazyColumn(
        contentPadding = PaddingValues(22.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            AppHeader(
                user?.username ?: "Young Explorer",
                "${t("level", language)} ${1 + progress.xp / 250} ${t("storyteller", language)}"
            )
            Box(contentAlignment = Alignment.BottomEnd) {
                Surface(
                    shape = CircleShape,
                    color = Color.White,
                    shadowElevation = 10.dp,
                    modifier = Modifier.size(132.dp)
                ) {
                    if (user?.profileImageUri != null) {
                        AsyncImage(
                            model = user.profileImageUri,
                            contentDescription = user.username,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                    } else {
                        Box(
                            Modifier.background(Brush.radialGradient(listOf(Sunshine, Mint))),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                Icons.Default.Person,
                                null,
                                tint = DeepTeal,
                                modifier = Modifier.size(64.dp)
                            )
                        }
                    }
                }
                IconButton(
                    onClick = { launcher.launch("image/*") },
                    modifier = Modifier
                        .size(44.dp)
                        .background(Sky, CircleShape)
                ) {
                    Icon(Icons.Default.Add, null, tint = Color.White)
                }
            }
        }
        item {
            Row(
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                StatCard(
                    "${progress.storiesCompleted}",
                    t("stories_read", language),
                    Modifier.weight(1f)
                )
                StatCard("${progress.xp}", t("xp_points", language), Modifier.weight(1f))
            }
        }
        item {
            SectionTitle(
                t("my_collection", language),
                "${t("age", language)} ${user?.ageCategory ?: ageGroup.label} • ${
                    t(
                        "language",
                        language
                    )
                } ${if (language == AppLanguage.Kannada) "ಕನ್ನಡ" else "English"}"
            )
            FlowRow(
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                val badges = listOf(
                    "First Word",
                    "History Hero",
                    "Kannada Champion",
                    "Explorer",
                    "Nature Friend",
                    "Quick Learner"
                )
                badges.forEachIndexed { index, badge ->
                    BadgeBubble(badge, unlocked = index < 2 || badge in progress.badges)
                }
            }
        }
        item {
            ElevatedCard(shape = RoundedCornerShape(28.dp), modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    Text(
                        t("next_reward", language),
                        fontWeight = FontWeight.Black,
                        fontSize = 24.sp
                    )
                    LinearProgressIndicator(
                        progress = { ((progress.storiesCompleted % 5) + 1) / 5f },
                        color = DeepTeal,
                        trackColor = Color(0xFFE6E3DC),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(14.dp)
                            .clip(CircleShape)
                    )
                    Text(
                        "${
                            t(
                                "finish",
                                language
                            )
                        } ${5 - (progress.storiesCompleted % 5)} ${t("more_stories", language)}",
                        color = Ink.copy(.72f),
                        fontSize = 18.sp
                    )
                }
            }
        }
    }
}

@Composable
fun InteractiveKarnatakaMap(
    districts: List<District>,
    language: AppLanguage,
    onDistrict: (String) -> Unit
) {

    val districtPositions = mapOf(
        "belagavi" to Offset(0.18f, 0.30f),
        "bagalkote" to Offset(0.39f, 0.27f),
        "vijayapura" to Offset(0.46f, 0.16f),
        "bidar" to Offset(0.72f, 0.07f),
        "kalaburagi" to Offset(0.62f, 0.18f),
        "yadgir" to Offset(0.69f, 0.29f),
        "raichur" to Offset(0.67f, 0.40f),

        "koppal" to Offset(0.51f, 0.44f),
        "ballari" to Offset(0.63f, 0.52f),
        "vijayanagara" to Offset(0.50f, 0.59f),

        "dharwad" to Offset(0.32f, 0.49f),
        "gadag" to Offset(0.42f, 0.51f),
        "haveri" to Offset(0.37f, 0.59f),
        "uttara_kannada" to Offset(0.17f, 0.58f),

        "shivamogga" to Offset(0.32f, 0.68f),
        "udupi" to Offset(0.23f, 0.78f),
        "dakshina_kannada" to Offset(0.22f, 0.88f),

        "chikkamagaluru" to Offset(0.40f, 0.77f),
        "hassan" to Offset(0.49f, 0.83f),
        "kodagu" to Offset(0.42f, 0.93f),

        "tumakuru" to Offset(0.63f, 0.70f),
        "chitradurga" to Offset(0.56f, 0.61f),
        "davanagere" to Offset(0.47f, 0.54f),

        "mysuru" to Offset(0.56f, 0.92f),
        "mandya" to Offset(0.58f, 0.83f),
        "ramanagara" to Offset(0.70f, 0.84f),

        "bengaluru_urban" to Offset(0.73f, 0.77f),
        "bengaluru_rural" to Offset(0.71f, 0.71f),

        "kolar" to Offset(0.84f, 0.72f),
        "chikkaballapura" to Offset(0.79f, 0.64f),

        "chamarajanagar" to Offset(0.61f, 0.98f)
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(30.dp))
            .background(Color.White)
            .padding(12.dp)
    ) {

        BoxWithConstraints(
            modifier = Modifier.fillMaxWidth()
        ) {

            val width = maxWidth
            val height = width * 1.45f

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(height)
            ) {

                Image(
                    painter = painterResource(R.drawable.karnataka_map),
                    contentDescription = "Karnataka Map",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Fit
                )

                districtPositions.forEach { (districtId, position) ->

                    Box(
                        modifier = Modifier
                            .offset(
                                x = width * position.x,
                                y = height * position.y
                            )
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(Color.Transparent)
                            .clickable {
                                onDistrict(districtId)
                            }
                    )
                }
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun HeroCard(hero: Hero, language: AppLanguage, onClick: () -> Unit) {
    ElevatedCard(
        onClick = onClick,
        shape = RoundedCornerShape(26.dp),
        colors = CardDefaults.elevatedCardColors(containerColor = Color.White)
    ) {
        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            HeroImage(hero, Modifier
                .size(112.dp)
                .clip(RoundedCornerShape(22.dp)))
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    if (language == AppLanguage.Kannada) hero.kannadaName else hero.name,
                    fontSize = 21.sp,
                    fontWeight = FontWeight.Black,
                    color = DeepTeal
                )
            }
        }
    }
}

@Composable
private fun HeroImage(hero: Hero, modifier: Modifier) {

    Card(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp)
    ) {

        Image(
            painter = painterResource(
                id = getHeroImage(hero.name)
            ),
            contentDescription = hero.name,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
    }
}

fun getHeroImage(heroName: String): Int {

    val imageName = heroName
        .lowercase()
        .replace(".", "")
        .replace(",", "")
        .replace("-", "_")
        .replace(" ", "_")

    return try {

        R.drawable::class.java
            .getField(imageName)
            .getInt(null)

    } catch (e: Exception) {

        R.drawable.kempe_gowda
    }
}



@Composable
private fun RewardPanel(
    heroName: String,
    score: Int,
    total: Int,
    claimed: Boolean,
    onClaim: () -> Unit
) {
    Box(Modifier.fillMaxWidth()) {
        Confetti()
        ElevatedCard(
            shape = RoundedCornerShape(30.dp),
            colors = CardDefaults.elevatedCardColors(containerColor = Color(0xFFFFF9DA)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Icon(
                    Icons.Default.EmojiEvents,
                    null,
                    tint = Sunshine,
                    modifier = Modifier.size(74.dp)
                )
                Text("Achievement Unlocked", color = DeepTeal, fontWeight = FontWeight.Black)
                Text(
                    if (score == total) "You're a History Hero!" else "Amazing Explorer!",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Black,
                    textAlign = TextAlign.Center
                )
                Text(
                    "You scored $score/$total after learning about $heroName. +${80 + score * 20} XP",
                    textAlign = TextAlign.Center,
                    fontSize = 18.sp
                )
                Button(
                    onClick = onClaim,
                    enabled = !claimed,
                    shape = RoundedCornerShape(22.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(Icons.Default.Stars, null)
                    Spacer(Modifier.width(8.dp))
                    Text(
                        if (claimed) "Reward Claimed" else "Claim Reward",
                        fontWeight = FontWeight.Black
                    )
                }
            }
        }
    }
}

@Composable
private fun AppHeader(title: String, subtitle: String) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
            "NAMMA-KATHEY",
            color = Sky,
            fontWeight = FontWeight.Black,
            fontStyle = FontStyle.Italic,
            letterSpacing = 0.sp
        )
        Text(title, color = DeepTeal, fontSize = 30.sp, fontWeight = FontWeight.Black)
        Text(subtitle, color = Ink.copy(.65f), fontSize = 17.sp)
    }
}

@Composable
private fun LanguageToggle(language: AppLanguage, onLanguage: (AppLanguage) -> Unit) {
    Surface(
        shape = RoundedCornerShape(28.dp),
        color = Color.White.copy(.86f),
        shadowElevation = 3.dp
    ) {
        Row(Modifier.padding(5.dp), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            AppLanguage.entries.forEach { item ->
                val selected = item == language
                Text(
                    text = if (item == AppLanguage.English) "EN" else "ಕನ್ನಡ",
                    modifier = Modifier
                        .clip(RoundedCornerShape(22.dp))
                        .background(if (selected) Sky else Color.Transparent)
                        .clickable { onLanguage(item) }
                        .padding(horizontal = 16.dp, vertical = 9.dp),
                    color = if (selected) Color.White else DeepTeal,
                    fontWeight = FontWeight.Black
                )
            }
        }
    }
}

@Composable
private fun MascotCard(modifier: Modifier = Modifier) {
    Surface(
        shape = CircleShape,
        color = Color.White,
        shadowElevation = 10.dp,
        modifier = modifier.size(190.dp)
    ) {
        Box(
            Modifier.background(Brush.radialGradient(listOf(Sunshine, Mint))),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Default.Map, null, tint = DeepTeal, modifier = Modifier.size(74.dp))
        }
    }
}

@Composable
private fun BookLogo(modifier: Modifier = Modifier) {
    val pulse by rememberInfiniteTransition(label = "bookPulse").animateFloat(
        initialValue = .94f,
        targetValue = 1.04f,
        animationSpec = infiniteRepeatable(tween(1200), RepeatMode.Reverse),
        label = "bookScale"
    )
    Surface(
        shape = CircleShape,
        color = Color.White,
        shadowElevation = 12.dp,
        modifier = modifier.size(178.dp)
    ) {
        Box(
            Modifier.background(
                Brush.radialGradient(
                    listOf(
                        Color(0xFFFFF4B8),
                        Mint,
                        Sky.copy(.45f)
                    )
                )
            ), contentAlignment = Alignment.Center
        ) {
            Canvas(Modifier.fillMaxSize()) {
                repeat(18) { i ->
                    drawCircle(
                        color = listOf(Sunshine, Sky, Mint, Coral)[i % 4].copy(.65f),
                        radius = 5f + (i % 3) * 2f,
                        center = Offset(
                            size.width * ((i * 37 % 100) / 100f),
                            size.height * ((i * 61 % 100) / 100f)
                        )
                    )
                }
            }
            Icon(
                Icons.Default.MenuBook,
                null,
                tint = DeepTeal,
                modifier = Modifier.size((74 * pulse).dp)
            )
            Icon(
                Icons.Default.Stars,
                null,
                tint = Sunshine,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(34.dp)
                    .size(32.dp)
            )
        }
    }
}

@Composable
private fun MascotHint(text: String) {
    Surface(
        shape = RoundedCornerShape(24.dp),
        color = Mint.copy(.28f),
        border = BorderStroke(1.dp, Mint)
    ) {
        Row(
            Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.Celebration, null, tint = DeepTeal, modifier = Modifier.size(38.dp))
            Spacer(Modifier.width(12.dp))
            Text(text, color = Ink, fontSize = 17.sp, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
private fun EmptyState(message: String) {
    Box(Modifier
        .fillMaxSize()
        .padding(24.dp), contentAlignment = Alignment.Center) {
        MascotHint(message)
    }
}

@Composable
private fun StatCard(value: String, label: String, modifier: Modifier = Modifier) {
    ElevatedCard(shape = RoundedCornerShape(24.dp), modifier = modifier) {
        Column(Modifier.padding(22.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(value, fontSize = 26.sp, fontWeight = FontWeight.Black, color = DeepTeal)
            Text(
                label,
                fontWeight = FontWeight.Bold,
                color = Ink.copy(.68f),
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun SectionTitle(title: String, trailing: String) {
    Row(
        Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(title, fontSize = 24.sp, fontWeight = FontWeight.Black)
        Text(trailing, color = DeepTeal, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun BadgeBubble(label: String, unlocked: Boolean) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.width(82.dp)) {
        Surface(
            shape = CircleShape,
            color = if (unlocked) Sunshine else Color(0xFFE9E7E1),
            shadowElevation = if (unlocked) 5.dp else 1.dp,
            modifier = Modifier.size(78.dp)
        ) {
            Icon(
                if (unlocked) Icons.Default.Stars else Icons.Default.Bookmark,
                null,
                tint = if (unlocked) DeepTeal else Color.Gray,
                modifier = Modifier.padding(20.dp)
            )
        }
        Text(
            label,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
private fun DottedMagicBackground() {
    Canvas(Modifier.fillMaxSize()) {
        repeat(60) { i ->
            val x = ((i * 47) % size.width.toInt()).toFloat()
            val y = ((i * 83) % size.height.toInt()).toFloat()
            drawCircle(
                if (i % 2 == 0) Sky.copy(.22f) else Mint.copy(.25f),
                radius = 3.5f,
                center = Offset(x, y)
            )
        }
    }
}

@Composable
private fun Confetti() {
    Canvas(Modifier
        .fillMaxWidth()
        .height(240.dp)) {
        val colors = listOf(Sunshine, Sky, Mint, Coral, DeepTeal)
        repeat(36) { i ->
            drawRect(
                color = colors[i % colors.size],
                topLeft = Offset(
                    ((i * 67) % size.width.toInt()).toFloat(),
                    ((i * 31) % size.height.toInt()).toFloat()
                ),
                size = Size(10f, 16f)
            )
        }
    }
}

private fun appreciationMessage(score: Int, total: Int, language: AppLanguage): String {
    val ratio = score.toFloat() / total.coerceAtLeast(1)
    return when {
        ratio >= .85f -> listOf(
            t("amazing_explorer", language),
            t("history_hero", language),
            t("brilliant_work", language),
            t("kannada_champion", language)
        )[score % 4]

        ratio >= .45f -> listOf(
            t("great_try", language),
            t("learning_fast", language),
            t("wonderful_effort", language)
        )[score % 3]

        else -> listOf(
            t("dont_worry", language),
            t("practice_hero", language),
            t("try_again", language)
        )[score % 3]
    }
}

private fun t(key: String, language: AppLanguage): String {
    val en = mapOf(
        "opening_quote" to "Every district has a story. Every story can light a brave young mind.",
        "interactive_history" to "Interactive Karnataka history for curious kids",
        "login" to "Login",
        "signup" to "Sign Up",
        "login_title" to "Welcome Back",
        "signup_title" to "Create Your Explorer Account",
        "username_email" to "Username or email",
        "username" to "Username",
        "password" to "Password",
        "confirm_password" to "Confirm password",
        "remember_me" to "Remember me",
        "forgot_password" to "Forgot password?",
        "create_account" to "Create account",
        "already_account" to "I already have an account",
        "age_category" to "Age category",
        "preferred_language" to "Preferred language",
        "story_language" to "Story language",
        "take_quiz" to "Take Quiz",
        "question" to "Question",
        "of" to "of",
        "quiz_subtitle" to "Win stars for every brave answer",
        "next" to "Next",
        "achievement_unlocked" to "Achievement Unlocked",
        "score" to "Score",
        "level" to "Level",
        "storyteller" to "Storyteller",
        "stories_read" to "Stories Read",
        "xp_points" to "XP Points",
        "my_collection" to "My Collection",
        "age" to "Age",
        "language" to "Language",
        "next_reward" to "Next Reward",
        "finish" to "Finish",
        "more_stories" to "more stories to unlock the Legend badge!",
        "amazing_explorer" to "Amazing Explorer!",
        "history_hero" to "History Hero!",
        "brilliant_work" to "Brilliant Work!",
        "kannada_champion" to "Kannada Champion!",
        "great_try" to "Great Try!",
        "learning_fast" to "You are learning fast!",
        "wonderful_effort" to "Wonderful effort!",
        "dont_worry" to "Don’t worry, keep exploring!",
        "practice_hero" to "Every hero learns with practice!",
        "try_again" to "Try again and become a legend!"
    )
    val kn = mapOf(
        "opening_quote" to "ಪ್ರತಿ ಜಿಲ್ಲೆಗೆ ಒಂದು ಕಥೆ ಇದೆ. ಪ್ರತಿ ಕಥೆ ಧೈರ್ಯಶಾಲಿ ಮನಸ್ಸನ್ನು ಬೆಳಗಿಸುತ್ತದೆ.",
        "interactive_history" to "ಕುತೂಹಲದ ಮಕ್ಕಳಿಗಾಗಿ ಕರ್ನಾಟಕದ ಸಂವಾದಾತ್ಮಕ ಇತಿಹಾಸ",
        "login" to "ಲಾಗಿನ್",
        "signup" to "ಸೈನ್ ಅಪ್",
        "login_title" to "ಮತ್ತೆ ಸ್ವಾಗತ",
        "signup_title" to "ನಿಮ್ಮ ಅನ್ವೇಷಕ ಖಾತೆ ರಚಿಸಿ",
        "username_email" to "ಬಳಕೆದಾರ ಹೆಸರು ಅಥವಾ ಇಮೇಲ್",
        "username" to "ಬಳಕೆದಾರ ಹೆಸರು",
        "password" to "ಪಾಸ್‌ವರ್ಡ್",
        "confirm_password" to "ಪಾಸ್‌ವರ್ಡ್ ದೃಢೀಕರಿಸಿ",
        "remember_me" to "ನನ್ನನ್ನು ನೆನಪಿಡಿ",
        "forgot_password" to "ಪಾಸ್‌ವರ್ಡ್ ಮರೆತಿರಾ?",
        "create_account" to "ಖಾತೆ ರಚಿಸಿ",
        "already_account" to "ನನಗೆ ಈಗಾಗಲೇ ಖಾತೆ ಇದೆ",
        "age_category" to "ವಯಸ್ಸಿನ ವರ್ಗ",
        "preferred_language" to "ಆದ್ಯತೆಯ ಭಾಷೆ",
        "story_language" to "ಕಥೆಯ ಭಾಷೆ",
        "take_quiz" to "ಪ್ರಶ್ನೋತ್ತರ ತೆಗೆದುಕೊಳ್ಳಿ",
        "question" to "ಪ್ರಶ್ನೆ",
        "of" to "/",
        "quiz_subtitle" to "ಪ್ರತಿ ಉತ್ತರಕ್ಕೆ ನಕ್ಷತ್ರಗಳನ್ನು ಗೆಲ್ಲಿ",
        "next" to "ಮುಂದೆ",
        "achievement_unlocked" to "ಸಾಧನೆ ಅನ್ಲಾಕ್ ಆಯಿತು",
        "score" to "ಅಂಕ",
        "level" to "ಮಟ್ಟ",
        "storyteller" to "ಕಥೆಗಾರ",
        "stories_read" to "ಓದಿದ ಕಥೆಗಳು",
        "xp_points" to "XP ಅಂಕಗಳು",
        "my_collection" to "ನನ್ನ ಸಂಗ್ರಹ",
        "age" to "ವಯಸ್ಸು",
        "language" to "ಭಾಷೆ",
        "next_reward" to "ಮುಂದಿನ ಬಹುಮಾನ",
        "finish" to "ಇನ್ನೂ",
        "more_stories" to "ಕಥೆಗಳನ್ನು ಪೂರ್ಣಗೊಳಿಸಿ ಲೆಜೆಂಡ್ ಬ್ಯಾಡ್ಜ್ ಅನ್ಲಾಕ್ ಮಾಡಿ!",
        "amazing_explorer" to "ಅದ್ಭುತ ಅನ್ವೇಷಕ!",
        "history_hero" to "ಇತಿಹಾಸ ಹೀರೋ!",
        "brilliant_work" to "ಅದ್ಭುತ ಕೆಲಸ!",
        "kannada_champion" to "ಕನ್ನಡ ಚಾಂಪಿಯನ್!",
        "great_try" to "ಉತ್ತಮ ಪ್ರಯತ್ನ!",
        "learning_fast" to "ನೀವು ಬೇಗ ಕಲಿಯುತ್ತಿದ್ದೀರಿ!",
        "wonderful_effort" to "ಅದ್ಭುತ ಪ್ರಯತ್ನ!",
        "dont_worry" to "ಚಿಂತಿಸಬೇಡಿ, ಅನ್ವೇಷಣೆ ಮುಂದುವರಿಸಿ!",
        "practice_hero" to "ಪ್ರತಿ ಹೀರೋ ಅಭ್ಯಾಸದಿಂದ ಕಲಿಯುತ್ತಾನೆ!",
        "try_again" to "ಮತ್ತೆ ಪ್ರಯತ್ನಿಸಿ, ಲೆಜೆಂಡ್ ಆಗಿ!"
    )
    return if (language == AppLanguage.Kannada) kn[key] ?: en[key] ?: key else en[key] ?: key
}
