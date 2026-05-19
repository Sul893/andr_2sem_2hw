package com.example.secondhomework.ui.screens
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.example.secondhomework.data.DataStoreManager
import com.google.firebase.analytics.FirebaseAnalytics
import kotlinx.coroutines.runBlocking
@Composable
fun OnboardingDialog(
    dataStoreManager: DataStoreManager,
    onDismiss: () -> Unit
) {
    val analytics = FirebaseAnalytics.getInstance(LocalContext.current)

    LaunchedEffect(Unit) {
        analytics.logEvent("onboarding_shown", null)
    }
    Dialog(onDismissRequest = {}) {
        Surface {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("App Info")
                Spacer(modifier = Modifier.height(16.dp))
                Text("This app demonstrates DI, Crashlytics, and Push notifications.")
                Spacer(modifier = Modifier.height(24.dp))
                Button(
                    onClick = {
                        analytics.logEvent("onboarding_closed", null)
                        runBlocking { dataStoreManager.setOnboardingShown(true) }
                        onDismiss()
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Accept & Close")
                }
            }
        }
    }
}