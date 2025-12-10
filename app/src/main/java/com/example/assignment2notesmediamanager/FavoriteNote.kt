package com.example.assignment2notesmediamanager

/**
 * Course code and lab number: MAD201
 * Your full name:Ramandeep Singh
 * Student ID: A00194321
 * Date of Submission: December 10, 2025
 * Description: FavoriteNote entity for marking notes as favorites with separate table.
 */


import androidx.room.Entity

@Entity(tableName = "favorite_notes", primaryKeys = ["noteId"])
data class FavoriteNote(
    val noteId: Long
)
