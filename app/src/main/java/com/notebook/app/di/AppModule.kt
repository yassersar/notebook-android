package com.notebook.app.di

import android.content.Context
import androidx.room.Room
import com.notebook.app.data.db.AppDatabase
import com.notebook.app.data.prefs.PrefsRepository
import com.notebook.app.data.repository.NoteRepository

object AppModule {
    @Volatile private var db: AppDatabase? = null

    fun database(context: Context): AppDatabase =
        db ?: synchronized(this) {
            db ?: Room.databaseBuilder(context.applicationContext, AppDatabase::class.java, "notebook.db")
                .fallbackToDestructiveMigration()
                .build().also { db = it }
        }

    fun noteRepository(context: Context): NoteRepository =
        NoteRepository(database(context).noteDao())

    fun prefsRepository(context: Context): PrefsRepository = PrefsRepository(context.applicationContext)
}