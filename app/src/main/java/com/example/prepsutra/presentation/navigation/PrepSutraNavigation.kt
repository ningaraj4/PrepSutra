package com.example.prepsutra.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.prepsutra.presentation.auth.AuthViewModel
import com.example.prepsutra.presentation.auth.LoginScreen
import com.example.prepsutra.presentation.auth.RegisterScreen
import com.example.prepsutra.presentation.dashboard.DashboardScreen
import com.example.prepsutra.presentation.quiz.QuizScreen
import com.example.prepsutra.presentation.quiz.EnhancedQuizScreen
import com.example.prepsutra.presentation.profile.ProfileScreen
import com.example.prepsutra.presentation.mocktest.MockTestScreen
import com.example.prepsutra.presentation.studyplanner.StudyPlannerScreen
import com.example.prepsutra.presentation.news.NewsScreen
import com.example.prepsutra.presentation.pyq.PYQAnalyzerScreen
import com.example.prepsutra.presentation.leaderboard.LeaderboardScreen
import com.example.prepsutra.presentation.resources.ResourcesScreen

@Composable
fun PrepSutraNavigation(
    navController: NavHostController = rememberNavController(),
    authViewModel: AuthViewModel = hiltViewModel()
) {
    val currentUser by authViewModel.currentUser.collectAsState()
    
    val startDestination = if (currentUser?.isLoggedIn == true) {
        Screen.Dashboard.route
    } else {
        Screen.Login.route
    }

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        // Authentication screens
        composable(Screen.Login.route) {
            LoginScreen(
                onNavigateToRegister = {
                    navController.navigate(Screen.Register.route)
                },
                onNavigateToHome = {
                    navController.navigate(Screen.Dashboard.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }
        
        composable(Screen.Register.route) {
            RegisterScreen(
                onNavigateToLogin = {
                    navController.popBackStack()
                },
                onNavigateToHome = {
                    navController.navigate(Screen.Dashboard.route) {
                        popUpTo(Screen.Register.route) { inclusive = true }
                    }
                }
            )
        }
        
        // Main app screens
        composable(Screen.Dashboard.route) {
            DashboardScreen(
                onNavigateToQuiz = { categoryId ->
                    navController.navigate("${Screen.Quiz.route}/$categoryId")
                },
                onNavigateToProfile = {
                    navController.navigate(Screen.Profile.route)
                },
                onLogout = {
                    authViewModel.logout()
                    navController.navigate(Screen.Login.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
        
        composable(
            route = "quiz/{categoryId}",
            arguments = listOf(navArgument("categoryId") { type = NavType.StringType })
        ) { backStackEntry ->
            val categoryId = backStackEntry.arguments?.getString("categoryId") ?: ""
            EnhancedQuizScreen(
                categoryId = categoryId,
                onNavigateBack = { navController.popBackStack() }
            )
        }
        
        composable(Screen.Profile.route) {
            ProfileScreen(
                onNavigateBack = {
                    navController.popBackStack()
                },
                onLogout = {
                    authViewModel.logout()
                    navController.navigate(Screen.Login.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
        
        composable(Screen.MockTest.route) {
            MockTestScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToTest = { testId ->
                    navController.navigate("mock_test_attempt/$testId")
                }
            )
        }
        
        composable(Screen.StudyPlanner.route) {
            StudyPlannerScreen(
                onNavigateBack = { navController.popBackStack() },
                onCreatePlan = { navController.navigate("create_study_plan") }
            )
        }
        
        composable(Screen.News.route) {
            NewsScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToArticle = { articleId ->
                    navController.navigate("news_article/$articleId")
                }
            )
        }
        
        composable(Screen.PYQAnalyzer.route) {
            PYQAnalyzerScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToQuestion = { questionId ->
                    navController.navigate("pyq_question/$questionId")
                }
            )
        }
        
        composable(Screen.Leaderboard.route) {
            LeaderboardScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
        
        composable(Screen.Resources.route) {
            ResourcesScreen(
                onNavigateBack = { navController.popBackStack() },
                onUploadResource = { navController.navigate("upload_resource") },
                onOpenResource = { resourceId ->
                    navController.navigate("resource_viewer/$resourceId")
                }
            )
        }
    }
}

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Register : Screen("register")
    object Dashboard : Screen("dashboard")
    object Quiz : Screen("quiz")
    object Profile : Screen("profile")
    object MockTest : Screen("mock_test")
    object StudyPlanner : Screen("study_planner")
    object News : Screen("news")
    object PYQAnalyzer : Screen("pyq_analyzer")
    object Leaderboard : Screen("leaderboard")
    object Resources : Screen("resources")
}
