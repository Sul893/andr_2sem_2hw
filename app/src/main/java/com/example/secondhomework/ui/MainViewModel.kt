package com.example.secondhomework.ui.screens

import androidx.lifecycle.ViewModel
import com.example.secondhomework.data.DataStoreManager
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    val dataStoreManager: DataStoreManager
) : ViewModel()