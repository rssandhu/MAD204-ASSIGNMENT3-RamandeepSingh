package com.example.assignment2notesmediamanager


import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.assignment2notesmediamanager.Note

/**
 * Course code and lab number: MAD201
 * Your full name:Ramandeep Singh
 * Student ID: A00194321
 * Date of Submission: December 10, 2025
 * Description: Data Access Object for CRUD operations on Notes and FavoriteNotes tables.
 */

@Dao
interface NoteDao {
    @Query("SELECT * FROM notes ORDER BY id DESC")
    fun getAllNotes(): LiveData<List<Note>>

    @Query("SELECT * FROM notes WHERE id = :id")
    suspend fun getNoteById(id: Long): Note?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNote(note: Note): Long

    @Update
    suspend fun updateNote(note: Note)

    @Delete
    suspend fun deleteNote(note: Note)

    @Query("DELETE FROM notes WHERE id = :id")
    suspend fun deleteNoteById(id: Long)

    // Favorites operations
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun addFavorite(favorite: FavoriteNote)

    @Query("DELETE FROM favorite_notes WHERE noteId = :noteId")
    suspend fun removeFavorite(noteId: Long)

    @Query("SELECT EXISTS(SELECT 1 FROM favorite_notes WHERE noteId = :noteId)")
    suspend fun isFavorite(noteId: Long): Boolean

    @Query("""
        SELECT n.* FROM notes n 
        INNER JOIN favorite_notes f ON n.id = f.noteId 
        ORDER BY n.id DESC
    """)
    fun getFavoriteNotes(): LiveData<List<Note>>
}
