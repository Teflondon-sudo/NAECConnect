package com.naec.connect.navigation

sealed class Screen(val route: String) {
    // Authentication Screens
    data object Splash : Screen("splash")
    data object Welcome : Screen("welcome")
    data object Login : Screen("login")
    data object SignUp : Screen("sign_up")
    data object FingerprintLogin : Screen("fingerprint_login")
    data object FaceIdLogin : Screen("face_id_login")
    data object OtpVerification : Screen("otp_verification")
    data object ForgotPassword : Screen("forgot_password")
    data object TwoFactorAuth : Screen("2fa")
    data object SecurityVerification : Screen("security_verification")

    // Main Screens
    data object Home : Screen("home")
    data object Messages : Screen("messages")
    data object Projects : Screen("projects")
    data object Notifications : Screen("notifications")
    data object Profile : Screen("profile")
    data object Meetings : Screen("meetings")
    data object Documents : Screen("documents")
    data object Directory : Screen("directory")

    // E-Learning Academy Module (Phase 2)
    data object ELearningAcademy : Screen("elearning_academy")
    data object CourseDetail : Screen("course_detail/{courseId}")
    data object LessonView : Screen("lesson_view/{lessonId}")
    data object QuizScreen : Screen("quiz/{quizId}")
    data object CourseCatalog : Screen("course_catalog")
    data object CertificationsView : Screen("certifications")
    data object ProgressTracking : Screen("progress_tracking")
    data object Leaderboard : Screen("leaderboard")

    // Digital E-Library (Phase 2)
    data object DigitalLibrary : Screen("digital_library")
    data object DocumentReader : Screen("document_reader/{documentId}")
    data object LibrarySearch : Screen("library_search")

    // HR Module (Phase 3)
    data object Leave : Screen("leave")
    data object Assets : Screen("assets")
    data object ApprovalQueue : Screen("approvals")

    // Research & Analytics (Phase 4)
    data object Training : Screen("training")
    data object Emergency : Screen("emergency")
    data object LearningAnalytics : Screen("learning_analytics")

    // AI & Support
    data object AIAssistant : Screen("ai_assistant")
    data object HelpDesk : Screen("help_desk")
}
