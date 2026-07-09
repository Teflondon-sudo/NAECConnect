package com.naec.connect.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface CourseDao {
    @Query("SELECT * FROM courses")
    fun getAllCourses(): Flow<List<CourseEntity>>

    @Query("SELECT * FROM courses WHERE id = :courseId LIMIT 1")
    fun getCourseById(courseId: String): Flow<CourseEntity?>

    @Query("SELECT * FROM courses WHERE id = :courseId LIMIT 1")
    suspend fun getCourseByIdOnce(courseId: String): CourseEntity?

    @Query("SELECT * FROM courses WHERE progress > 0 AND progress < 1")
    fun getInProgressCourses(): Flow<List<CourseEntity>>

    @Query("SELECT * FROM courses WHERE progress = 1")
    fun getCompletedCourses(): Flow<List<CourseEntity>>

    @Query("SELECT * FROM courses WHERE isRecommended = 1")
    fun getRecommendedCourses(): Flow<List<CourseEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCourses(courses: List<CourseEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCourse(course: CourseEntity)

    @Query("UPDATE courses SET progress = :progress, completedLessons = :completedLessons WHERE id = :courseId")
    suspend fun updateProgress(courseId: String, progress: Float, completedLessons: Int)

    @Query("DELETE FROM courses")
    suspend fun clearAll()
}
