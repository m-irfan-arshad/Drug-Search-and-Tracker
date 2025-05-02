# MediTrack

**Project Overview**

MediTrack is an Android application that enables users to search for drugs, view detailed information, and track their medication usage. The app integrates with the National Library of Medicine's RxNorm APIs to provide accurate and up-to-date drug data. MediTrack leverages modern Android development practices and a robust tech stack to ensure a smooth, scalable, and maintainable experience.

## Features
- Search for drugs using the RxNorm API
- View detailed drug information
- Track medication usage and history
- Modern UI with Jetpack Compose
- Local data storage with Room
- Dependency injection with Hilt
- Network operations with Retrofit
- Logging with Timber

## Tech Stack

- **Language:** Kotlin 2.1.20
- **Java Version:** 17
- **Android Gradle Plugin:** 8.6.0
- **Minimum SDK:** 29
- **Target SDK:** 34
- **Compile SDK:** 34
- **Build System:** Gradle (Kotlin DSL)

### Core Libraries
- **Jetpack Compose:** Modern declarative UI toolkit for building native Android interfaces
- **Room:** SQLite database library for local data persistence
- **Hilt:** Dependency injection framework for Android
- **Retrofit & Gson:** Networking and JSON parsing
- **Timber:** Logging utility
- **JUnit, Espresso, Compose UI Test:** Testing frameworks for unit and UI tests

### Notable Dependencies
- `androidx.core:core-ktx`
- `androidx.lifecycle:lifecycle-runtime-ktx`
- `androidx.activity:activity-compose`
- `androidx.compose.*` (UI, Material3, Tooling, etc.)
- `androidx.room:room-runtime`, `room-ktx`, `room-compiler`
- `com.google.dagger:hilt-android`, `hilt-compiler`
- `com.squareup.retrofit2:retrofit`, `converter-gson`, `okhttp3:logging-interceptor`
- `com.jakewharton.timber:timber`

## Getting Started

1. Clone the repository
2. Open in Android Studio (Giraffe or newer recommended)
3. Sync Gradle and build the project
4. Run on an emulator or device (API 29+)

## License

This project is licensed under the MIT License. 