package com.example.bitwise_assignment

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.Image
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.platform.LocalContext
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.bitwise_assignment.ui.theme.Bitwise_assignmentTheme
import androidx.compose.material.icons.filled.Checklist

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        UserProfileManager.init(this)
        PollingStore.init(this)

        setContent {
            AppNavigation()
        }
    }
}

// ======================================
// BOTTOM NAVIGATION
// ======================================

data class BottomNavItem(
    val route: String,
    val title: String,
    val icon: ImageVector
)

val bottomNavItems = listOf(
    BottomNavItem("home", "Home", Icons.Default.Home),
    BottomNavItem("todo", "ToDo", Icons.Default.Checklist),
    BottomNavItem("explore", "Explore", Icons.Default.Explore),
    BottomNavItem("about", "About", Icons.Default.Info),
    BottomNavItem("settings", "Settings", Icons.Default.Settings)
)

// ======================================
// APP NAVIGATION
// ======================================

@Composable
fun AppNavigation() {

    var isDarkTheme by remember {
        mutableStateOf(false)
    }

    CompositionLocalProvider(
        LocalDarkTheme provides isDarkTheme
    ) {

        Bitwise_assignmentTheme(darkTheme = isDarkTheme) {

            val navController = rememberNavController()

            val navBackStackEntry by
            navController.currentBackStackEntryAsState()

            val currentRoute =
                navBackStackEntry?.destination?.route

            // Bottom navigation disembunyikan pada halaman tertentu
            val showBottomBar = currentRoute != null &&
                    currentRoute != "quiz" &&
                    currentRoute != "kuesioner" &&
                    !currentRoute.startsWith("quiz/segment") &&
                    !currentRoute.startsWith("games/")

            Scaffold(
                containerColor = BgColor,

                bottomBar = {

                    if (showBottomBar) {

                        NavigationBar(
                            containerColor = if (isDarkTheme)
                                Color(0xFF21132C)
                            else
                                Color.White,

                            contentColor = TextDark
                        ) {

                            bottomNavItems.forEach { item ->

                                val selected = when (item.route) {

                                    "home" ->
                                        currentRoute == "home"

                                    "about" ->
                                        currentRoute == "about" ||
                                                currentRoute.startsWith("profile/")

                                    "explore" ->
                                        currentRoute == "explore" ||
                                                currentRoute.startsWith("explore/") ||
                                                currentRoute == "polling"

                                    "settings" ->
                                        currentRoute == "settings" ||
                                                currentRoute == "quiz/admin"

                                    else ->
                                        currentRoute == item.route
                                }

                                NavigationBarItem(

                                    icon = {
                                        Icon(
                                            item.icon,
                                            contentDescription = item.title
                                        )
                                    },

                                    label = {
                                        Text(
                                            item.title,
                                            fontWeight = FontWeight.SemiBold
                                        )
                                    },

                                    selected = selected,

                                    onClick = {

                                        if (!selected) {

                                            navController.navigate(item.route) {

                                                popUpTo(
                                                    navController.graph.startDestinationId
                                                ) {
                                                    saveState = true
                                                }

                                                launchSingleTop = true
                                                restoreState = true
                                            }
                                        }
                                    },

                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = Color.White,
                                        selectedTextColor = Purple,
                                        unselectedIconColor = MutedText,
                                        unselectedTextColor = MutedText,
                                        indicatorColor = Purple
                                    )
                                )
                            }
                        }
                    }
                }

            ) { innerPadding ->

                NavHost(
                    navController = navController,
                    startDestination = "home",
                    modifier = Modifier.padding(innerPadding)
                ) {

                    // ==================================
                    // HOME (DASHBOARD ANALITIK)
                    // ==================================

                    composable("home") {

                        DashboardScreen(onBack = null)
                    }

                    // ==================================
                    // TODO LIST (ROOM DATABASE)
                    // ==================================

                    composable("todo") {

                        TodoListScreen(
                            onSettingsClick = {
                                navController.navigate("settings")
                            }
                        )
                    }

                    // ==================================
                    // ABOUT (STUDENT PROFILES / OUR PEOPLE)
                    // ==================================

                    composable("about") {

                        HomeScreen(
                            onMemberClick = { id ->
                                navController.navigate("profile/$id")
                            }
                        )
                    }

                    // ==================================
                    // EXPLORE
                    // ==================================

                    composable("explore") {

                        ProjectsScreen(
                            onLearningClick = { navController.navigate("explore/learning") },
                            onQuizClick = { navController.navigate("quiz") },
                            onQuestionnaireClick = { navController.navigate("kuesioner") },
                            onGamesClick = { navController.navigate("explore/games") },
                            onTodoClick = { navController.navigate("todo") },
                            onPollingClick = { navController.navigate("polling") }
                        )
                    }

                    // ==================================
                    // LEARNING MENU
                    // ==================================

                    composable("explore/learning") {

                        LearningMenuScreen(

                            onBranchingClick = {
                                navController.navigate("explore/branching")
                            },

                            onGeometryClick = {
                                navController.navigate("explore/geometry")
                            },

                            onNumberClick = { type ->
                                navController.navigate("explore/number/$type")
                            },

                            onSortNumberClick = {
                                navController.navigate("explore/sorting/number")
                            },

                            onSortLetterClick = {
                                navController.navigate("explore/sorting/letter")
                            },

                            onBack = {
                                navController.popBackStack()
                            }
                        )
                    }

                    // ==================================
                    // SORTING ANGKA
                    // ==================================

                    composable("explore/sorting/number") {

                        NumberSortScreen(
                            onBack = {
                                navController.popBackStack()
                            }
                        )
                    }

                    // ==================================
                    // SORTING HURUF
                    // ==================================

                    composable("explore/sorting/letter") {

                        LetterSortScreen(
                            onBack = {
                                navController.popBackStack()
                            }
                        )
                    }

                    // ==================================
                    // BRANCHING
                    // ==================================

                    composable("explore/branching") {

                        BranchingScreen(
                            onBack = {
                                navController.popBackStack()
                            }
                        )
                    }

                    // ==================================
                    // GEOMETRY
                    // ==================================

                    composable("explore/geometry") {

                        GeometryFormulasScreen(
                            onBack = {
                                navController.popBackStack()
                            }
                        )
                    }

                    // ==================================
                    // NUMBER DETAIL
                    // bulat / ganjil / fibonacci / prima
                    // ==================================

                    composable(
                        route = "explore/number/{type}",

                        arguments = listOf(
                            navArgument("type") {
                                type = NavType.StringType
                            }
                        )

                    ) { backStackEntry ->

                        val type =
                            backStackEntry.arguments?.getString("type") ?: "bulat"

                        NumberDetailScreen(
                            type = type,
                            onBack = {
                                navController.popBackStack()
                            }
                        )
                    }

                    // ==================================
                    // GAMES MENU
                    // ==================================

                    composable("explore/games") {

                        GamesScreen(

                            onTebakAngka = {
                                navController.navigate("games/tebak-angka")
                            },

                            onTicTacToe = {
                                navController.navigate("games/tic-tac-toe")
                            },

                            onFoxAdventure = {
                                navController.navigate("games/jetpack")
                            }
                        )
                    }

                    // ==================================
                    // GAME: TEBAK ANGKA
                    // ==================================

                    composable("games/tebak-angka") {

                        TebakAngkaScreen(
                            onBack = {
                                navController.popBackStack()
                            }
                        )
                    }

                    // ==================================
                    // GAME: TIC TAC TOE
                    // ==================================

                    composable("games/tic-tac-toe") {

                        TicTacToeScreen(
                            onBack = {
                                navController.popBackStack()
                            }
                        )
                    }

                    // ==================================
                    // GAME: JETPACK
                    // ==================================

                    composable("games/jetpack") {

                        JetpackScreen(
                            onBack = {
                                navController.popBackStack()
                            }
                        )
                    }

                    // ==================================
                    // KUESIONER
                    // ==================================

                    composable("kuesioner") {

                        QuestionnaireScreen(
                            onBack = {
                                navController.popBackStack()
                            }
                        )
                    }

                    // ==================================
                    // QUIZ MENU
                    // ==================================

                    composable("quiz") {

                        QuizMenuScreen(

                            onSegmentClick = { segmentId ->

                                navController.navigate(
                                    "quiz/segment/$segmentId"
                                )
                            },

                            onBack = {
                                navController.popBackStack()
                            }
                        )
                    }

                    // ==================================
                    // QUIZ PLAY
                    // ==================================

                    composable(
                        route = "quiz/segment/{segmentId}",

                        arguments = listOf(
                            navArgument("segmentId") {
                                type = NavType.IntType
                            }
                        )

                    ) { backStackEntry ->

                        val segmentId =
                            backStackEntry.arguments?.getInt("segmentId") ?: 1

                        QuizPlayScreen(
                            segmentId = segmentId,
                            onBack = {
                                navController.popBackStack()
                            }
                        )
                    }

                    // ==================================
                    // QUIZ ADMIN
                    // ==================================

                    composable("quiz/admin") {

                        QuizAdminScreen(
                            onBack = {
                                navController.popBackStack()
                            }
                        )
                    }

                    // ==================================
                    // SETTINGS
                    // ==================================

                    composable("settings") {

                        MenuScreen(

                            isDarkTheme = isDarkTheme,

                            onToggleTheme = {
                                isDarkTheme = it
                            },

                            onAdminClick = {
                                navController.navigate("quiz/admin")
                            }
                        )
                    }

                    // ==================================
                    // PROFILE
                    // ==================================

                    composable(
                        route = "profile/{id}",

                        arguments = listOf(
                            navArgument("id") {
                                type = NavType.IntType
                            }
                        )

                    ) { backStackEntry ->

                        val id =
                            backStackEntry.arguments?.getInt("id") ?: 0

                        ProfileScreen(
                            memberId = id,
                            onBack = {
                                navController.popBackStack()
                            }
                        )
                    }

                    // POLLING
                    composable("polling") {
                        PollingScreen(
                            onOpenDashboard = { navController.navigate("home") },
                            onBack = { navController.popBackStack() }
                        )
                    }
                }
            }
        }
    }
}

// ======================================
// SETTINGS SCREEN
// ======================================

@Composable
fun MenuScreen(
    isDarkTheme: Boolean,
    onToggleTheme: (Boolean) -> Unit,
    onAdminClick: () -> Unit
) {

    val context = LocalContext.current
    val selectedProfileId = UserProfileManager.activeProfileId

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BgColor)
            .statusBarsPadding()
            .padding(16.dp)
    ) {

        Text(
            text = "Pilih Profil",
            fontSize = 20.sp,
            color = TextDark,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
        )

        Text(
            text = "Pilih anggota yang sedang menggunakan Bitwise.",
            fontSize = 13.sp,
            color = MutedText,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Spacer(Modifier.height(8.dp))

        MemberData.members.forEach { member ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 5.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(16.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(
                            id = if (member.photoResId != 0) member.photoResId else R.drawable.logo
                        ),
                        contentDescription = "Foto ${member.nickname}",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                    )

                    Spacer(Modifier.width(12.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = member.nickname,
                            fontWeight = FontWeight.Bold,
                            color = TextDark
                        )
                        Text(
                            text = member.fullName,
                            fontSize = 11.sp,
                            color = MutedText
                        )
                    }

                    if (selectedProfileId == member.id) {
                        Text(
                            text = "Aktif",
                            color = Purple,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp
                        )
                    } else {
                        TextButton(
                            onClick = {
                                UserProfileManager.setSelectedProfile(context, member.id)
                            }
                        ) {
                            Text("Pilih", color = Purple)
                        }
                    }
                }
            }
        }

        Spacer(Modifier.height(12.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),

            verticalAlignment = Alignment.CenterVertically,

            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Text(
                "Dark Mode",
                fontSize = 18.sp,
                color = TextDark,
                fontWeight = FontWeight.Bold
            )

            Switch(
                checked = isDarkTheme,
                onCheckedChange = onToggleTheme,

                colors = SwitchDefaults.colors(

                    checkedThumbColor = if (isDarkTheme)
                        Color(0xFFFFF9FF)
                    else
                        Color.White,

                    checkedTrackColor = Purple,

                    uncheckedThumbColor = if (isDarkTheme)
                        Color(0xFF9A8BB5)
                    else
                        Color.Gray,

                    uncheckedTrackColor = if (isDarkTheme)
                        Color(0xFF21132C)
                    else
                        Color(0xFFE5E7EB)
                )
            )
        }

        Spacer(Modifier.height(16.dp))

        Button(
            onClick = onAdminClick,

            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),

            colors = ButtonDefaults.buttonColors(
                containerColor = Purple
            ),

            shape = RoundedCornerShape(12.dp)
        ) {

            Text(
                "Statistik",
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

// ======================================
// PLACEHOLDER SCREEN
// ======================================

@Composable
fun PlaceholderScreen(title: String) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BgColor)
            .statusBarsPadding()
            .padding(16.dp)
    ) {

        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {

            Text(
                title,
                style = MaterialTheme.typography.headlineMedium,
                color = TextDark
            )
        }
    }
}