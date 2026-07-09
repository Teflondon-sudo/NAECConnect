package com.naec.connect.data.network

import kotlinx.serialization.Serializable

// ============ E-LEARNING API MODELS ============

@Serializable
data class CourseListResponse(
    val courses: List<CourseDto>,
    val total: Int,
    val page: Int,
    val pageSize: Int
)

@Serializable
data class CourseDto(
    val id: String,
    val title: String,
    val description: String,
    val category: String,
    val instructorId: String,
    val instructorName: String,
    val level: String,
    val duration: Int,
    val totalLessons: Int,
    val thumbnailUrl: String? = null,
    val isMandatory: Boolean = false,
    val rating: Float = 0f,
    val enrolledCount: Int = 0
)

@Serializable
data class CourseDetailResponse(
    val course: CourseDto,
    val lessons: List<LessonDto>,
    val userProgress: Float,
    val isEnrolled: Boolean,
    val certificate: CertificateDto? = null
)

@Serializable
data class LessonDto(
    val id: String,
    val courseId: String,
    val title: String,
    val description: String,
    val order: Int,
    val contentType: String,
    val contentUrl: String,
    val duration: Int,
    val isCompleted: Boolean = false,
    val resources: List<String> = emptyList()
)

@Serializable
data class QuizDto(
    val id: String,
    val lessonId: String,
    val title: String,
    val questions: List<QuizQuestionDto>,
    val passingScore: Float = 0.7f,
    val timeLimit: Int? = null,
    val allowRetakes: Boolean = true
)

@Serializable
data class QuizQuestionDto(
    val id: String,
    val question: String,
    val options: List<String>,
    val correctAnswerIndex: Int,
    val explanation: String? = null
)

@Serializable
data class QuizSubmissionRequest(
    val quizId: String,
    val answers: List<Int>,
    val timeSpent: Int
)

@Serializable
data class QuizResultResponse(
    val quizId: String,
    val score: Float,
    val passed: Boolean,
    val feedback: String? = null,
    val correctAnswers: List<Int>
)

@Serializable
data class EnrollCourseRequest(
    val courseId: String
)

@Serializable
data class EnrollCourseResponse(
    val success: Boolean,
    val message: String,
    val enrolledDate: Long? = null
)

@Serializable
data class UpdateProgressRequest(
    val courseId: String,
    val lessonId: String,
    val progress: Float,
    val completedLessons: Int
)

@Serializable
data class CertificateDto(
    val id: String,
    val courseId: String,
    val courseName: String,
    val issuedDate: Long,
    val expiryDate: Long? = null,
    val cpdPoints: Int,
    val certificateNumber: String,
    val qrCode: String,
    val verificationUrl: String
)

@Serializable
data class CertificateGenerationRequest(
    val courseId: String
)

@Serializable
data class CertificateListResponse(
    val certificates: List<CertificateDto>,
    val total: Int
)

@Serializable
data class LearningTranscriptResponse(
    val userId: String,
    val userName: String,
    val totalCoursesCompleted: Int,
    val totalLearningHours: Int,
    val totalCpdPoints: Int,
    val averageScore: Float,
    val certificatesEarned: Int,
    val completedCourses: List<CompletedCourseDto>,
    val currentStreak: Int,
    val longestStreak: Int
)

@Serializable
data class CompletedCourseDto(
    val courseId: String,
    val courseName: String,
    val completionDate: Long,
    val score: Float,
    val certificateId: String? = null
)

// ============ LIBRARY API MODELS ============

@Serializable
data class DocumentListResponse(
    val documents: List<DocumentDto>,
    val total: Int,
    val page: Int,
    val pageSize: Int
)

@Serializable
data class DocumentDto(
    val id: String,
    val title: String,
    val author: String,
    val category: String,
    val fileUrl: String,
    val fileType: String,
    val fileSize: Long,
    val uploadDate: Long,
    val totalPages: Int? = null,
    val isBookmarked: Boolean = false
)

@Serializable
data class DocumentDetailResponse(
    val document: DocumentDto,
    val content: String? = null,
    val isBookmarked: Boolean,
    val readingProgress: Float,
    val currentPage: Int? = null,
    val lastReadDate: Long? = null,
    val notes: List<DocumentNoteDto> = emptyList(),
    val highlights: List<TextHighlightDto> = emptyList()
)

@Serializable
data class DocumentNoteDto(
    val id: String,
    val pageNumber: Int? = null,
    val content: String,
    val createdDate: Long
)

@Serializable
data class TextHighlightDto(
    val id: String,
    val text: String,
    val pageNumber: Int? = null,
    val color: String,
    val createdDate: Long
)

@Serializable
data class DocumentSearchRequest(
    val query: String,
    val category: String? = null,
    val page: Int = 1,
    val pageSize: Int = 20
)

@Serializable
data class DocumentSearchResponse(
    val results: List<DocumentDto>,
    val total: Int,
    val query: String
)

@Serializable
data class BookmarkRequest(
    val documentId: String,
    val isBookmarked: Boolean
)

@Serializable
data class UpdateReadingProgressRequest(
    val documentId: String,
    val progress: Float,
    val currentPage: Int? = null
)

@Serializable
data class AddNoteRequest(
    val documentId: String,
    val content: String,
    val pageNumber: Int? = null
)

@Serializable
data class ReadingStatisticsResponse(
    val totalDocumentsRead: Int,
    val totalReadingHours: Int,
    val averageReadingTime: Int,
    val favoriteCategories: List<String>,
    val recentlyRead: List<String>
)

// ============ ANALYTICS API MODELS ============

@Serializable
data class LearningAnalyticsResponse(
    val departmentId: String,
    val departmentName: String,
    val totalEmployees: Int,
    val enrolledEmployees: Int,
    val courseCompletionRate: Float,
    val departmentParticipation: Float,
    val totalLearningHours: Int,
    val averageLearningHours: Float,
    val certificationsIssued: Int,
    val skillsGaps: List<SkillGapDto>,
    val complianceTraining: List<ComplianceTrainingDto>,
    val expiringCertifications: List<ExpiringCertificationDto>
)

@Serializable
data class SkillGapDto(
    val skill: String,
    val requiredLevel: String,
    val currentLevel: String,
    val affectedEmployees: Int,
    val recommendedTraining: String
)

@Serializable
data class ComplianceTrainingDto(
    val trainingId: String,
    val trainingName: String,
    val mandatoryFor: String,
    val completionRate: Float,
    val completed: Int,
    val notCompleted: Int
)

@Serializable
data class ExpiringCertificationDto(
    val certificateId: String,
    val certificateName: String,
    val employeeId: String,
    val employeeName: String,
    val expiryDate: Long,
    val daysUntilExpiry: Int
)

@Serializable
data class DepartmentAnalyticsRequest(
    val departmentId: String,
    val startDate: Long? = null,
    val endDate: Long? = null
)

// ============ GAMIFICATION API MODELS ============

@Serializable
data class GamificationResponse(
    val userId: String,
    val experiencePoints: Int,
    val level: Int,
    val nextLevelThreshold: Int,
    val badges: List<BadgeDto>,
    val currentStreak: Int,
    val longestStreak: Int,
    val achievements: List<AchievementDto>
)

@Serializable
data class BadgeDto(
    val id: String,
    val name: String,
    val description: String,
    val icon: String,
    val category: String,
    val earnedDate: Long? = null
)

@Serializable
data class AchievementDto(
    val id: String,
    val title: String,
    val description: String,
    val icon: String,
    val earnedDate: Long? = null,
    val progress: Int? = null,
    val maxProgress: Int? = null
)

@Serializable
data class LeaderboardResponse(
    val entries: List<LeaderboardEntryDto>,
    val userRank: Int,
    val period: String // "weekly", "monthly", "all_time"
)

@Serializable
data class LeaderboardEntryDto(
    val rank: Int,
    val userId: String,
    val userName: String,
    val department: String,
    val experiencePoints: Int,
    val level: Int,
    val coursesCompleted: Int,
    val isCurrentUser: Boolean = false
)

// ============ COMMON RESPONSE WRAPPERS ============

@Serializable
data class ApiDataResponse<T>(
    val success: Boolean,
    val data: T? = null,
    val message: String? = null,
    val timestamp: Long = System.currentTimeMillis()
)

@Serializable
data class ApiPaginatedResponse<T>(
    val success: Boolean,
    val data: List<T>,
    val pagination: PaginationInfo,
    val message: String? = null
)

@Serializable
data class PaginationInfo(
    val currentPage: Int,
    val pageSize: Int,
    val totalItems: Int,
    val totalPages: Int,
    val hasNextPage: Boolean,
    val hasPreviousPage: Boolean
)

@Serializable
data class ApiErrorResponse(
    val success: Boolean = false,
    val error: ErrorDetails,
    val timestamp: Long = System.currentTimeMillis()
)

@Serializable
data class ErrorDetails(
    val code: String,
    val message: String,
    val details: String? = null
)

// ============ REQUEST ENVELOPES ============

@Serializable
data class BaseRequest(
    val timestamp: Long = System.currentTimeMillis(),
    val version: String = "1.0"
)

@Serializable
data class BatchCourseEnrollmentRequest(
    val courseIds: List<String>,
    val enrollmentStartDate: Long? = null
)

@Serializable
data class BulkProgressUpdateRequest(
    val updates: List<ProgressUpdate>
)

@Serializable
data class ProgressUpdate(
    val courseId: String,
    val lessonId: String,
    val progress: Float
)
