package com.englishprep.ai

import android.app.Application
import android.util.Log
import com.englishprep.ai.data.room.AssetSeeder
import dagger.hilt.android.HiltAndroidApp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltAndroidApp
class EnglishPrepApp : Application() {
    @Inject
    lateinit var assetSeeder: AssetSeeder

    private val appScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    override fun onCreate() {
        super.onCreate()
        appScope.launch {
            try {
                assetSeeder.seedIfNeeded()
            } catch (cancel: CancellationException) {
                throw cancel
            } catch (error: Exception) {
                Log.e("EnglishPrep", "Bundled content could not be loaded", error)
            }
        }
    }
}
