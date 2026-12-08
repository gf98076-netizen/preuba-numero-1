package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Anchor
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.HistoryEdu
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Newspaper
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.MaritimeStrings
import com.example.data.stringsFor
import com.example.model.AboutPillarId
import com.example.model.AppThemeMode
import com.example.navigation.MaritimeRoutes
import com.example.ui.components.MaritimeTopBar
import com.example.ui.components.NauticalChartSurface
import com.example.ui.screens.AboutDetailScreen
import com.example.ui.screens.AboutScreen
import com.example.ui.screens.AdmissionScreen
import com.example.ui.screens.CourseDetailScreen
import com.example.ui.screens.CoursesScreen
import com.example.ui.screens.GroupingScreen
import com.example.ui.screens.HistoryScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.MembersScreen
import com.example.ui.screens.NewsScreen
import com.example.ui.screens.OrgChartScreen
import com.example.ui.screens.OrgProfileScreen
import com.example.ui.theme.MaritimeTeamTheme
import com.example.ui.theme.MaritimeTheme
import com.example.viewmodel.MaritimeViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaritimeTeamApp()
        }
    }
}

private data class TopNavItem(
    val route: String,
    val label: String,
    val icon: ImageVector,
    val testTag: String,
    val matchesRoute: (String) -> Boolean,
)

@Composable
fun MaritimeTeamApp(
    viewModel: MaritimeViewModel = viewModel(),
) {
    val themeMode by viewModel.themeMode.collectAsStateWithLifecycle()
    val language by viewModel.language.collectAsStateWithLifecycle()
    val loginState by viewModel.loginState.collectAsStateWithLifecycle()
    val admissionState by viewModel.admissionState.collectAsStateWithLifecycle()

    val strings = stringsFor(language)
    val layoutDirection = if (language.isRtl) LayoutDirection.Rtl else LayoutDirection.Ltr

    MaritimeTeamTheme(darkTheme = themeMode == AppThemeMode.DARK) {
        CompositionLocalProvider(LocalLayoutDirection provides layoutDirection) {
            val navController = rememberNavController()
            val navBackStackEntry by navController.currentBackStackEntryAsState()
            val currentRoute = navBackStackEntry?.destination?.route ?: MaritimeRoutes.HOME
            val palette = MaritimeTheme.palette

            val navItems = listOf(
                TopNavItem(
                    route = MaritimeRoutes.HOME,
                    label = strings.navHome,
                    icon = Icons.Filled.Home,
                    testTag = "nav_home",
                    matchesRoute = { it == MaritimeRoutes.HOME || it == MaritimeRoutes.MEMBERS || it == MaritimeRoutes.ADMISSION },
                ),
                TopNavItem(
                    route = MaritimeRoutes.NEWS,
                    label = strings.navNews,
                    icon = Icons.Filled.Newspaper,
                    testTag = "nav_news",
                    matchesRoute = { it == MaritimeRoutes.NEWS },
                ),
                TopNavItem(
                    route = MaritimeRoutes.ABOUT,
                    label = strings.navAbout,
                    icon = Icons.Filled.Anchor,
                    testTag = "nav_about",
                    matchesRoute = {
                        it == MaritimeRoutes.ABOUT ||
                            it.startsWith("nosotros/") ||
                            it == MaritimeRoutes.ORG_CHART ||
                            it == MaritimeRoutes.ORG_GROUPING ||
                            it.startsWith("perfil/")
                    },
                ),
                TopNavItem(
                    route = MaritimeRoutes.HISTORY,
                    label = strings.navHistory,
                    icon = Icons.Filled.HistoryEdu,
                    testTag = "nav_history",
                    matchesRoute = { it == MaritimeRoutes.HISTORY },
                ),
                TopNavItem(
                    route = MaritimeRoutes.COURSES,
                    label = strings.navCourses,
                    icon = Icons.Filled.Flag,
                    testTag = "nav_courses",
                    matchesRoute = { it == MaritimeRoutes.COURSES || it.startsWith("curso/") },
                ),
            )

            val showBackInTopBar = currentRoute !in setOf(
                MaritimeRoutes.HOME,
                MaritimeRoutes.NEWS,
                MaritimeRoutes.ABOUT,
                MaritimeRoutes.HISTORY,
                MaritimeRoutes.COURSES,
            )

            val topBarTitle = "Maritime Team"
            val topBarSubtitle = if (currentRoute == MaritimeRoutes.HOME) {
                strings.headerTagline
            } else {
                sectionTitleForRoute(currentRoute, strings)
            }

            fun navigateTopLevel(route: String) {
                navController.navigate(route) {
                    popUpTo(MaritimeRoutes.HOME) {
                        saveState = true
                    }
                    launchSingleTop = true
                    restoreState = true
                }
            }

            BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                val useNavigationRail = maxWidth >= 600.dp

                Scaffold(
                    containerColor = Color.Transparent,
                    contentWindowInsets = WindowInsets(0, 0, 0, 0),
                    topBar = {
                        MaritimeTopBar(
                            title = topBarTitle,
                            subtitle = topBarSubtitle,
                            showBack = showBackInTopBar,
                            themeMode = themeMode,
                            language = language,
                            strings = strings,
                            onBackClick = { navController.popBackStack() },
                            onLogoClick = { navigateTopLevel(MaritimeRoutes.HOME) },
                            onToggleTheme = { viewModel.toggleTheme() },
                            onSelectLanguage = { viewModel.setLanguage(it) },
                        )
                    },
                    bottomBar = {
                        if (!useNavigationRail) {
                            NavigationBar(
                                containerColor = palette.card,
                                contentColor = palette.ink,
                            ) {
                                navItems.forEach { item ->
                                    val selected = item.matchesRoute(currentRoute)
                                    NavigationBarItem(
                                        selected = selected,
                                        onClick = { navigateTopLevel(item.route) },
                                        icon = {
                                            Icon(
                                                imageVector = item.icon,
                                                contentDescription = item.label,
                                            )
                                        },
                                        label = {
                                            Text(
                                                text = item.label,
                                                style = MaterialTheme.typography.labelSmall,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis,
                                            )
                                        },
                                        colors = NavigationBarItemDefaults.colors(
                                            selectedIconColor = palette.brass,
                                            selectedTextColor = palette.sea,
                                            indicatorColor = palette.goldWash,
                                            unselectedIconColor = palette.muted,
                                            unselectedTextColor = palette.muted,
                                        ),
                                        modifier = Modifier.testTag(item.testTag),
                                    )
                                }
                            }
                        }
                    },
                ) { innerPadding ->
                    NauticalChartSurface(
                        modifier = Modifier.padding(innerPadding),
                    ) {
                        Row(modifier = Modifier.fillMaxSize()) {
                            if (useNavigationRail) {
                                NavigationRail(
                                    containerColor = palette.card.copy(alpha = 0.94f),
                                    contentColor = palette.ink,
                                    modifier = Modifier.fillMaxHeight(),
                                ) {
                                    navItems.forEach { item ->
                                        val selected = item.matchesRoute(currentRoute)
                                        NavigationRailItem(
                                            selected = selected,
                                            onClick = { navigateTopLevel(item.route) },
                                            icon = {
                                                Icon(
                                                    imageVector = item.icon,
                                                    contentDescription = item.label,
                                                )
                                            },
                                            label = {
                                                Text(
                                                    text = item.label,
                                                    style = MaterialTheme.typography.labelSmall,
                                                    maxLines = 1,
                                                    overflow = TextOverflow.Ellipsis,
                                                )
                                            },
                                            colors = NavigationRailItemDefaults.colors(
                                                selectedIconColor = palette.brass,
                                                selectedTextColor = palette.sea,
                                                indicatorColor = palette.goldWash,
                                                unselectedIconColor = palette.muted,
                                                unselectedTextColor = palette.muted,
                                            ),
                                            modifier = Modifier.testTag(item.testTag),
                                        )
                                    }
                                }
                            }

                            Box(modifier = Modifier.weight(1f).fillMaxHeight()) {
                                NavHost(
                                    navController = navController,
                                    startDestination = MaritimeRoutes.HOME,
                                    enterTransition = { fadeIn(animationSpec = tween(220)) },
                                    exitTransition = { fadeOut(animationSpec = tween(180)) },
                                ) {
                                    composable(MaritimeRoutes.HOME) {
                                        HomeScreen(
                                            strings = strings,
                                            onNavigate = { route ->
                                                when (route) {
                                                    MaritimeRoutes.NEWS,
                                                    MaritimeRoutes.ABOUT,
                                                    MaritimeRoutes.HISTORY,
                                                    MaritimeRoutes.COURSES -> navigateTopLevel(route)
                                                    else -> navController.navigate(route) {
                                                        launchSingleTop = true
                                                    }
                                                }
                                            },
                                        )
                                    }

                                    composable(MaritimeRoutes.NEWS) {
                                        NewsScreen(
                                            language = language,
                                            strings = strings,
                                        )
                                    }

                                    composable(MaritimeRoutes.ABOUT) {
                                        AboutScreen(
                                            language = language,
                                            strings = strings,
                                            onOpenPillar = { pillar ->
                                                navController.navigate(MaritimeRoutes.aboutDetail(pillar.name))
                                            },
                                            onOpenOrgChart = {
                                                navController.navigate(MaritimeRoutes.ORG_CHART) {
                                                    launchSingleTop = true
                                                }
                                            },
                                        )
                                    }

                                    composable(
                                        route = MaritimeRoutes.ABOUT_DETAIL,
                                        arguments = listOf(navArgument("pillarId") { type = NavType.StringType }),
                                    ) { entry ->
                                        val pillarName = entry.arguments?.getString("pillarId")
                                        val pillar = AboutPillarId.entries.firstOrNull { it.name == pillarName }
                                            ?: AboutPillarId.MISSION
                                        AboutDetailScreen(
                                            pillarId = pillar,
                                            language = language,
                                            strings = strings,
                                            onBack = { navController.popBackStack() },
                                        )
                                    }

                                    composable(MaritimeRoutes.ORG_CHART) {
                                        OrgChartScreen(
                                            language = language,
                                            strings = strings,
                                            onOpenProfile = { memberId ->
                                                navController.navigate(MaritimeRoutes.orgProfile(memberId))
                                            },
                                            onOpenGrouping = {
                                                navController.navigate(MaritimeRoutes.ORG_GROUPING)
                                            },
                                        )
                                    }

                                    composable(MaritimeRoutes.ORG_GROUPING) {
                                        GroupingScreen(
                                            language = language,
                                            strings = strings,
                                            onBack = { navController.popBackStack() },
                                            onOpenProfile = { memberId ->
                                                navController.navigate(MaritimeRoutes.orgProfile(memberId))
                                            },
                                        )
                                    }

                                    composable(
                                        route = MaritimeRoutes.ORG_PROFILE,
                                        arguments = listOf(navArgument("memberId") { type = NavType.StringType }),
                                    ) { entry ->
                                        val memberId = entry.arguments?.getString("memberId") ?: "presidencia"
                                        OrgProfileScreen(
                                            memberId = memberId,
                                            language = language,
                                            strings = strings,
                                            onBack = { navController.popBackStack() },
                                        )
                                    }

                                    composable(MaritimeRoutes.HISTORY) {
                                        HistoryScreen(
                                            language = language,
                                            strings = strings,
                                        )
                                    }

                                    composable(MaritimeRoutes.COURSES) {
                                        CoursesScreen(
                                            language = language,
                                            strings = strings,
                                            onOpenCourse = { courseId ->
                                                navController.navigate(MaritimeRoutes.courseDetail(courseId))
                                            },
                                        )
                                    }

                                    composable(
                                        route = MaritimeRoutes.COURSE_DETAIL,
                                        arguments = listOf(navArgument("courseId") { type = NavType.StringType }),
                                    ) { entry ->
                                        val courseId = entry.arguments?.getString("courseId") ?: "alfa"
                                        CourseDetailScreen(
                                            courseId = courseId,
                                            language = language,
                                            strings = strings,
                                            onBack = { navController.popBackStack() },
                                        )
                                    }

                                    composable(MaritimeRoutes.MEMBERS) {
                                        MembersScreen(
                                            strings = strings,
                                            loginState = loginState,
                                            onUsernameChange = viewModel::updateLoginUsername,
                                            onPasswordChange = viewModel::updateLoginPassword,
                                            onTogglePasswordVisibility = viewModel::toggleLoginPasswordVisibility,
                                            onSubmitLogin = { viewModel.submitLogin(strings) },
                                        )
                                    }

                                    composable(MaritimeRoutes.ADMISSION) {
                                        AdmissionScreen(
                                            strings = strings,
                                            formState = admissionState,
                                            onFullNameChange = viewModel::updateFullName,
                                            onEmailChange = viewModel::updateEmail,
                                            onNationalIdChange = viewModel::updateNationalId,
                                            onAgeChange = viewModel::updateAge,
                                            onOriginChange = viewModel::updateOrigin,
                                            onSemesterChange = viewModel::updateSemester,
                                            onMajorChange = viewModel::updateMajorKey,
                                            onMotivationChange = viewModel::updateMotivationLetter,
                                            onAttachmentChange = viewModel::setAttachment,
                                            onSubmit = { viewModel.submitAdmission(strings) },
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

private fun sectionTitleForRoute(route: String, strings: MaritimeStrings): String = when {
    route == MaritimeRoutes.NEWS -> strings.navNews
    route == MaritimeRoutes.ABOUT || route.startsWith("nosotros/") -> strings.navAbout
    route == MaritimeRoutes.ORG_CHART || route == MaritimeRoutes.ORG_GROUPING || route.startsWith("perfil/") -> strings.navOrgChart
    route == MaritimeRoutes.HISTORY -> strings.navHistory
    route == MaritimeRoutes.COURSES || route.startsWith("curso/") -> strings.navCourses
    route == MaritimeRoutes.MEMBERS -> strings.memberZoneTitle
    route == MaritimeRoutes.ADMISSION -> strings.admissionTitle
    else -> strings.headerTagline
}
