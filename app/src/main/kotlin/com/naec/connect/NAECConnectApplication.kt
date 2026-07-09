package com.naec.connect

import android.app.Application
import com.naec.connect.data.repositories.LearningRepository
import dagger.hilt.android.HiltAndroidApp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltAndroidApp
class NAECConnectApplication : Application() {

    @Inject
    lateinit var learningRepository: LearningRepository

    override fun onCreate() {
        super.onCreate()
        CoroutineScope(Dispatchers.IO).launch {
            learningRepository.syncCoursesFromApi()
        }
    }
}
