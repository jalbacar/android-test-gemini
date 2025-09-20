º1# TestGemini Project

## Overview

TestGemini is an Android application built to demonstrate a modern Android development setup. It features a simple login screen interface.

## Tech Stack & Architecture

This project follows the **MVVM (Model-View-ViewModel)** architecture pattern.

*   **UI Layer (View):** Implemented entirely with **Jetpack Compose**, Android's modern declarative UI toolkit.
    *   `LoginScreen.kt`: Composable function defining the login UI.
    *   `components/`: Contains reusable Jetpack Compose UI components used across the application (e.g., `LoginButton.kt`, `PasswordTextField.kt`, `UserTextField.kt`).
*   **ViewModel Layer:** `LoginViewModel.kt` manages the UI state and business logic for the login screen.
    *   **State Management:** Utilizes **Kotlin Coroutines `StateFlow`** to expose UI state.
    *   **Lifecycle Awareness:** UI observes `StateFlow`s using `collectAsStateWithLifecycle()` from `androidx.lifecycle:lifecycle-runtime-compose` to ensure lifecycle-aware state collection.
    *   `viewModelScope` is used for launching coroutines tied to the ViewModel's lifecycle.
*   **Language:** **Kotlin** is used as the primary programming language.
*   **Build System:** **Gradle** with **Kotlin DSL (`.gradle.kts`)** for build scripts.
*   **Dependency Management:** Project dependencies are managed using **Gradle Version Catalogs (`libs.versions.toml`)**, promoting centralized and type-safe dependency declarations.

### Key Libraries & Technologies:

*   **Jetpack Compose:**
    *   `androidx.compose.ui`: Core UI components.
    *   `androidx.compose.material3`: Material Design 3 components.
    *   `androidx.compose.runtime`: Compose runtime and state management.
    *   `androidx.compose.foundation`: Basic building blocks and layout.
*   **AndroidX Lifecycle:**
    *   `androidx.lifecycle:lifecycle-viewmodel-compose`: For `viewModel()` composable function.
    *   `androidx.lifecycle:lifecycle-runtime-ktx`: Core lifecycle utilities.
    *   `androidx.lifecycle:lifecycle-runtime-compose`: For `collectAsStateWithLifecycle()`.
*   **Kotlin Coroutines:** Used for asynchronous operations and managing `StateFlow`.
*   **Gradle Version Catalog:** For managing dependencies.

## Project Structure

*   `app/src/main/java/com/jalbacar/testgemini/`: Main application source code.
    *   `MainActivity.kt`: The main entry point Activity.
    *   `components/`: Reusable UI components.
    *   `viewmodel/`: ViewModel classes.
    *   `views/`: Composable screen functions.
*   `app/src/main/res/`: Android resources (drawables, values, etc.).
*   `gradle/libs.versions.toml`: Gradle Version Catalog for dependency management.
*   `app/build.gradle.kts`: App-level Gradle build script.
*   `build.gradle.kts`: Project-level Gradle build script.

## Building and Running

1.  Clone the repository (if applicable).
2.  Open the project in Android Studio (latest stable version recommended).
3.  Allow Gradle to sync and download dependencies.
4.  Select the `app` configuration and run on an emulator or a physical device.

---

This README provides a basic overview. Further details can be explored directly within the codebase.
