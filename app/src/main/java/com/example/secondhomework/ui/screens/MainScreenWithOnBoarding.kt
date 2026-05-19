package com.example.secondhomework.ui.screens
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.example.secondhomework.data.DataStoreManager
import javax.inject.Inject

@Composable
fun MainScreenWithOnboarding(
    viewModel: MainViewModel,
    onNavigateToDetail: (String) -> Unit
) {
    val dataStoreManager = viewModel.dataStoreManager
    val isOnboardingShown by dataStoreManager.isOnboardingShown.collectAsState(initial = true)
    ListScreen(onItemClick = onNavigateToDetail)
    if (!isOnboardingShown) {
        OnboardingDialog(
            dataStoreManager = dataStoreManager,
            onDismiss = {}
        )
    }
}