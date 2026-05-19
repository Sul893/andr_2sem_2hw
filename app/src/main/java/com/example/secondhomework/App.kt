package com.example.secondhomework
import android.app.Application
import com.google.firebase.analytics.FirebaseAnalytics
import com.google.firebase.analytics.ktx.analytics
import com.google.firebase.crashlytics.FirebaseCrashlytics
import com.google.firebase.ktx.Firebase
import dagger.hilt.android.HiltAndroidApp
import java.util.UUID
@HiltAndroidApp
class App : Application() {
    override fun onCreate() {
        super.onCreate()
        val userId = UUID.randomUUID().toString()
        FirebaseCrashlytics.getInstance().setUserId(userId)
        FirebaseCrashlytics.getInstance().setCustomKey("user_id", userId)
    }
}