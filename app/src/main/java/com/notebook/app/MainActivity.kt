package com.notebook.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.notebook.app.di.AppModule
import com.notebook.app.ui.navigation.Routes
import com.notebook.app.ui.notes.NoteEditorScreen
import com.notebook.app.ui.notes.NoteEditorViewModel
import com.notebook.app.ui.notes.NotesListScreen
import com.notebook.app.ui.notes.NotesListViewModel
import com.notebook.app.ui.settings.SettingsScreen
import com.notebook.app.ui.settings.SettingsViewModel
import com.notebook.app.ui.theme.NotebookTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = AppModule.prefsRepository(applicationContext)
        setContent {
            val darkMode by prefs.darkMode.collectAsState(initial = false)
            NotebookTheme(darkTheme = darkMode) {
                val navController = rememberNavController()
                NavHost(navController = navController, startDestination = Routes.NOTES) {
                    composable(Routes.NOTES) {
                        val vm: NotesListViewModel = viewModel()
                        NotesListScreen(
                            vm = vm,
                            onOpen = { id -> navController.navigate(Routes.editor(id)) },
                            onNew = { navController.navigate(Routes.editor(0L)) },
                            onSettings = { navController.navigate(Routes.SETTINGS) },
                        )
                    }
                    composable(
                        Routes.EDITOR,
                        arguments = listOf(navArgument("noteId") { type = NavType.LongType }),
                    ) {
                        val vm: NoteEditorViewModel = viewModel()
                        NoteEditorScreen(
                            vm = vm,
                            onBack = { navController.popBackStack() },
                            onDelete = { navController.popBackStack() },
                        )
                    }
                    composable(Routes.SETTINGS) {
                        val vm: SettingsViewModel = viewModel()
                        SettingsScreen(vm, onBack = { navController.popBackStack() })
                    }
                }
            }
        }
    }
}