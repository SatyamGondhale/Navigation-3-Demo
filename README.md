# 🚀 Jetpack Compose Navigation 3 - Learning Project

A hands-on sample project to learn **Jetpack Compose Navigation 3** using the **official Android documentation**.

Instead of building everything in a single commit, this repository is organized into multiple Git branches where each branch introduces a new Navigation 3 concept with simple and incremental examples.

The project starts from **basic navigation** and gradually evolves into a production-style architecture featuring:

- Typed Destinations
- Nested Navigation
- Saveable Screen State
- NavEntry Decorators
- Navigation Metadata
- Custom Scenes
- Scene Strategies
- Animated Destinations
- Feature-based Modularization

# Official Documentation References

This project is based on the official Android Navigation 3 documentation.

- Navigation 3 Overview
- Get Started
- Basics
- Save State
- Metadata
- Modularization
- Scenes
- Scene Decorators
- Animate Destinations
- NavEntry Decorators

# Branch-wise Learning Journey

## 1️⃣ master

### Concepts Covered

- Initial Project Setup
- Compose Application
- Basic Project Structure

## 2️⃣ typed-destinations

### Concepts Covered

- Typed Destinations
- NavKey
- Kotlin Serialization
- Type-safe Navigation

### Example

Instead of:

```kotlin
navigate("movieDetail/10")
```

Navigation 3 encourages:

```kotlin
MovieDetail(
    movieId = 10,
    movieName = "Avengers"
)
```

### Key Learnings

- Compile-time safety
- No route parsing
- Strongly typed arguments
- Easier refactoring

## 3️⃣ nested-navigations

### Concepts Covered

- Nested Navigation Flow
- Parent → Child Navigation
- Passing data between destinations

### Navigation Flow

```
Home
    ↓
Movie List
    ↓
Movie Detail
    ↓
Reviews
```

### Key Learnings

Navigation naturally grows as a tree while still using a single `NavBackStack`.


## 4️⃣ saved-screen-state

### Concepts Covered

- `rememberSaveable`
- State Restoration
- UI State Preservation

### Example

State that survives navigation:

- Search text
- TextField values
- Scroll position
- Selected tab

## 5️⃣ naventry-decorators

### Concepts Covered

- `rememberSaveableStateHolderNavEntryDecorator()`
- `rememberViewModelStoreNavEntryDecorator()`

### Purpose

Decorators wrap **individual destinations**.

#### SaveableStateHolder Decorator

Preserves UI State for every destination.

#### ViewModelStore Decorator

Creates an independent `ViewModelStoreOwner` for every NavEntry.

### Key Learnings

Decorators provide navigation infrastructure without adding code to every screen.


## 6️⃣ navigation-meta-data

### Concepts Covered

- Metadata Keys
- Navigation Metadata
- Destination Metadata

Example:

```kotlin
metadata {
    put(IsPremiumMovieKey, true)
    put(OpenedFromKey, "Home")
}
```

### Key Learnings

Metadata is **not** intended to be consumed inside destination composables.

Instead, it is consumed by:

- Navigation System
- Scene System
- Animation System
- Decorators

## 7️⃣ scenes

### Concepts Covered

- Scene
- SceneStrategy
- Custom Scene
- Master-Detail Layout

### Key Learnings

Navigation decides:

> **Where to navigate**

Scene decides:

> **How to present the destination**

Implemented:

- Custom Scene
- Custom SceneStrategy
- Single Pane Scene
- Master Detail Scene

Example:

```
+----------------+----------------------+

 Movie List      Movie Detail

+----------------+----------------------+
```

using the **same BackStack**.

---

## 8️⃣ scene-decorators

### Concepts Covered

- Scene Decorators
- Scene-level UI Customization

### Key Learnings

Unlike NavEntry Decorators, Scene Decorators wrap the **entire Scene**.

Typical responsibilities:

- Shared Scaffold
- Top App Bar
- Navigation Rail
- Insets
- Adaptive Layouts

> **Note:** This project focuses on understanding the concept rather than implementing a complete production Scene Decorator.


## 9️⃣ animate-destinations

### Concepts Covered

- Global Transitions
- Destination-specific Transitions
- Metadata-driven Animations

Implemented:

- Horizontal Navigation Animation
- Custom Destination Animation
- Predictive Back Animation

### Key Learnings

Animations belong to the **navigation layer**, not individual screens.


## 🔟 modularization

### Concepts Covered

Feature-based Navigation Organization.

Instead of keeping everything inside:

```
AppNavigation.kt
```

Navigation registration is divided into feature-specific files.

Example:

```
HomeNavigation.kt

MovieNavigation.kt

ProfileNavigation.kt

SettingsNavigation.kt
```

Each feature owns:

- Screens
- Navigation Entries
- Future ViewModels
- Business Logic

### Benefits

- Better separation of concerns
- Easier maintenance
- Easier scaling
- Ready for Multi-module projects

# 💡 Key Takeaways

## Typed Navigation

Navigation 3 promotes strongly typed destinations instead of String-based routes.

---

## NavBackStack

Navigation state is entirely driven by `NavBackStack`.

---

## NavEntry Decorators

Decorators provide navigation infrastructure while keeping screens clean.

---

## Navigation Metadata

Metadata is intended for the navigation framework and infrastructure rather than destination composables.

---

## Scenes

Scenes separate **Navigation** from **Presentation**.

This makes it easy to build adaptive layouts for:

- Tablets
- Foldables
- Large Screens

without changing navigation logic.


## Modularization

Each feature owns its own navigation registration.

This makes applications easier to:

- Maintain
- Scale
- Convert into Multi-module projects

---

# 🚀 Future Improvements

Possible future enhancements include:

- ViewModel + SavedStateHandle
- Deep Links
- Multiple BackStacks
- Bottom Navigation
- Adaptive Navigation Suite
- Multi-module Gradle Project
- Tablet/Foldable Responsive Layouts
- Shared Element Transitions

---

# 🙏 Acknowledgements

This project was built while learning **Jetpack Compose Navigation 3** using the **official Android documentation**, with each Git branch representing a focused learning milestone.

The goal of this repository is to provide a **simple, practical, and incremental** learning path for developers exploring Navigation 3.
