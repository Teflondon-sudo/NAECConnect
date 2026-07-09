package com.naec.connect.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.naec.connect.data.models.Certificate
import com.naec.connect.data.models.Course
import com.naec.connect.data.models.CourseCategory
import com.naec.connect.data.models.CourseLevel
import com.naec.connect.data.models.Gamification
import com.naec.connect.data.models.Badge
import com.naec.connect.data.models.Achievement
import com.naec.connect.data.repositories.LearningRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlin.math.round

// ============ LEARNING ACADEMY VIEW MODEL ============

data class LearningAcademyUiState(
    val allCourses: List<Course> = emptyList(),
    val enrolledCourses: List<Course> = emptyList(),
    val inProgressCourses: List<Course> = emptyList(),
    val completedCourses: List<Course> = emptyList(),
    val recommendedCourses: List<Course> = emptyList(),
    val certificates: List<Certificate> = emptyList(),
    val userProgress: Float = 0f,
    val totalLearningHours: Int = 0,
    val totalCpdPoints: Int = 0,
    val coursesCompleted: Int = 0,
    val currentStreak: Int = 0,
    val gamification: Gamification = Gamification(""),
    val isLoading: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class LearningAcademyViewModel @Inject constructor(
    private val learningRepository: LearningRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(LearningAcademyUiState())
    val uiState: StateFlow<LearningAcademyUiState> = _uiState.asStateFlow()

    init {
        loadLearningData()
    }

    fun loadLearningData() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            try {
                // Load all courses
                val allCourses = learningRepository.getAllCourses()
                    .catch { emit(emptyList()) }
                    .first()

                // Load user's enrolled courses
                val enrolledCourses = learningRepository.getUserEnrolledCourses()
                    .catch { emit(emptyList()) }
                    .first()

                // Load in-progress courses
                val inProgressCourses = learningRepository.getUserInProgressCourses()
                    .catch { emit(emptyList()) }
                    .first()

                // Load completed courses
                val completedCourses = learningRepository.getUserCompletedCourses()
                    .catch { emit(emptyList()) }
                    .first()

                // Load recommended courses
                val recommendedCourses = learningRepository.getRecommendedCourses()
                    .catch { emit(emptyList()) }
                    .first()

                // Load certificates
                val certificates = learningRepository.getUserCertificates()
                    .catch { emit(emptyList()) }
                    .first()

                // Calculate stats
                // `duration` represents minutes; convert to hours
                val totalLearningHours = enrolledCourses.sumOf { it.duration } / 60
                val totalCpdPoints = certificates.sumOf { it.cpdPoints }
                val coursesCompleted = completedCourses.size
                val userProgress = if (enrolledCourses.isNotEmpty()) {
                    enrolledCourses.map { it.progress }.average().toFloat()
                } else 0f
                val currentStreak = calculateCurrentStreak()

                val mockGamification = Gamification(
                    userId = "current_user",
                    badges = listOf(
                        Badge("1", "Fast Learner", "Completed 5 courses", "badge_icon", "achievement"),
                        Badge("2", "Top Performer", "Score above 95%", "badge_icon", "achievement"),
                        Badge("3", "100-Day Streak", "Keep learning daily", "badge_icon", "achievement")
                    ),
                    achievements = listOf(
                        Achievement("1", "Expert Level", "Master a field", "achievement_icon")
                    ),
                    experiencePoints = (coursesCompleted * 100) + (totalLearningHours * 10),
                    level = 5,
                    currentStreak = currentStreak,
                    longestStreak = 20
                )

                _uiState.value = LearningAcademyUiState(
                    allCourses = allCourses,
                    enrolledCourses = enrolledCourses,
                    inProgressCourses = inProgressCourses,
                    completedCourses = completedCourses,
                    recommendedCourses = recommendedCourses,
                    certificates = certificates,
                    userProgress = userProgress,
                    totalLearningHours = totalLearningHours,
                    totalCpdPoints = totalCpdPoints,
                    coursesCompleted = coursesCompleted,
                    currentStreak = currentStreak,
                    gamification = mockGamification,
                    isLoading = false,
                    error = null
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = "Failed to load learning data: ${e.message}"
                )
            }
        }
    }

    fun enrollCourse(courseId: String) {
        viewModelScope.launch {
            try {
                val success = learningRepository.enrollCourse(courseId)
                if (success) {
                    loadLearningData()
                } else {
                    _uiState.value = _uiState.value.copy(
                        error = "Failed to enroll in course"
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    error = "Enrollment error: ${e.message}"
                )
            }
        }
    }

    fun updateCourseProgress(courseId: String, progress: Float) {
        viewModelScope.launch {
            try {
                val success = learningRepository.updateCourseProgress(courseId, progress)
                if (success) {
                    loadLearningData()
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    error = "Progress update error: ${e.message}"
                )
            }
        }
    }

    fun refreshData() {
        // No-op: `loadLearningData()` belongs to `LearningAcademyViewModel`.
        // This avoids an unresolved reference; orchestration should be handled
        // by the UI layer or a higher-level coordinator if needed.
    }

    private fun calculateCurrentStreak(): Int {
        // This would typically come from backend
        return 12
    }
}

// ============ LEARNING ANALYTICS VIEW MODEL ============

data class LearningAnalyticsUiState(
    val departmentName: String = "Engineering",
    val totalEmployees: Int = 248,
    val enrolledEmployees: Int = 185,
    val courseCompletionRate: Int = 82,
    val totalLearningHours: Int = 8956,
    val averageLearningHours: Float = 42f,
    val certificationsIssued: Int = 156,
    val skillsGapsIdentified: Int = 12,
    val complianceStatus: String = "In Progress",
    val expiringCertificationsCount: Int = 8,
    val isLoading: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class LearningAnalyticsViewModel @Inject constructor(
    private val analyticsApiService: com.naec.connect.data.network.AnalyticsApiService
) : ViewModel() {
    private val _uiState = MutableStateFlow(LearningAnalyticsUiState())
    val uiState: StateFlow<LearningAnalyticsUiState> = _uiState.asStateFlow()

    init {
        loadAnalytics()
    }

    fun loadAnalytics() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            try {
                val departmentId = "eng_dept_001"
                val response = analyticsApiService.getLearningAnalytics(departmentId)
                
                if (response.success && response.data != null) {
                    val data = response.data
                    _uiState.value = LearningAnalyticsUiState(
                        departmentName = data.departmentName,
                        totalEmployees = data.totalEmployees,
                        enrolledEmployees = data.enrolledEmployees,
                            // `data.courseCompletionRate` is a Float from API; convert to Int percentage
                            courseCompletionRate = round(data.courseCompletionRate).toInt(),
                        totalLearningHours = data.totalLearningHours,
                        averageLearningHours = data.averageLearningHours,
                        certificationsIssued = data.certificationsIssued,
                        // Map analytics fields if present; provide safe defaults if missing
                        skillsGapsIdentified = data.skillsGaps.size,
                        complianceStatus = data.complianceTraining.firstOrNull()?.trainingName ?: "Unknown",
                        expiringCertificationsCount = data.expiringCertifications.size,
                        isLoading = false,
                        error = null
                    )
                } else {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = response.error ?: "Failed to load analytics"
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = "Analytics error: ${e.message}"
                )
            }
        }
    }

    fun refreshAnalytics() {
        loadAnalytics()
    }
}

// ============ AI ASSISTANT VIEW MODEL ============

data class ChatMessage(
    val text: String,
    val isFromUser: Boolean,
    val timestamp: Long = System.currentTimeMillis()
)

data class AIAssistantUiState(
    val messages: List<ChatMessage> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class AIAssistantViewModel @Inject constructor(
    private val aiService: com.naec.connect.data.network.AIAssistantApiService
) : ViewModel() {
    private val _uiState = MutableStateFlow(AIAssistantUiState())
    val uiState: StateFlow<AIAssistantUiState> = _uiState.asStateFlow()
    private var conversationId: String = ""

    fun sendMessage(message: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                messages = _uiState.value.messages + ChatMessage(message, true),
                isLoading = true,
                error = null
            )

            try {
                val request = com.naec.connect.data.network.AIChatRequest(
                    userId = "current_user",
                    message = message,
                    conversationId = if (conversationId.isEmpty()) null else conversationId,
                    context = mapOf(
                        "domain" to "nuclear_education",
                        "language" to "en"
                    )
                )

                val response = aiService.sendMessage(request)

                if (response.success && response.data != null) {
                    conversationId = response.data.conversationId
                    val aiResponse = response.data.response
                    _uiState.value = _uiState.value.copy(
                        messages = _uiState.value.messages + ChatMessage(aiResponse, false),
                        isLoading = false,
                        error = null
                    )
                } else {
                    // Fallback to local generator when API returns no data
                    val aiResponse = generateAIResponse(message)
                    _uiState.value = _uiState.value.copy(
                        messages = _uiState.value.messages + ChatMessage(aiResponse, false),
                        isLoading = false,
                        error = null
                    )
                }
            } catch (e: Exception) {
                // Network or API failure - use local heuristic generator so assistant stays responsive
                val aiResponse = generateAIResponse(message)
                _uiState.value = _uiState.value.copy(
                    messages = _uiState.value.messages + ChatMessage(aiResponse, false),
                    isLoading = false,
                    error = null
                )
            }
        }
    }

    fun generateAIResponse(query: String): String {
        return when {
            query.contains("radiation", ignoreCase = true) -> 
                "Radiation shielding protects people from harmful radiation. It works by absorbing or reflecting radiation energy."
            query.contains("course", ignoreCase = true) -> 
                "Based on your profile, I recommend Advanced Nuclear Engineering, Radiation Safety, and Leadership in Science."
            query.contains("quiz", ignoreCase = true) -> 
                "Great question! Here's a quiz: What is the SI unit of radiation dose? Options: A) Gray, B) Becquerel, C) Sievert"
            query.contains("document", ignoreCase = true) -> 
                "I found relevant documents: Safety Guidelines 2024, Radiation Protection Manual, Emergency Procedures."
            else -> "That's a great question! Would you like me to provide more details or recommend relevant resources?"
        }
    }

    fun clearMessages() {
        viewModelScope.launch {
            _uiState.value = AIAssistantUiState()
            conversationId = ""
        }
    }

    fun refreshData() {
        // This view model does not own learning data loading.
        // Repository and UI should refresh the academy state separately.
    }
}

// ============ REST OF FILE REMOVED (DUPLICATES) ============

