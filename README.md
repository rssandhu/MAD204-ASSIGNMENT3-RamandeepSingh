# Assignment2NotesMediaManager

**Course:** MAD201 – Assignment 3 
**Student Name:** Ramandeep Singh 
**Student ID:** A00194321  
**Date of Submission:** December 10, 2025  

Android notes and media manager app that demonstrates multiple data storage and persistence techniques: SharedPreferences, internal file storage, Room (SQLite), JSON export/import with GSON, media picking, RecyclerView, and a background notification service.[web:3][web:14]

## Overview

This app is a simple productivity tool that allows users to:

- Create, view, update, and delete text notes.
- Attach optional image or video URIs to notes.
- Mark notes as favorites and view them separately (if implemented).
- Store user preferences (username, theme) using SharedPreferences.[web:3]
- Persist notes using a Room database.
- Export notes as JSON using GSON, and import them back.
- Backup note titles to a plain text file in internal storage and load them.[web:7]
- Receive a reminder notification after a delay via a background service.

You can customize and extend this template to fully match your instructor’s rubric.

## Project Setup

- **Project name:** `Assignment2NotesMediaManager`
- **Language:** Kotlin
- **Minimum SDK:** API 30 (Android 11)
- **IDE:** Android Studio

### Dependencies

In `app/build.gradle` (Kotlin DSL or Groovy), ensure you have:

- AndroidX core, appcompat, material, constraintlayout
- RecyclerView
- Room (`room-runtime`, `room-ktx`, kapt/annotationProcessor for `room-compiler`)
- Lifecycle (`lifecycle-viewmodel-ktx`, `lifecycle-livedata-ktx`)
- Activity KTX / Fragment KTX
- GSON (`com.google.code.gson:gson`)
- CardView (if using CardView in item layouts)

Enable **ViewBinding** if you are using binding classes:

android {
buildFeatures {
viewBinding = true
}
}

text

## Features

### Preferences Screen (SharedPreferences)

- Stores:
  - **Username** (`EditText`)
  - **Dark/Light theme** (`Switch`)
- Data is persisted using `SharedPreferences` and reloaded on app start.[web:3]
- Theme preference is applied with `AppCompatDelegate` (light or dark mode).

### Notes CRUD with Room Database

- **Entity:** `Note`
  - `id: Long` (auto-generated primary key)
  - `title: String`
  - `content: String`
  - `mediaUri: String?` (optional, URI string for image/video)
- **DAO:** Methods for `insert`, `update`, `delete`, and `getAllNotes()`.
- **Database:** `AppDatabase` with `Note` and `FavoriteNote` tables.
- **Repository & ViewModel:** Separate data access logic from UI following recommended Android architecture patterns.[web:14]
- **UI:** Notes displayed using `RecyclerView` + `NoteAdapter` + ViewHolder pattern.

### Media Picker

- Uses `ActivityResultContracts.GetContent` to launch the system picker.
- Supports selecting an image or video URI.
- URI is stored in `Note.mediaUri` and can be opened with an `Intent` or shown in an `ImageView`/`VideoView` depending on your implementation.[web:3]

### Favorites Management

- **Entity:** `FavoriteNote` with `noteId` as primary key.
- DAO methods to:
  - Add/remove favorite by note id.
  - Query favorite notes with a join on `Note`.
- Optional UI:
  - Separate RecyclerView or fragment for favorite notes.
  - Star icon or long-press to toggle favorite state.

### Background Service + Notification

- `ReminderService`:
  - Runs in the background and shows a notification after a delay (5–10 seconds).
  - Uses a foreground service pattern on modern Android versions.[web:14]
- Notification:
  - Uses a NotificationChannel (Android O+).
  - Tapping the notification opens `MainActivity`.

### JSON Export / Import (GSON)

- `JsonUtils`:
  - `notesToJson(List<Note>)` → JSON string.
  - `jsonToNotes(String)` → List of `Note`.
- Export:
  - Serializes all notes from the database to JSON.
  - Writes JSON to internal storage (for example `notes_backup.json`) or logs it.
- Import:
  - Reads JSON file.
  - Deserializes back to `Note` objects and repopulates the Room database.

### File Storage

- Backs up **note titles only** to a plain text file `backup.txt` in internal storage.
- Each title is written on a separate line.
- A “Load backup” button reads the file and displays its contents in the app (e.g., dialog or TextView).[web:7]

## Architecture

- **UI layer:**
  - `MainActivity` hosts fragments or a single `NotesFragment` (depending on your final setup).
  - `NotesFragment` handles RecyclerView, dialogs, and button clicks.
  - Optional `SettingsFragment`, `FavoritesFragment` for preferences and favorites list.
- **Data layer:**
  - `Note`, `FavoriteNote` entities.
  - `NoteDao` for Room queries.
  - `AppDatabase` singleton to provide the DAO.
  - `NoteRepository` to abstract data operations from the ViewModel.
  - `NoteViewModel` exposes `LiveData<List<Note>>` and methods to insert/update/delete/toggle favorites.

This separation follows recommended Android app architecture for testability and maintainability.[web:14]

## How to Run

1. Open the project in Android Studio.
2. Let Gradle sync and ensure all dependencies resolve without errors.
3. Connect an Android device or start an emulator (API 30+ recommended).
4. Build and run the app.
5. Test flows:
   - Add notes with the FloatingActionButton.
   - Edit and delete notes from the list.
   - Attach media to a note via the picker (if wired).
   - Mark/unmark favorites (if UI implemented).
   - Use JSON export/import buttons.
   - Use backup and load backup buttons.
   - Wait ~5–10 seconds to see the reminder notification.

## Documentation & Comments

Each `.kt` and `.xml` file should include:

- **File header comment**:
  - Course code and lab number
  - Your full name and student ID
  - Date of submission
  - Short description of what the file does
- **Class / method comments** using `/** ... */`:
  - Purpose of the class or method
  - Parameters and return values
- **Inline comments** using `//`:
  - Only for non-trivial logic and important lines, not every line

Replace placeholders like `[Your Course Code]`, `[Your Full Name]`, and `[Your Student ID]` before submission.

## Possible Improvements

- Better media preview (thumbnails, inline images/videos).
- Robust error handling for empty fields, missing files, and I/O failures.
- Consistent dark mode theming across all screens.
- A full favorites screen with icons and clear favorite state.
- User-friendly JSON import/export using a system file picker UI.