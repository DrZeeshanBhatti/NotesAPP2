# NotesAPP2

Developed by Dr. Zeeshan Bhatti

## Overview
`NotesAPP2` (package: `com.drzeeshan.notesapp`) is an Android Studio Java classroom example implementing a SQLite-backed Notes application using `RecyclerView`, `CardView`, and multi-activity navigation (`MainActivity`, `AddNoteActivity`, `ViewNoteActivity`).

## Learning Objectives
- Storing and retrieving structured records locally using SQLite (`DBHelper`).
- Displaying lists with `RecyclerView`, `NoteAdapter`, and `CardView` (`item_note.xml`).
- Creating and viewing notes across separate activities with explicit `Intent`s.

## Technologies Used
- **Language:** Java (Java 11)
- **UI & Layouts:** XML, `ConstraintLayout`, `RecyclerView` (`1.3.1`), `CardView` (`1.0.0`)
- **Storage:** SQLite (`DBHelper`)
- **AndroidX Libraries:** `appcompat` (1.7.1), `activity` (1.11.0), `constraintlayout` (2.2.1)
- **Design:** Material Components (`com.google.android.material:material`)
- **Build System:** Gradle 8.13 (Kotlin DSL) with Android Gradle Plugin 8.11.2
- **Testing Dependencies:** JUnit 4, AndroidX JUnit, Espresso

## Project Features
- **`MainActivity`:** Lists saved notes via `NoteAdapter` and navigates to `AddNoteActivity`.
- **`AddNoteActivity`:** Saves new notes through `DBHelper`.
- **`ViewNoteActivity`:** Displays selected note details passed via `Intent` from `NoteAdapter`.
- **`Note` & `DBHelper`:** Model class and SQLite database helper for note records.

## Project Structure
```text
NotesAPP2/
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/drzeeshan/notesapp/
│       │   ├── MainActivity.java
│       │   ├── AddNoteActivity.java
│       │   ├── ViewNoteActivity.java
│       │   ├── Note.java
│       │   ├── NoteAdapter.java
│       │   └── DBHelper.java
│       └── res/layout/
│           ├── activity_main.xml
│           ├── activity_add_note.xml
│           ├── activity_view_note.xml
│           └── item_note.xml
├── gradle/
│   ├── libs.versions.toml
│   └── wrapper/
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── gradlew
└── gradlew.bat
```

## Requirements
- **Android Studio:** Compatible with AGP 8.11.2 (exact version Not specified in project files)
- **JDK:** Java 11
- **Gradle:** 8.13 (configured via Gradle Wrapper)
- **Android SDK:** `minSdk 24`, `compileSdk 36`, `targetSdk 36`

## How to Run
1. Clone or download this repository.
2. Open **Android Studio** and select **Open**.
3. Choose the `NotesAPP2` folder.
4. Wait for Gradle Sync to finish and run on an emulator or device (API 24+).

## Educational Purpose
This project is an educational example for teaching SQLite persistence and `RecyclerView` in Android development.

## Author
Dr. Zeeshan Bhatti

GitHub:
https://github.com/DrZeeshanBhatti
