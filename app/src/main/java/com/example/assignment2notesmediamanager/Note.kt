/**
 * Course code and lab number: MAD201
 * Your full name:Ramandeep Singh
 * Student ID: A00194321
 * Date of Submission: December 10, 2025
 * Description: Note entity representing a single note with title, content, and optional media URI.
 */

package com.example.assignment2notesmediamanager

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Data class representing a Note with id, title, content, and optional media URI.
 * @param id Unique identifier for the note
 * @param title Title of the note
 * @param content Main content of the note
 * @param mediaUri Optional URI for attached image/video
 */
@Entity(tableName = "notes")
data class Note(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val content: String,
    val mediaUri: String? = null
)
