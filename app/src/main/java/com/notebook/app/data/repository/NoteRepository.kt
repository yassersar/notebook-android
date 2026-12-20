package com.notebook.app.data.repository

import com.notebook.app.data.db.NoteDao
import com.notebook.app.data.model.Note
import kotlinx.coroutines.flow.Flow

class NoteRepository(private val dao: NoteDao) {
    fun getAll(): Flow<List<Note>> = dao.getAll()
    fun search(q: String): Flow<List<Note>> = dao.search("%$q%")
    suspend fun getById(id: Long): Note? = dao.getById(id)
    suspend fun save(note: Note): Long = if (note.id == 0L) dao.insert(note) else { dao.update(note); note.id }
    suspend fun delete(note: Note) = dao.delete(note)
    suspend fun togglePin(note: Note) = dao.update(note.copy(pinned = !note.pinned, updatedAt = System.currentTimeMillis()))
}