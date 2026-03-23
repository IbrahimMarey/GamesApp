# 🎮 Games App (RAWG API)

## 📌 Overview

This project is an Android application that allows users to browse video games by genre using the RAWG API.
The app demonstrates clean architecture, modern Android development practices, and proper UI state handling using Jetpack Compose.

---

## 🛠 Tech Stack

* **Language:** Kotlin
* **UI:** Jetpack Compose (Material 3)
* **Architecture:** MVVM + Clean Architecture
* **Async:** Kotlin Coroutines + Flow
* **Networking:** Retrofit 2
* **Dependency Injection:** Dagger Hilt

---

## 🧱 Architecture

The project follows **MVVM with Clean Architecture**

### Why MVVM?

* Clear separation of concerns
* Easy state management with Flow
* Lifecycle-aware
* Scalable and testable

---

## 📱 Features

### 🎮 Games List Screen

* Display games by selected genre
* Shows:

  * Game name
  * Game image
  * Game rating

#### Implemented Features:

* ✅ Pagination (load more on scroll)
* ✅ Local search (in-memory filtering)
* ✅ Genre selection using chips

#### States Handled:

* 🔄 Loading (initial + pagination)
* ❌ Error with retry
* 📭 Empty state (no results)

---

### 🎯 Game Details Screen

Displays:

* Game name
* Game image
* Release date
* Rating
* Description

---

## 🔌 API

* Source: RAWG API
* Endpoint:

```
https://api.rawg.io/api/games
```

---

## ⚠️ Assumptions / Shortcuts

* Genre list is predefined (not fetched from API)
* Pagination is handled manually using page numbers
* Description is fetched from game details endpoint

---

## 🚀 How to Run

1. Clone the repository
2. Open in Android Studio
3. Add your API key in:

```
Constants.kt
```

4. Run the app

---

## 📦 APK

You can download the APK from:
[Download APK](https://drive.google.com/file/d/1pO2TDlhEoifg1VfYWnGRoMrXjMLrOWJV/view?usp=drive_link)

---

## ⭐ Bonus Implementations

* Clean state handling using StateFlow
* Material 3 UI
* Proper pagination handling
* Genre filtering with chips

---

## 📌 Notes

This project focuses on **code quality, structure, and state management** rather than feature quantity, as per the task requirements.
