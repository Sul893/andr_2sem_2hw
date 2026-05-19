package com.example.secondhomework.di
import javax.inject.Inject
import javax.inject.Singleton
@Singleton
class SelectedItemIdHolder @Inject constructor() {
    var itemId: String? = null
}