package com.naec.connect.data.network

import com.naec.connect.data.models.Course
import com.naec.connect.data.models.Certificate
import com.naec.connect.data.models.Quiz
import com.naec.connect.data.models.LearningTranscript
import com.naec.connect.data.models.LibraryDocument
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

// ============ E-LEARNING API SERVICE ============

interface LearningApiService {
    
    // ---- Course APIs ----
    
    @GET("api/v1/courses")
    suspend fun getAllCourses(
        @Query("page") page: Int = 1,
        @Query("limit") limit: Int = 20,
        @Query("category") category: String? = null
    ): ApiResponse<CourseListResponse>
    
    @GET("api/v1/courses/{courseId}")
    suspend fun getCourseDetail(
        @Path("courseId") courseId: String
    ): ApiResponse<CourseDetailResponse>
    
    @POST("api/v1/courses/{courseId}/enroll")
    suspend fun enrollCourse(
        @Path("courseId") courseId: String,
        @Body request: EnrollCourseRequest
    ): ApiResponse<EnrollCourseResponse>
    
    @GET("api/v1/users/{userId}/courses/enrolled")
    suspend fun getEnrolledCourses(
        @Path("userId") userId: String
    ): ApiResponse<CourseListResponse>
    
    @GET("api/v1/users/{userId}/courses/recommended")
    suspend fun getRecommendedCourses(
        @Path("userId") userId: String,
        @Query("limit") limit: Int = 5
    ): ApiResponse<CourseListResponse>
    
    @PUT("api/v1/courses/{courseId}/progress")
    suspend fun updateProgress(
        @Path("courseId") courseId: String,
        @Body request: UpdateProgressRequest
    ): ApiResponse<Unit>
    
    // ---- Quiz APIs ----
    
    @GET("api/v1/courses/{courseId}/quiz")
    suspend fun getQuiz(
        @Path("courseId") courseId: String
    ): ApiResponse<QuizDto>
    
    @POST("api/v1/courses/{courseId}/quiz/submit")
    suspend fun submitQuiz(
        @Path("courseId") courseId: String,
        @Body request: QuizSubmissionRequest
    ): ApiResponse<QuizResultResponse>
    
    // ---- Certificate APIs ----
    
    @GET("api/v1/users/{userId}/certificates")
    suspend fun getCertificates(
        @Path("userId") userId: String
    ): ApiResponse<CertificateListResponse>
    
    @POST("api/v1/courses/{courseId}/certificate/generate")
    suspend fun generateCertificate(
        @Path("courseId") courseId: String,
        @Body request: CertificateGenerationRequest
    ): ApiResponse<CertificateDto>
    
    @GET("api/v1/certificates/{certificateId}/verify")
    suspend fun verifyCertificate(
        @Path("certificateId") certificateId: String
    ): ApiResponse<CertificateDto>
    
    // ---- Learning Transcript ----
    
    @GET("api/v1/users/{userId}/transcript")
    suspend fun getLearningTranscript(
        @Path("userId") userId: String
    ): ApiResponse<LearningTranscriptResponse>
    
    @GET("api/v1/users/{userId}/learning-stats")
    suspend fun getLearningStats(
        @Path("userId") userId: String
    ): ApiResponse<LearningAnalyticsResponse>
}

// ============ API REQUEST/RESPONSE DTOs ============
// DTOs are defined centrally in ELearningApiModels.kt to avoid duplicate declarations.
// Refer to ELearningApiModels.kt for the serializable API models.
