package com.notebook.app.ui.notes

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import com.notebook.app.data.model.Note
import com.notebook.app.data.repository.NoteRepository
import com.notebook.app.di.AppModule
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class NoteEditorViewModel(
    app: Application,
    private val savedStateHandle: SavedStateHandle,
) : AndroidViewModel(app) {
    private val repo = AppModule.noteRepository(app.applicationContext)
    private val noteId: Long = savedStateHandle.get<Long>("noteId") ?: 0L

    private val _title = MutableStateFlow("")
    val title: StateFlow<String> = _title.asStateFlow()
    private val _content = MutableStateFlow("")
    val content: StateFlow<String> = _content.asStateFlow()

    private var loaded: Note? = null

    init {
        if (noteId != 0L) {
            viewModelScope.launch {
                repo.getById(noteId)?.let { n ->
                    loaded = n
                    _title.value = n.title
                    _content.value = n.content
                }
            }
        }
    }

    fun setTitle(v: String) { _title.value = v }
    fun setContent(v: String) { _content.value = v }

    fun save(onDone: () -> Unit) = viewModelScope.launch {
        val now = System.currentTimeMillis()
        val note = (loaded ?: Note()).copy(
            id = noteId,
            title = _title.value,
            content = _content.value,
            updatedAt = now,
            createdAt = loaded?.createdAt ?: now,
            pinned = loaded?.pinned ?: false,
        )
        repo.save(note)
        onDone()
    }

    fun delete(onDone: () -> Unit) = viewModelScope.launch {
        loaded?.let { repo.delete(it) }
        onDone()
    }
}