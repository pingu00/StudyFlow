# StudyFlow

**StudyFlow** is a clean Android study planner app built to help students manage tasks, deadlines, and completion status in a simple and organized way.

It was built as a portfolio project to demonstrate modern Android development using **Kotlin**, **Jetpack Compose**, **MVVM**, and **Room**.

---

## Features

- Add new study tasks
- View all saved tasks
- Mark tasks as completed
- Filter tasks by:
  - All
  - Pending
  - Completed
- View quick summary counts
- Persistent local storage with Room

---

## Tech Stack

- **Kotlin**
- **Jetpack Compose**
- **MVVM Architecture**
- **Room Database**
- **StateFlow / Flow**
- **Navigation Compose**
- **Material 3**

---

## Architecture

StudyFlow follows the **MVVM** pattern for clean separation of concerns.

### Flow
UI → ViewModel → Repository → DAO → Room Database

### Layers
- **UI**: Compose screens and reusable components
- **ViewModel**: manages UI state and user actions
- **Repository**: abstracts data access
- **DAO / Room**: handles local database operations

---

## Project Structure

```text
com.phil.studyflow
│
├── data
│   ├── local
│   └── repository
├── model
├── ui
│   ├── component
│   ├── navigation
│   ├── screen
│   └── theme
├── util
├── viewmodel
└── MainActivity.kt
