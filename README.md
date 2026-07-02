# 📋 Personal Task Manager

An Android application built with **Kotlin** as part of my Android Development Internship. This app demonstrates core Android development concepts including local database storage, REST API integration, RecyclerView, Navigation between screens, and persistent login using SharedPreferences.

---

## ✨ Features

- 🔐 **Login & Session Management** — Login with any username/password. Session persists using SharedPreferences so you don't have to log in every time
- 📋 **Task List** — View all your tasks in a clean RecyclerView list with priority colour indicators
- ➕ **Add Tasks** — Create tasks with a title, description, and priority level (High / Medium / Low)
- 📄 **Task Detail** — View full task details, mark tasks as done, or delete them
- 🌐 **Quote of the Day** — Fetches a motivational quote from a live REST API using Retrofit every time you open the app
- 💾 **Offline Storage** — All tasks are saved locally using Room Database and persist even after closing the app
- 🚪 **Logout** — Clears session and returns to login screen

---

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| **Kotlin** | Primary programming language |
| **XML** | UI Layouts |
| **Room Database** | Local persistent storage for tasks |
| **Retrofit** | REST API calls (Quote of the Day) |
| **SharedPreferences** | Login session management |
| **RecyclerView** | Scrollable task list |
| **Intents** | Navigation between screens |
| **Executors** | Background thread management for database operations |

---

## 📁 Project Structure

```
app/src/main/java/com/example/personaltaskmanager/
│
├── LoginActivity.kt          # Login screen with validation
├── HomeActivity.kt           # Main screen with task list and quote
├── AddTaskActivity.kt        # Add new task form
├── TaskDetailActivity.kt     # Task detail, mark done, delete
│
├── model/
│   └── Task.kt               # Room Entity — data class for a task
│
├── database/
│   ├── TaskDao.kt            # Room DAO — all database queries
│   └── TaskDatabase.kt       # Room Database — singleton entry point
│
├── adapter/
│   └── TaskAdapter.kt        # RecyclerView Adapter + ViewHolder
│
├── network/
│   ├── ApiService.kt         # Retrofit API interface
│   ├── QuoteResponse.kt      # Model for API response
│   └── RetrofitClient.kt     # Retrofit singleton setup
│
└── utils/
    └── PrefsHelper.kt        # SharedPreferences helper class
```

---

## 🏗️ Architecture & Concepts Used

### Room Database
Three-component setup:
- `@Entity` — Task data class mapped to a SQLite table
- `@Dao` — Interface with `@Insert`, `@Update`, `@Delete`, `@Query` operations
- `@Database` — Abstract class connecting Entity and DAO, implemented as a Singleton

### Retrofit
- `ApiService` interface with `@GET` annotation
- `RetrofitClient` object (Kotlin singleton) with base URL and Gson converter
- Async calls using `.enqueue()` with `onResponse` / `onFailure` callbacks

### RecyclerView
- Custom `TaskAdapter` extending `RecyclerView.Adapter`
- `TaskViewHolder` holding view references for one row
- `onCreateViewHolder` → inflate layout
- `onBindViewHolder` → bind data to views
- `getItemCount` → return list size

### Navigation (Intents)
- Explicit intents for screen-to-screen navigation
- Data passed using `putExtra` / `getStringExtra`
- `FLAG_ACTIVITY_CLEAR_TASK` used for logout to clear back stack

### SharedPreferences
- Login state stored as Boolean
- Username stored as String
- Cleared on logout using `.clear().apply()`

---

## 🚀 Getting Started

### Prerequisites
- Android Studio (latest version)
- Android device or emulator running API 21+
- Internet connection (for quote API)

### Installation

1. Clone the repository:
```bash
git clone https://github.com/YOURUSERNAME/PersonalTaskManager.git
```

2. Open in Android Studio:
```
File → Open → Select the PersonalTaskManager folder
```

3. Wait for Gradle sync to complete

4. Run the app:
```
Press the green ▶ Run button or Shift + F10
```

### Usage
1. Enter any username and a password (minimum 4 characters)
2. Tap **SIGN IN**
3. Tap **+ ADD NEW TASK** to create a task
4. Set a title, optional description, and priority
5. Tap the task in the list to view details
6. Mark as done ✅ or delete 🗑️
7. Tap **Logout** to return to login screen

---

## 📡 API Used

**ZenQuotes API**
- URL: `https://zenquotes.io/api/random`
- Returns a random motivational quote
- No API key required
- Used to display Quote of the Day on the home screen

---

## 📚 What I Learned Building This

- How Android Activity Lifecycle works in a real app (onCreate, onResume for list refresh)
- How to structure an Android project with proper packages
- How Room Database works — Entity → DAO → Database → Activity
- Why database operations must run on a background thread (Executors)
- How Retrofit converts JSON responses to Kotlin data classes automatically
- How RecyclerView recycles Views for memory efficiency
- How SharedPreferences persists small data across app restarts
- How Intents pass data between screens using putExtra/getExtra
- The importance of null safety in Kotlin (`?.`, `?:`, `!!`)

---

## 🔮 Future Improvements

- [ ] Add due dates and reminders for tasks
- [ ] Implement task categories/tags
- [ ] Add search and filter functionality
- [ ] Dark mode support
- [ ] Cloud sync with Firebase
- [ ] Notification reminders for pending tasks
- [ ] Statistics screen showing task completion rate

---

## 👩‍💻 Author

Mridu J
Android Development Intern
Built as part of internship learning — July 2026

---

## 📄 License

This project is open source and available under the [MIT License](LICENSE).
