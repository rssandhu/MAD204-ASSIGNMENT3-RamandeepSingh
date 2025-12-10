package com.example.assignment2notesmediamanager

/**
 * Course code and lab number: MAD201
 * Your full name:Ramandeep Singh
 * Student ID: A00194321
 * Date of Submission: December 10, 2025
 * Description: Repository class handling data operations between UI and database.
 */


import androidx.lifecycle.LiveData

class NoteRepository(private val noteDao: NoteDao) {
    val allNotes: LiveData<List<Note>> = noteDao.getAllNotes()
    val favoriteNotes: LiveData<List<Note>> = noteDao.getFavoriteNotes()

    suspend fun insert(note: Note) = noteDao.insertNote(note)
    suspend fun update(note: Note) = noteDao.updateNote(note)
    suspend fun delete(note: Note) = noteDao.deleteNote(note)
    suspend fun deleteById(id: Long) = noteDao.deleteNoteById(id)
    suspend fun toggleFavorite(noteId: Long, isFavorite: Boolean) {
        if (isFavorite) {
            noteDao.addFavorite(FavoriteNote(noteId))
        } else {
            noteDao.removeFavorite(noteId)
        }
    }
    suspend fun isFavorite(noteId: Long): Boolean = noteDao.isFavorite(noteId)
}
