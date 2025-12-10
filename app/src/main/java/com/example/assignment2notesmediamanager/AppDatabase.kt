/**
 * Course code and lab number: MAD201
 * Your full name:Ramandeep Singh
 * Student ID: A00194321
 * Date of Submission: December 10, 2025
 * Description: Room database class managing Notes and FavoriteNotes tables.
 */

package com.example.assignment2notesmediamanager

import android.content.Context
import androidx.room.*

@Database(
    entities = [Note::class, FavoriteNote::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun noteDao(): NoteDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "notes_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
