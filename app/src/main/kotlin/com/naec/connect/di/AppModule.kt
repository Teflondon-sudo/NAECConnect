package com.naec.connect.di

import android.content.Context
import androidx.room.Room
import com.naec.connect.data.local.AppDatabase
import com.naec.connect.data.local.CourseDao
import com.naec.connect.data.network.LearningApiService
import com.naec.connect.data.network.AnalyticsApiService
import com.naec.connect.data.network.AIAssistantApiService
import com.naec.connect.data.repositories.LearningRepository
import com.naec.connect.data.repositories.LearningRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    private const val BASE_URL = "https://api.naec.gov.ng/"

    @Provides
    @Singleton
    fun provideJson(): Json = Json {
        ignoreUnknownKeys = true
        coerceInputValues = true
    }

    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient {
        return OkHttpClient.Builder()
            .connectTimeout(30, java.util.concurrent.TimeUnit.SECONDS)
            .readTimeout(30, java.util.concurrent.TimeUnit.SECONDS)
            .writeTimeout(30, java.util.concurrent.TimeUnit.SECONDS)
            .build()
    }

    @Provides
    @Singleton
    fun provideRetrofit(
        okHttpClient: OkHttpClient,
        json: Json
    ): Retrofit {
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()
    }

    @Provides
    @Singleton
    fun provideLearningApiService(retrofit: Retrofit): LearningApiService {
        return retrofit.create(LearningApiService::class.java)
    }

    @Provides
    @Singleton
    fun provideAnalyticsApiService(retrofit: Retrofit): AnalyticsApiService {
        return retrofit.create(AnalyticsApiService::class.java)
    }

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context.applicationContext,
            AppDatabase::class.java,
            "naec_connect_db"
        ).fallbackToDestructiveMigration()
         .build()
    }

    @Provides
    @Singleton
    fun provideCourseDao(database: AppDatabase): CourseDao {
        return database.courseDao()
    }

    @Provides
    @Singleton
    fun provideAIAssistantApiService(retrofit: Retrofit): AIAssistantApiService {
        return retrofit.create(AIAssistantApiService::class.java)
    }

    @Provides
    @Singleton
    fun provideLearningRepository(
        apiService: LearningApiService,
        courseDao: CourseDao
    ): LearningRepository {
        return LearningRepositoryImpl(apiService, courseDao)
    }

    @Provides
    @Singleton
    fun provideAppContext(): String {
        return "com.naec.connect"
    }
}
