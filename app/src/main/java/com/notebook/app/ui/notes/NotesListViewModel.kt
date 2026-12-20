package com.notebook.app.ui.notes

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.notebook.app.data.model.Note
import com.notebook.app.data.repository.NoteRepository
import com.notebook.app.di.AppModule
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class NotesListViewModel(app: Application) : AndroidViewModel(app) {
    private val repo = AppModule.noteRepository(app.applicationContext)
    private val query = MutableStateFlow("")

    val notes: StateFlow<List<Note>> = query.flatMapLatest { q ->
        if (q.isBlank()) repo.getAll() else repo.search(q)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val searchQuery: StateFlow<String> = query

    fun setQuery(q: String) { query.value = q }
    fun delete(note: Note) = viewModelScope.launch { repo.delete(note) }
    fun togglePin(note: Note) = viewModelScope.launch { repo.togglePin(note) }
}