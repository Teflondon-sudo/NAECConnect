package com.naec.connect.data.models

import kotlinx.serialization.Serializable

// ============ LEARNING MODELS ============

@Serializable
data class Course(
    val id: String,
    val title: String,
    val description: String,
    val category: CourseCategory,
    val instructorId: String,
    val instructorName: String,
    val level: CourseLevel = CourseLevel.INTERMEDIATE,
    val duration: Int, // in minutes
    val totalLessons: Int,
    val thumbnailUrl: String? = null,
    val isMandatory: Boolean = false,
    val progress: Float = 0f,
    val completedLessons: Int = 0,
    val rating: Float = 0f,
    val enrolledCount: Int = 0,
    val certificateId: String? = null,
    val createdDate: Long = System.currentTimeMillis(),
    val updatedDate: Long = System.currentTimeMillis()
)

enum class CourseCategory(val displayName: String) {
    RADIATION_SAFETY("Radiation Safety"),
    NUCLEAR_ENGINEERING("Nuclear Engineering"),
    ICT_TRAINING("ICT Training"),
    CYBERSECURITY("Cybersecurity"),
    ARTIFICIAL_INTELLIGENCE("Artificial Intelligence"),
    LEADERSHIP("Leadership"),
    HUMAN_RESOURCES("Human Resources"),
    PROCUREMENT("Procurement"),
    LABORATORY_PROCEDURES("Laboratory Procedures"),
    EMERGENCY_RESPONSE("Emergency Response"),
    RESEARCH_METHODOLOGY("Research Methodology"),
    PROJECT_MANAGEMENT("Project Management")
}

enum class CourseLevel {
    BEGINNER, INTERMEDIATE, ADVANCED, EXPERT
}

@Serializable
data class Lesson(
    val id: String,
    val courseId: String,
    val title: String,
    val description: String,
    val order: Int,
    val contentType: LessonContentType,
    val contentUrl: String,
    val duration: Int,
    val isCompleted: Boolean = false,
    val completionDate: Long? = null,
    val resources: List<String> = emptyList()
)

enum class LessonContentType {
    VIDEO, PDF, POWERPOINT, INTERACTIVE_QUIZ, ASSIGNMENT, 
    LIVE_CLASS, RECORDED_WEBINAR, VIRTUAL_LAB, CASE_STUDY
}

@Serializable
data class Certificate(
    val id: String,
    val courseId: String,
    val courseName: String,
    val userId: String,
    val userName: String,
    val issuedDate: Long,
    val expiryDate: Long? = null,
    val cpdPoints: Int = 0,
    val certificateNumber: String,
    val qrCode: String,
    val verificationUrl: String
)

@Serializable
data class Quiz(
    val id: String,
    val lessonId: String,
    val title: String,
    val questions: List<QuizQuestion>,
    val passingScore: Float = 0.7f,
    val timeLimit: Int? = null, // in minutes
    val allowRetakes: Boolean = true,
    val maxAttempts: Int? = null,
    val userScore: Float? = null,
    val userPassed: Boolean? = null
)

@Serializable
data class QuizQuestion(
    val id: String,
    val question: String,
    val options: List<String>,
    val correctAnswerIndex: Int,
    val explanation: String? = null
)

@Serializable
data class Assignment(
    val id: String,
    val lessonId: String,
    val title: String,
    val description: String,
    val dueDate: Long,
    val maxScore: Int = 100,
    val userScore: Int? = null,
    val submissionUrl: String? = null,
    val feedback: String? = null,
    val submittedDate: Long? = null,
    val isSubmitted: Boolean = false
)

@Serializable
data class LearningTranscript(
    val userId: String,
    val userName: String,
    val totalCoursesCompleted: Int,
    val totalLearningHours: Int,
    val totalCpdPoints: Int,
    val averageScore: Float,
    val certificatesEarned: Int,
    val completedCourses: List<CompletedCourseInfo>,
    val currentStreak: Int,
    val longestStreak: Int
)

@Serializable
data class CompletedCourseInfo(
    val courseId: String,
    val courseName: String,
    val completionDate: Long,
    val score: Float,
    val certificateId: String? = null
)

@Serializable
data class Gamification(
    val userId: String,
    val experiencePoints: Int = 0,
    val level: Int = 1,
    val badges: List<Badge> = emptyList(),
    val currentStreak: Int = 0,
    val longestStreak: Int = 0,
    val achievements: List<Achievement> = emptyList()
)

@Serializable
data class Badge(
    val id: String,
    val name: String,
    val description: String,
    val icon: String,
    val category: String,
    val earnedDate: Long? = null
)

@Serializable
data class Achievement(
    val id: String,
    val title: String,
    val description: String,
    val icon: String,
    val earnedDate: Long? = null
)

// ============ LIBRARY MODELS ============

@Serializable
data class LibraryDocument(
    val id: String,
    val title: String,
    val author: String,
    val category: LibraryCategory,
    val fileUrl: String,
    val fileType: String,
    val fileSize: Long,
    val uploadDate: Long,
    val isBookmarked: Boolean = false,
    val readingProgress: Float = 0f,
    val totalPages: Int? = null,
    val currentPage: Int? = null,
    val lastReadDate: Long? = null,
    val notes: List<DocumentNote> = emptyList(),
    val highlights: List<TextHighlight> = emptyList()
)

enum class LibraryCategory {
    NUCLEAR_RESEARCH, IAEA_PUBLICATIONS, TECHNICAL_MANUALS, 
    SAFETY_GUIDELINES, SOPS, JOURNALS, BOOKS, 
    CONFERENCE_PROCEEDINGS, THESES, REGULATIONS, 
    INTERNAL_DOCUMENTS, GOVERNMENT_POLICIES
}

@Serializable
data class DocumentNote(
    val id: String,
    val pageNumber: Int? = null,
    val content: String,
    val createdDate: Long
)

@Serializable
data class TextHighlight(
    val id: String,
    val text: String,
    val pageNumber: Int? = null,
    val color: String,
    val createdDate: Long
)

@Serializable
data class ReadingStatistics(
    val userId: String,
    val totalDocumentsRead: Int,
    val totalReadingHours: Int,
    val averageReadingTime: Int,
    val favoriteCategories: List<String>,
    val recentlyRead: List<String>
)

// ============ RESEARCH COLLABORATION ============

@Serializable
data class ResearchPaper(
    val id: String,
    val title: String,
    val authorIds: List<String>,
    val uploadDate: Long,
    val fileUrl: String,
    val abstract: String,
    val keywords: List<String>,
    val revisionHistory: List<PaperRevision> = emptyList(),
    val peerReviews: List<PeerReview> = emptyList(),
    val citations: Int = 0,
    val status: PaperStatus = PaperStatus.DRAFT
)

enum class PaperStatus {
    DRAFT, SUBMITTED_FOR_REVIEW, UNDER_REVIEW, ACCEPTED, PUBLISHED, ARCHIVED
}

@Serializable
data class PeerReview(
    val id: String,
    val reviewerId: String,
    val reviewerName: String,
    val rating: Int, // 1-5
    val feedback: String,
    val reviewDate: Long
)

@Serializable
data class PaperRevision(
    val revisionNumber: Int,
    val fileUrl: String,
    val uploadDate: Long,
    val changes: String? = null
)

// ============ SKILLS & COMPETENCY ============

@Serializable
data class SkillsMatrix(
    val userId: String,
    val userName: String,
    val department: String,
    val technicalSkills: List<Skill>,
    val certifications: List<String>,
    val publications: List<String>,
    val researchInterests: List<String>,
    val competencies: List<Competency>,
    val trainingRecommendations: List<String>
)

@Serializable
data class Skill(
    val name: String,
    val proficiencyLevel: ProficiencyLevel,
    val endorsements: Int = 0,
    val yearsOfExperience: Int? = null
)

enum class ProficiencyLevel {
    BEGINNER, INTERMEDIATE, ADVANCED, EXPERT
}

@Serializable
data class Competency(
    val id: String,
    val name: String,
    val level: ProficiencyLevel,
    val assessmentDate: Long? = null,
    val validUntil: Long? = null
)

// ============ ANALYTICS ============

@Serializable
data class LearningAnalytics(
    val departmentId: String,
    val departmentName: String,
    val totalEmployees: Int,
    val enrolledEmployees: Int,
    val courseCompletionRate: Float,
    val departmentParticipation: Float,
    val certificationStatus: Map<String, Int>,
    val totalLearningHours: Int,
    val averageLearningHours: Float,
    val skillsGaps: List<SkillGap>,
    val complianceTraining: List<ComplianceTraining>,
    val expiringCertifications: List<ExpiringCertification>
)

@Serializable
data class SkillGap(
    val skill: String,
    val requiredLevel: ProficiencyLevel,
    val currentLevel: ProficiencyLevel,
    val affectedEmployees: Int
)

@Serializable
data class ComplianceTraining(
    val trainingId: String,
    val trainingName: String,
    val mandatoryFor: String,
    val completionRate: Float,
    val employeesNotCompleted: List<String>
)

@Serializable
data class ExpiringCertification(
    val certificateId: String,
    val certificateName: String,
    val employeeId: String,
    val employeeName: String,
    val expiryDate: Long,
    val daysUntilExpiry: Int
)

// ============ LIVE TRAINING ============

@Serializable
data class LiveSession(
    val id: String,
    val title: String,
    val instructorId: String,
    val instructorName: String,
    val startTime: Long,
    val endTime: Long,
    val duration: Int,
    val meetingUrl: String,
    val description: String,
    val enrolledCount: Int,
    val isCancelled: Boolean = false,
    val isRecorded: Boolean = false,
    val recordingUrl: String? = null,
    val attendanceRecords: List<AttendanceRecord> = emptyList()
)

@Serializable
data class AttendanceRecord(
    val userId: String,
    val userName: String,
    val joinTime: Long,
    val leaveTime: Long? = null
)

// ============ DIGITAL KNOWLEDGE HUB ============

@Serializable
data class KnowledgeArticle(
    val id: String,
    val title: String,
    val category: String,
    val content: String,
    val videoUrl: String? = null,
    val relatedArticles: List<String> = emptyList(),
    val tags: List<String> = emptyList(),
    val helpfulCount: Int = 0,
    val isHelpful: Boolean? = null,
    val updatedDate: Long
)

@Serializable
data class FAQItem(
    val id: String,
    val question: String,
    val answer: String,
    val category: String,
    val helpful: Int = 0,
    val unhelpful: Int = 0,
    val relatedTopics: List<String> = emptyList()
)
