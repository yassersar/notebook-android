package com.notebook.app.ui.navigation

object Routes {
    const val NOTES = "notes"
    const val EDITOR = "editor/{noteId}"
    fun editor(noteId: Long) = "editor/$noteId"
    const val SETTINGS = "settings"
}