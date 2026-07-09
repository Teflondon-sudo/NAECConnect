package com.naec.connect.data.network

import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

// ============ ANALYTICS API SERVICE ============

interface AnalyticsApiService {
    
    @GET("api/v1/departments/{departmentId}/analytics")
    suspend fun getDepartmentAnalytics(
        @Path("departmentId") departmentId: String
    ): ApiResponse<DepartmentAnalyticsResponse>
    
    @GET("api/v1/departments/{departmentId}/learning-analytics")
    suspend fun getLearningAnalytics(
        @Path("departmentId") departmentId: String
    ): ApiResponse<LearningAnalyticsResponse>
    
    @GET("api/v1/departments/{departmentId}/skills-gap")
    suspend fun getSkillsGap(
        @Path("departmentId") departmentId: String
    ): ApiResponse<SkillGapResponse>
    
    @GET("api/v1/departments/{departmentId}/compliance-training")
    suspend fun getComplianceTraining(
        @Path("departmentId") departmentId: String
    ): ApiResponse<ComplianceTrainingResponse>
    
    @GET("api/v1/departments/{departmentId}/expiring-certifications")
    suspend fun getExpiringCertifications(
        @Path("departmentId") departmentId: String,
        @Query("daysThreshold") daysThreshold: Int = 90
    ): ApiResponse<ExpiringCertificationsResponse>
    
    @GET("api/v1/departments/{departmentId}/course-completion-rate")
    suspend fun getCourseCompletionRate(
        @Path("departmentId") departmentId: String,
        @Query("period") period: String = "quarter"
    ): ApiResponse<CompletionRateResponse>
}

// ============ ANALYTICS API DTOs ============

@kotlinx.serialization.Serializable
data class DepartmentAnalyticsResponse(
    val departmentId: String,
    val departmentName: String,
    val totalEmployees: Int,
    val enrolledEmployees: Int,
    val activeUsers: Int,
    val courseCompletionRate: Int,
    val totalLearningHours: Int,
    val averageLearningHours: Float,
    val certificationsIssued: Int,
    val generateDate: String
)

// Removed duplicate DTOs - using versions from ELearningApiModels.kt

@kotlinx.serialization.Serializable
data class SkillGapResponse(
    val departmentId: String,
    val totalGapsIdentified: Int,
    val skillGaps: List<SkillGapDto>,
    val prioritySkills: List<String>,
    val generateDate: String
)

// Removed duplicate DTO - using version from ELearningApiModels.kt

@kotlinx.serialization.Serializable
data class ComplianceTrainingResponse(
    val departmentId: String,
    val totalTrainings: Int,
    val completedTrainings: Int,
    val inProgressTrainings: Int,
    val overallComplianceRate: Int,
    val trainings: List<ComplianceTrainingDto>,
    val generateDate: String
)

// Removed duplicate DTO - using version from ELearningApiModels.kt

@kotlinx.serialization.Serializable
data class ExpiringCertificationsResponse(
    val departmentId: String,
    val totalExpiringCertifications: Int,
    val expiringCertifications: List<ExpiringCertificationDto>,
    val generateDate: String
)

@kotlinx.serialization.Serializable
data class CompletionRateResponse(
    val departmentId: String,
    val period: String,
    val completionRate: Int,
    val enrolledCourses: Int,
    val completedCourses: Int,
    val trend: String,
    val generateDate: String
)
