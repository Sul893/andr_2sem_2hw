package com.example.secondhomework.ui.screens
import androidx.lifecycle.ViewModel
import com.example.secondhomework.di.SelectedItemIdHolder
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
@HiltViewModel
class DetailViewModel @Inject constructor(
    val itemIdHolder: SelectedItemIdHolder
) : ViewModel() {
    val selectedItem: String? = itemIdHolder.itemId
}