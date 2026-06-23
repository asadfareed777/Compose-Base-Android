# Compose Catchup - Production-Ready Android Template

Compose Catchup is a comprehensive, production-ready Android base project template designed to jumpstart modern application development. It implements industry-standard practices, a clean architecture, and the latest Jetpack libraries.

## 🚀 Features

-   **Modular Clean Architecture**: Strict separation of concerns (Data, Domain, Presentation).
-   **Jetpack Navigation 3**: State-driven navigation system for modern Compose apps.
-   **Adaptive UI**: Responsive layouts using `Compose Material Adaptive` that adapt to phones, tablets, and foldables.
-   **Material Design 3**: Full implementation of M3 with dynamic color support and expressive theming.
-   **Dependency Injection**: Powered by Hilt for modularity and testability.
-   **Networking**: Retrofit + OkHttp with `NetworkResult` wrapper and logging.
-   **Persistence**: Room Database for local caching and DataStore for lightweight preferences.
-   **Security**: NDK (C++) integration for production secrets and optimized ProGuard rules.
-   **Build Flavors**: Pre-configured `staging` and `production` environments.
-   **Image Loading**: Optimized image loading with Coil Compose.
-   **Edge-to-Edge**: Full support for Android's edge-to-edge display requirements.

## 🏗️ Architecture

The project follows **MVVM (Model-View-ViewModel)** with **Clean Architecture** principles:

-   **Data Layer**: Contains API implementations (Retrofit), Databases (Room), Local Storage (DataStore), and Repository implementations.
-   **Domain Layer**: The core of the application logic. Contains Business Models, Repository Interfaces, and Use Cases. (Pure Kotlin, no Android dependencies).
-   **Presentation Layer**: UI logic using Jetpack Compose, ViewModels, Navigation routes, and UI-specific components/dialogs.

### Package Structure
```text
ttce.r600.composecatchup/
├── base/          # Base classes for Activity and ViewModel
├── data/          # Data layer: api, database, local, remote, repository, model
├── domain/        # Domain layer: model, repository, usecase
├── presentation/  # UI layer: screens, components, dialogs, navigation
├── di/            # Hilt Dependency Injection modules
├── native/        # JNI/NDK bridges
├── utils/         # Helper classes and extensions
└── ui/theme/      # Material 3 theme definitions
```

## 🛠️ Tech Stack

-   **Language**: Kotlin
-   **UI Framework**: Jetpack Compose
-   **Navigation**: Jetpack Navigation 3
-   **Adaptive**: Compose Material Adaptive
-   **DI**: Hilt
-   **Networking**: Retrofit, OkHttp, Moshi
-   **Persistence**: Room, DataStore
-   **Images**: Coil Compose
-   **NDK**: CMake, C++

## 📦 Build Flavors

| Flavor | BASE_URL | Suffix |
| :--- | :--- | :--- |
| **Staging** | `https://api.staging.example.com/` | `.staging` |
| **Production** | `https://api.example.com/` | None |

## 🛠️ Commands

-   **Build Staging Debug**: `./gradlew :app:assembleStagingDebug`
-   **Build Production Release**: `./gradlew :app:assembleProductionRelease`
-   **Run Unit Tests**: `./gradlew test`

## ➕ Adding a New Feature

1.  **Domain**: Define your `Model`, `Repository` interface, and `UseCase`.
2.  **Data**: Implement the `Repository` and add any necessary `Remote` or `Local` data sources (API/DAO).
3.  **DI**: Register your new repository and use case in `di/RepositoryModule.kt` and `di/UseCaseModule.kt`.
4.  **Presentation**:
    -   Create your `ViewModel` (extending `BaseViewModel`).
    -   Create your `Screen` composable.
    -   Define a new `Route` in `presentation/navigation/Routes.kt`.
    -   Add the route and screen to `MainNavigation` in `MainActivity.kt`.

## 🛡️ Security

-   **Secrets**: Store critical keys in `app/src/main/cpp/native-lib.cpp` and access them via `NativeLib.kt`.
-   **ProGuard**: Rules are configured in `app/proguard-rules.pro` to protect your code and reduce APK size.
