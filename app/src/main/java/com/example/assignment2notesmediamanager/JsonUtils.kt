package com.example.assignment2notesmediamanager

/**
 * Course code and lab number: MAD201
 * Your full name:Ramandeep Singh
 * Student ID: A00194321
 * Date of Submission: December 10, 2025
 * Description: Utility class for JSON export/import operations using GSON.
 */

import com.google.gson.Gson
import com.example.assignment2notesmediamanager.Note

object JsonUtils {
    private val gson = Gson()

    fun notesToJson(notes: List<Note>): String = gson.toJson(notes)

    fun jsonToNotes(json: String): List<Note> = gson.fromJson(json, Array<Note>::class.java).toList()
}
