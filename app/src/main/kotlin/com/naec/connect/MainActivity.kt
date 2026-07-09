package com.naec.connect

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.naec.connect.navigation.Screen
import com.naec.connect.ui.screens.ai.AIAssistantScreen
import com.naec.connect.ui.screens.approvals.ApprovalQueueScreen
import com.naec.connect.ui.screens.auth.LoginScreenWithViewModel
import com.naec.connect.ui.screens.auth.SignUpScreen
import com.naec.connect.ui.screens.documents.DocumentsScreen
import com.naec.connect.ui.screens.elearning.ELearningAcademyScreen
import com.naec.connect.ui.screens.help.HelpDeskScreen
import com.naec.connect.ui.screens.home.HomeScreen
import com.naec.connect.ui.screens.library.DigitalLibraryScreen
import com.naec.connect.ui.screens.library.DocumentReaderScreen
import com.naec.connect.ui.screens.library.LibrarySearchScreen
import com.naec.connect.ui.screens.messages.MessagesScreen
import com.naec.connect.ui.screens.notifications.NotificationsScreen
import com.naec.connect.ui.screens.profile.ProfileScreen
import com.naec.connect.ui.screens.projects.ProjectsScreen
import com.naec.connect.ui.screens.meetings.MeetingsScreen
import com.naec.connect.ui.screens.analytics.LearningAnalyticsScreen
import com.naec.connect.ui.screens.welcome.WelcomeScreen
import com.naec.connect.ui.theme.NAECConnectTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NAECConnectTheme {
                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    val navController = rememberNavController()

                    val homeScreen: @Composable () -> Unit = {
                        HomeScreen(
                            onNavigateToMessages = { navController.navigate(Screen.Messages.route) },
                            onNavigateToProjects = { navController.navigate(Screen.Projects.route) },
                            onNavigateToNotifications = { navController.navigate(Screen.Notifications.route) },
                            onNavigateToProfile = { navController.navigate(Screen.Profile.route) },
                            onNavigateToMeetings = { navController.navigate(Screen.Meetings.route) },
                            onNavigateToElearning = { navController.navigate(Screen.ELearningAcademy.route) },
                            onNavigateToLibrary = { navController.navigate(Screen.DigitalLibrary.route) },
                            onNavigateToLearningAnalytics = { navController.navigate(Screen.LearningAnalytics.route) },
                            onNavigateToAIAssistant = { navController.navigate(Screen.AIAssistant.route) },
                            onNavigateToApprovalQueue = { navController.navigate(Screen.ApprovalQueue.route) },
                            onCreateNew = { navController.navigate(Screen.Projects.route) }
                        )
                    }

                    NavHost(
                        navController = navController,
                        startDestination = Screen.Welcome.route
                    ) {
                        composable(Screen.Welcome.route) {
                            WelcomeScreen(
                                onNavigateToLogin = {
                                    // Navigate to Login safely without removing the nav backstack to avoid crashes
                                    try {
                                        navController.navigate(Screen.Login.route)
                                    } catch (e: Exception) {
                                        // fallback: navigate without animation
                                        navController.navigate(Screen.Login.route)
                                    }
                                }
                            )
                        }
                        composable(Screen.Login.route) {
                            LoginScreenWithViewModel(
                                onNavigateToHome = {
                                    navController.navigate(Screen.Home.route) {
                                        popUpTo(Screen.Login.route) { inclusive = true }
                                    }
                                },
                                onNavigateToHelpDesk = {
                                    navController.navigate(Screen.HelpDesk.route)
                                },
                                onNavigateToSignUp = {
                                    navController.navigate(Screen.SignUp.route)
                                }
                            )
                        }
                        composable(Screen.SignUp.route) {
                            SignUpScreen(
                                onNavigateToHome = {
                                    navController.navigate(Screen.Home.route) {
                                        popUpTo(Screen.SignUp.route) { inclusive = true }
                                    }
                                },
                                onNavigateToLogin = {
                                    navController.navigate(Screen.Login.route) {
                                        popUpTo(Screen.SignUp.route) { inclusive = true }
                                    }
                                }
                            )
                        }
                        composable(Screen.Home.route) {
                            homeScreen()
                        }
                        composable(Screen.Messages.route) {
                            MessagesScreen()
                        }
                        composable(Screen.Projects.route) {
                            ProjectsScreen()
                        }
                        composable(Screen.Notifications.route) {
                            NotificationsScreen()
                        }
                        composable(Screen.Profile.route) {
                            ProfileScreen()
                        }
                        composable(Screen.Meetings.route) {
                            MeetingsScreen()
                        }
                        composable(Screen.Documents.route) {
                            DocumentsScreen()
                        }
                        composable(Screen.HelpDesk.route) {
                            HelpDeskScreen()
                        }
                        composable(Screen.ApprovalQueue.route) {
                            ApprovalQueueScreen()
                        }

                        // ============ E-LEARNING ACADEMY ROUTES ============
                        composable(Screen.ELearningAcademy.route) {
                            ELearningAcademyScreen()
                        }
                        composable(Screen.CourseDetail.route) {
                            homeScreen()
                        }
                        composable(Screen.LessonView.route) {
                            homeScreen()
                        }
                        composable(Screen.QuizScreen.route) {
                            homeScreen()
                        }
                        composable(Screen.CourseCatalog.route) {
                            homeScreen()
                        }
                        composable(Screen.CertificationsView.route) {
                            homeScreen()
                        }
                        composable(Screen.ProgressTracking.route) {
                            homeScreen()
                        }
                        composable(Screen.Leaderboard.route) {
                            homeScreen()
                        }

                        // ============ DIGITAL LIBRARY ROUTES ============
                        composable(Screen.DigitalLibrary.route) {
                            DigitalLibraryScreen(
                                onNavigateToLibrarySearch = {
                                    navController.navigate(Screen.LibrarySearch.route)
                                },
                                onNavigateToDocumentReader = { documentId ->
                                    navController.navigate("document_reader/$documentId")
                                }
                            )
                        }
                        composable(
                            Screen.DocumentReader.route,
                            arguments = listOf(navArgument("documentId") { type = NavType.StringType })
                        ) { backStackEntry ->
                            DocumentReaderScreen(
                                documentId = backStackEntry.arguments?.getString("documentId").orEmpty()
                            )
                        }
                        composable(Screen.LibrarySearch.route) {
                            LibrarySearchScreen()
                        }

                        // ============ ANALYTICS ROUTES ============
                        composable(Screen.LearningAnalytics.route) {
                            LearningAnalyticsScreen()
                        }

                        // ============ AI ASSISTANT ROUTES ============
                        composable(Screen.AIAssistant.route) {
                            AIAssistantScreen()
                        }
                    }
                }
            }
        }
    }
}
