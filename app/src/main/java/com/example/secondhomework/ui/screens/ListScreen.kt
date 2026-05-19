@file:Suppress("DEPRECATION")

package com.example.secondhomework.ui.screens
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.secondhomework.di.SelectedItemIdHolder
import com.example.secondhomework.data.DataStoreManager
import com.google.firebase.analytics.FirebaseAnalytics
import com.google.firebase.analytics.ktx.logEvent
import javax.inject.Inject
@Composable
fun ListScreen(
    onItemClick: (String) -> Unit
) {
    val viewModel: ListViewModel = hiltViewModel()
    val analytics = FirebaseAnalytics.getInstance(LocalContext.current)

    LaunchedEffect(Unit) {
        analytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW) {
            param(FirebaseAnalytics.Param.SCREEN_NAME, "ListScreen")
        }
    }
    val items = listOf("Item 1", "Item 2", "Item 3")
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        items(items) { item ->
            Text(
                text = item,
                modifier = Modifier
                    .padding(16.dp)
                    .clickable {
                        viewModel.itemIdHolder.itemId = item
                        onItemClick(item)
                    }
            )
        }
    }
}