package com.notebook.app.ui.settings

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.notebook.app.data.prefs.PrefsRepository
import com.notebook.app.di.AppModule
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SettingsViewModel(app: Application) : AndroidViewModel(app) {
    private val ctx = app.applicationContext
    private val prefs = AppModule.prefsRepository(ctx)

    val darkMode: StateFlow<Boolean> = prefs.darkMode.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)

    fun setDarkMode(v: Boolean) = viewModelScope.launch { prefs.setDarkMode(v) }
}