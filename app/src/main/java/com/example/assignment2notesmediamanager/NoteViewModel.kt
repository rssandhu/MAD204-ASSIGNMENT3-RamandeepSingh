package com.example.assignment2notesmediamanager


import android.content.Context
import androidx.lifecycle.*
import com.example.assignment2notesmediamanager.Note
import com.example.assignment2notesmediamanager.NoteRepository
import com.example.assignment2notesmediamanager.JsonUtils
import kotlinx.coroutines.launch
import java.io.File

class NoteViewModel(private val repository: NoteRepository) : ViewModel() {

    val allNotes: LiveData<List<Note>> = repository.allNotes

    fun insertOrUpdate(note: Note) {
        viewModelScope.launch {
            if (note.id == 0L) {
                repository.insert(note)
            } else {
                repository.update(note)
            }
        }
    }

    fun deleteNote(note: Note) {
        viewModelScope.launch {
            repository.delete(note)
        }
    }

    fun toggleFavorite(noteId: Long, currentIsFavorite: Boolean) {
        viewModelScope.launch {
            repository.toggleFavorite(noteId, !currentIsFavorite)
        }
    }

    fun exportNotesToJson(context: Context) {
        viewModelScope.launch {
            val notes = allNotes.value ?: emptyList()
            val json = JsonUtils.notesToJson(notes)
            // Save to file
            File(context.filesDir, "notes_backup.json").writeText(json)
        }
    }

    fun createTextBackup(context: Context) {
        viewModelScope.launch {
            val titles = allNotes.value?.map { it.title }?.joinToString("\n") ?: ""
            File(context.filesDir, "backup.txt").writeText(titles)
        }
    }

    fun loadTextBackup(context: Context): String {
        return try {
            File(context.filesDir, "backup.txt").readText()
        } catch (e: Exception) {
            "No backup file found"
        }
    }
}

class NoteViewModelFactory(private val repository: NoteRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(NoteViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return NoteViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
