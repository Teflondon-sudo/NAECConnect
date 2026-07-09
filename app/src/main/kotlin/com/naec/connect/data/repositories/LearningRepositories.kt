package com.naec.connect.data.repositories

import com.naec.connect.data.local.CourseDao
import com.naec.connect.data.local.CourseEntity
import com.naec.connect.data.local.toEntity
import com.naec.connect.data.models.Certificate
import com.naec.connect.data.models.Course
import com.naec.connect.data.models.CourseCategory
import com.naec.connect.data.models.CourseLevel
import com.naec.connect.data.models.Lesson
import com.naec.connect.data.models.Quiz
import com.naec.connect.data.models.LearningTranscript
import com.naec.connect.data.models.LibraryDocument
import com.naec.connect.data.models.ReadingStatistics
import com.naec.connect.data.network.CourseDto
import com.naec.connect.data.network.LearningApiService
import com.naec.connect.data.network.EnrollCourseRequest
import com.naec.connect.data.network.UpdateProgressRequest
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

// ============ LEARNING REPOSITORY ============

interface LearningRepository {
    fun getAllCourses(): Flow<List<Course>>
    fun getCourseById(courseId: String): Flow<Course?>
    fun getUserEnrolledCourses(): Flow<List<Course>>
    fun getUserInProgressCourses(): Flow<List<Course>>
    fun getUserCompletedCourses(): Flow<List<Course>>
    fun getRecommendedCourses(): Flow<List<Course>>
    suspend fun syncCoursesFromApi(): Boolean
    suspend fun enrollCourse(courseId: String): Boolean
    suspend fun unenrollCourse(courseId: String): Boolean
    suspend fun updateCourseProgress(courseId: String, progress: Float): Boolean
    fun getCourseLessons(courseId: String): Flow<List<Lesson>>
    fun getLessonContent(lessonId: String): Flow<Lesson?>
    suspend fun markLessonComplete(lessonId: String): Boolean
    fun getCourseQuiz(courseId: String): Flow<Quiz?>
    suspend fun submitQuizAnswers(quizId: String, answers: List<Int>): Float
    fun getUserCertificates(): Flow<List<Certificate>>
    suspend fun generateCertificate(courseId: String): Certificate?
    fun getLearningTranscript(): Flow<LearningTranscript?>
}

class LearningRepositoryImpl @Inject constructor(
    private val apiService: LearningApiService,
    private val courseDao: CourseDao
) : LearningRepository {

    private fun CourseDto.toCourse(): Course = Course(
        id = id,
        title = title,
        description = description,
        category = CourseCategory.values().firstOrNull { it.name.equals(category, true) || it.displayName.equals(category, true) } ?: CourseCategory.NUCLEAR_ENGINEERING,
        instructorId = instructorId,
        instructorName = instructorName,
        level = CourseLevel.values().firstOrNull { it.name.equals(level, true) } ?: CourseLevel.INTERMEDIATE,
        duration = duration,
        totalLessons = totalLessons,
        thumbnailUrl = thumbnailUrl,
        isMandatory = isMandatory,
        progress = 0f,
        completedLessons = 0,
        rating = rating,
        enrolledCount = enrolledCount
    )

    private val _allCourses = MutableStateFlow<List<Course>>(emptyList())
    private val _enrolledCourses = MutableStateFlow<List<Course>>(emptyList())
    private val _userCertificates = MutableStateFlow<List<Certificate>>(emptyList())
    private val _courseLessons = MutableStateFlow<Map<String, List<Lesson>>>(emptyMap())

    override fun getAllCourses(): Flow<List<Course>> = courseDao.getAllCourses().map { it.map(CourseEntity::toCourse) }
    
    override fun getCourseById(courseId: String): Flow<Course?> = courseDao.getCourseById(courseId).map { it?.toCourse() }

    override fun getUserEnrolledCourses(): Flow<List<Course>> = courseDao.getAllCourses()
        .map { entities -> entities.filter { it.progress > 0f }.map(CourseEntity::toCourse) }
    
    override fun getUserInProgressCourses(): Flow<List<Course>> = courseDao.getInProgressCourses().map { it.map(CourseEntity::toCourse) }

    override fun getUserCompletedCourses(): Flow<List<Course>> = courseDao.getCompletedCourses().map { it.map(CourseEntity::toCourse) }

    override fun getRecommendedCourses(): Flow<List<Course>> = courseDao.getRecommendedCourses().map { it.map(CourseEntity::toCourse) }

    override suspend fun enrollCourse(courseId: String): Boolean {
        return try {
            val request = EnrollCourseRequest(courseId = courseId)
            val response = apiService.enrollCourse(courseId, request)
            if (response.success) {
                val existingCourse = courseDao.getCourseByIdOnce(courseId)
                if (existingCourse != null) {
                    courseDao.insertCourse(existingCourse.copy(progress = 0f, completedLessons = 0))
                }
            }
            response.success
        } catch (e: Exception) {
            false
        }
    }

    override suspend fun unenrollCourse(courseId: String): Boolean {
        return try {
            val course = courseDao.getCourseByIdOnce(courseId)
            if (course != null) {
                courseDao.insertCourse(course.copy(progress = 0f, completedLessons = 0))
            }
            true
        } catch (e: Exception) {
            false
        }
    }

    override suspend fun updateCourseProgress(courseId: String, progress: Float): Boolean {
        return try {
            val request = UpdateProgressRequest(
                courseId = courseId,
                lessonId = "current_lesson",
                progress = progress.coerceIn(0f, 1f),
                completedLessons = (progress * 20).toInt()
            )
            val response = apiService.updateProgress(courseId, request)
            if (response.success) {
                val totalLessons = courseDao.getCourseByIdOnce(courseId)?.totalLessons ?: 0
                val completedLessons = (progress * totalLessons).toInt().coerceAtLeast(0)
                courseDao.updateProgress(courseId, progress.coerceIn(0f, 1f), completedLessons)
            }
            response.success
        } catch (e: Exception) {
            false
        }
    }

    override suspend fun syncCoursesFromApi(): Boolean {
        return try {
            val response = apiService.getAllCourses(page = 1, limit = 50)
            if (response.success && response.data != null) {
                val courses = response.data.courses.map { it.toCourse().toEntity() }
                courseDao.insertCourses(courses)
                true
            } else {
                false
            }
        } catch (e: Exception) {
            false
        }
    }

    override fun getCourseLessons(courseId: String): Flow<List<Lesson>> {
        return kotlinx.coroutines.flow.flow {
            emit(_courseLessons.value[courseId] ?: emptyList())
        }
    }

    override fun getLessonContent(lessonId: String): Flow<Lesson?> {
        return kotlinx.coroutines.flow.flow {
            emit(
                _courseLessons.value.values.flatten().find { it.id == lessonId }
            )
        }
    }

    override suspend fun markLessonComplete(lessonId: String): Boolean {
        val updatedMap = _courseLessons.value.toMutableMap()
        updatedMap.forEach { (courseId, lessons) ->
            val updated = lessons.map { lesson ->
                if (lesson.id == lessonId) {
                    lesson.copy(isCompleted = true, completionDate = System.currentTimeMillis())
                } else lesson
            }
            updatedMap[courseId] = updated
        }
        _courseLessons.value = updatedMap
        return true
    }

    override fun getCourseQuiz(courseId: String): Flow<Quiz?> {
        return kotlinx.coroutines.flow.flow {
            emit(null) // Implement based on backend
        }
    }

    override suspend fun submitQuizAnswers(quizId: String, answers: List<Int>): Float {
        // Implement scoring logic
        return 0.85f
    }

    override fun getUserCertificates(): Flow<List<Certificate>> = _userCertificates.asStateFlow()

    override suspend fun generateCertificate(courseId: String): Certificate? {
        val completedCourse = _enrolledCourses.value.find { 
            it.id == courseId && it.progress == 1.0f 
        } ?: return null

        val certificate = Certificate(
            id = "cert_${System.currentTimeMillis()}",
            courseId = courseId,
            courseName = completedCourse.title,
            userId = "user_1",
            userName = "Dr. Adeyemi Abubakar",
            issuedDate = System.currentTimeMillis(),
            expiryDate = System.currentTimeMillis() + (365L * 24 * 60 * 60 * 1000),
            cpdPoints = 30,
            certificateNumber = "CERT-${System.currentTimeMillis()}",
            qrCode = "https://example.com/qr",
            verificationUrl = "https://naec.gov.ng/verify"
        )

        _userCertificates.value = _userCertificates.value + certificate
        return certificate
    }

    override fun getLearningTranscript(): Flow<LearningTranscript?> {
        return kotlinx.coroutines.flow.flow {
            val completedCourses = _enrolledCourses.value.filter { it.progress == 1.0f }
            val transcript = LearningTranscript(
                userId = "user_1",
                userName = "Dr. Adeyemi Abubakar",
                totalCoursesCompleted = completedCourses.size,
                totalLearningHours = completedCourses.sumOf { it.duration } / 60,
                totalCpdPoints = _userCertificates.value.sumOf { it.cpdPoints },
                averageScore = 0.85f,
                certificatesEarned = _userCertificates.value.size,
                completedCourses = completedCourses.map { course ->
                    com.naec.connect.data.models.CompletedCourseInfo(
                        courseId = course.id,
                        courseName = course.title,
                        completionDate = System.currentTimeMillis(),
                        score = 0.85f,
                        certificateId = _userCertificates.value.find { it.courseId == course.id }?.id
                    )
                },
                currentStreak = 12,
                longestStreak = 42
            )
            emit(transcript)
        }
    }
}

// ============ LIBRARY REPOSITORY ============

interface LibraryRepository {
    fun getAllDocuments(): Flow<List<LibraryDocument>>
    fun searchDocuments(query: String): Flow<List<LibraryDocument>>
    fun getDocumentsByCategory(category: String): Flow<List<LibraryDocument>>
    fun getBookmarkedDocuments(): Flow<List<LibraryDocument>>
    fun getRecentlyReadDocuments(): Flow<List<LibraryDocument>>
    suspend fun bookmarkDocument(documentId: String): Boolean
    suspend fun removeBookmark(documentId: String): Boolean
    suspend fun updateReadingProgress(documentId: String, progress: Float, currentPage: Int?): Boolean
    suspend fun addNote(documentId: String, content: String, pageNumber: Int?): Boolean
    fun getReadingStatistics(): Flow<ReadingStatistics?>
    suspend fun downloadDocument(documentId: String): Boolean
}

class LibraryRepositoryImpl : LibraryRepository {
    private val _allDocuments = MutableStateFlow<List<LibraryDocument>>(emptyList())
    private val _bookmarkedDocuments = MutableStateFlow<List<String>>(emptyList())
    private val _readingProgress = MutableStateFlow<Map<String, Float>>(emptyMap())

    override fun getAllDocuments(): Flow<List<LibraryDocument>> = _allDocuments.asStateFlow()

    override fun searchDocuments(query: String): Flow<List<LibraryDocument>> {
        return kotlinx.coroutines.flow.flow {
            emit(
                _allDocuments.value.filter { doc ->
                    doc.title.contains(query, ignoreCase = true) ||
                    doc.author.contains(query, ignoreCase = true) ||
                    doc.category.toString().contains(query, ignoreCase = true)
                }
            )
        }
    }

    override fun getDocumentsByCategory(category: String): Flow<List<LibraryDocument>> {
        return kotlinx.coroutines.flow.flow {
            emit(_allDocuments.value.filter { it.category.toString() == category })
        }
    }

    override fun getBookmarkedDocuments(): Flow<List<LibraryDocument>> {
        return kotlinx.coroutines.flow.flow {
            emit(
                _allDocuments.value.filter { doc ->
                    _bookmarkedDocuments.value.contains(doc.id)
                }
            )
        }
    }

    override fun getRecentlyReadDocuments(): Flow<List<LibraryDocument>> {
        return kotlinx.coroutines.flow.flow {
            emit(
                _allDocuments.value
                    .filter { it.lastReadDate != null }
                    .sortedByDescending { it.lastReadDate }
                    .take(10)
            )
        }
    }

    override suspend fun bookmarkDocument(documentId: String): Boolean {
        if (!_bookmarkedDocuments.value.contains(documentId)) {
            _bookmarkedDocuments.value = _bookmarkedDocuments.value + documentId
            return true
        }
        return false
    }

    override suspend fun removeBookmark(documentId: String): Boolean {
        _bookmarkedDocuments.value = _bookmarkedDocuments.value.filter { it != documentId }
        return true
    }

    override suspend fun updateReadingProgress(
        documentId: String,
        progress: Float,
        currentPage: Int?
    ): Boolean {
        val updated = _readingProgress.value.toMutableMap()
        updated[documentId] = progress.coerceIn(0f, 1f)
        _readingProgress.value = updated
        return true
    }

    override suspend fun addNote(documentId: String, content: String, pageNumber: Int?): Boolean {
        // Implement note persistence
        return true
    }

    override fun getReadingStatistics(): Flow<ReadingStatistics?> {
        return kotlinx.coroutines.flow.flow {
            val stats = ReadingStatistics(
                userId = "user_1",
                totalDocumentsRead = _allDocuments.value.filter { it.readingProgress > 0f }.size,
                // LibraryDocument does not have a `duration` field; use totalPages as a best-effort proxy
                totalReadingHours = _allDocuments.value.sumOf { (it.totalPages ?: 0) } / 60,
                averageReadingTime = 45,
                favoriteCategories = emptyList(),
                recentlyRead = emptyList()
            )
            emit(stats)
        }
    }

    override suspend fun downloadDocument(documentId: String): Boolean {
        // Implement download logic
        return true
    }
}

// ============ PROGRESS REPOSITORY ============

interface ProgressRepository {
    suspend fun recordLessonCompletion(lessonId: String, duration: Int): Boolean
    suspend fun recordQuizAttempt(quizId: String, score: Float): Boolean
    fun getUserStreak(): Flow<Int>
    fun getTotalLearningHours(): Flow<Int>
    suspend fun resetStreak(): Boolean
    fun getDailyLearningTarget(): Flow<Int>
}

class ProgressRepositoryImpl : ProgressRepository {
    private val _streak = MutableStateFlow(0)
    private val _totalHours = MutableStateFlow(0)

    override suspend fun recordLessonCompletion(lessonId: String, duration: Int): Boolean {
        val currentHours = _totalHours.value
        _totalHours.value = currentHours + (duration / 60)
        return true
    }

    override suspend fun recordQuizAttempt(quizId: String, score: Float): Boolean {
        if (score >= 0.7f) {
            _streak.value++
        }
        return true
    }

    override fun getUserStreak(): Flow<Int> = _streak.asStateFlow()
    override fun getTotalLearningHours(): Flow<Int> = _totalHours.asStateFlow()

    override suspend fun resetStreak(): Boolean {
        _streak.value = 0
        return true
    }

    override fun getDailyLearningTarget(): Flow<Int> {
        return kotlinx.coroutines.flow.flow {
            emit(30) // 30 minutes daily target
        }
    }
}

// ============ CERTIFICATE REPOSITORY ============

interface CertificateRepository {
    suspend fun issueCertificate(courseId: String, userId: String): Certificate?
    fun getUserCertificates(): Flow<List<Certificate>>
    fun getExpiredCertificates(): Flow<List<Certificate>>
    fun getExpiringCertificates(daysUntilExpiry: Int): Flow<List<Certificate>>
    suspend fun revokeCertificate(certificateId: String): Boolean
    suspend fun verifyCertificate(certificateNumber: String): Certificate?
}

class CertificateRepositoryImpl : CertificateRepository {
    private val _certificates = MutableStateFlow<List<Certificate>>(emptyList())

    override suspend fun issueCertificate(courseId: String, userId: String): Certificate? {
        val certificate = Certificate(
            id = "cert_${System.currentTimeMillis()}",
            courseId = courseId,
            courseName = "Course",
            userId = userId,
            userName = "User",
            issuedDate = System.currentTimeMillis(),
            expiryDate = System.currentTimeMillis() + (365L * 24 * 60 * 60 * 1000),
            cpdPoints = 30,
            certificateNumber = "CERT-${System.currentTimeMillis()}",
            qrCode = "https://example.com/qr",
            verificationUrl = "https://naec.gov.ng/verify"
        )
        _certificates.value = _certificates.value + certificate
        return certificate
    }

    override fun getUserCertificates(): Flow<List<Certificate>> = _certificates.asStateFlow()

    override fun getExpiredCertificates(): Flow<List<Certificate>> {
        return kotlinx.coroutines.flow.flow {
            emit(
                _certificates.value.filter { cert ->
                    cert.expiryDate != null && cert.expiryDate < System.currentTimeMillis()
                }
            )
        }
    }

    override fun getExpiringCertificates(daysUntilExpiry: Int): Flow<List<Certificate>> {
        return kotlinx.coroutines.flow.flow {
            val threshold = System.currentTimeMillis() + (daysUntilExpiry * 24 * 60 * 60 * 1000L)
            emit(
                _certificates.value.filter { cert ->
                    cert.expiryDate != null &&
                    cert.expiryDate > System.currentTimeMillis() &&
                    cert.expiryDate <= threshold
                }
            )
        }
    }

    override suspend fun revokeCertificate(certificateId: String): Boolean {
        _certificates.value = _certificates.value.filter { it.id != certificateId }
        return true
    }

    override suspend fun verifyCertificate(certificateNumber: String): Certificate? {
        return _certificates.value.find { it.certificateNumber == certificateNumber }
    }
}
