package com.naec.connect.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.naec.connect.data.models.Course
import com.naec.connect.data.models.CourseCategory
import com.naec.connect.data.models.CourseLevel

@Entity(tableName = "courses")
data class CourseEntity(
    @PrimaryKey val id: String,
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
    val progress: Float = 0f,
    val completedLessons: Int = 0,
    val rating: Float = 0f,
    val enrolledCount: Int = 0,
    val isRecommended: Boolean = false,
    val certificateId: String? = null,
    val createdDate: Long = System.currentTimeMillis(),
    val updatedDate: Long = System.currentTimeMillis()
) {
    fun toCourse(): Course = Course(
        id = id,
        title = title,
        description = description,
        category = try {
            CourseCategory.valueOf(category)
        } catch (_: IllegalArgumentException) {
            CourseCategory.NUCLEAR_ENGINEERING
        },
        instructorId = instructorId,
        instructorName = instructorName,
        level = try {
            CourseLevel.valueOf(level)
        } catch (_: IllegalArgumentException) {
            CourseLevel.INTERMEDIATE
        },
        duration = duration,
        totalLessons = totalLessons,
        thumbnailUrl = thumbnailUrl,
        isMandatory = isMandatory,
        progress = progress,
        completedLessons = completedLessons,
        rating = rating,
        enrolledCount = enrolledCount,
        certificateId = certificateId,
        createdDate = createdDate,
        updatedDate = updatedDate
    )
}

fun Course.toEntity(isRecommended: Boolean = false): CourseEntity = CourseEntity(
    id = id,
    title = title,
    description = description,
    category = category.name,
    instructorId = instructorId,
    instructorName = instructorName,
    level = level.name,
    duration = duration,
    totalLessons = totalLessons,
    thumbnailUrl = thumbnailUrl,
    isMandatory = isMandatory,
    progress = progress,
    completedLessons = completedLessons,
    rating = rating,
    enrolledCount = enrolledCount,
    isRecommended = isRecommended,
    certificateId = certificateId,
    createdDate = createdDate,
    updatedDate = updatedDate
)
