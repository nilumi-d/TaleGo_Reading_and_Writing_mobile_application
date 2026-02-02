# TaleGo - Reading and Writing Mobile Application

A modern Android mobile application that combines reading and writing capabilities, allowing users to discover, share, and create stories in an engaging social platform.

## Overview

TaleGo is an innovative reading and writing application built with Android that provides a seamless experience for book lovers and aspiring writers. Users can browse featured stories, listen to audiobook content, manage their personal library, and share their own creative works with the community.

## Features

### Core Features
- **User Authentication**
  - Sign-up and login functionality
  - Secure user profile management

- **Story Discovery**
  - Browse featured and trending stories
  - Search functionality for finding content
  - Personalized reading recommendations

- **Reading & Listening**
  - Choose between reading text or listening to audiobooks
  - Smooth reading experience with navigation controls
  - Now Playing screen for audiobook playback

- **Content Creation**
  - Write and publish your own stories
  - Multi-media support (text, images)
  - Publish stories to the community

- **Library Management**
  - Save and organize your favorite stories
  - Track reading progress
  - Access reading history

- **Social Features**
  - User profiles with follow functionality
  - View follower/following lists
  - User engagement and community interaction

- **User Preferences**
  - Customizable app settings
  - Dark mode support
  - Notification preferences

## Technical Stack

### Architecture
- **Language:** Kotlin & Java
- **Minimum SDK:** 24
- **Target SDK:** 36
- **Compile SDK:** 36
- **Java Version:** 11

### Libraries & Dependencies
- **AndroidX Core:** kotlin-ktx, appcompat
- **UI Framework:** Material Design 3
- **Layout:** ConstraintLayout
- **Testing:** JUnit, Espresso

### Build Tools
- **Build System:** Gradle (Kotlin DSL)
- **Gradle Version:** Latest wrapper included
- **Build Configuration:** app/build.gradle.kts

## Project Structure

```
TaleGo_Reading_and_Writing_mobile_application/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/example/
│   │       │   └── (Activity and Java source files)
│   │       ├── res/
│   │       │   ├── layout/         (XML layout files)
│   │       │   ├── drawable/       (UI drawable resources)
│   │       │   ├── values/         (Strings, colors, styles)
│   │       │   ├── values-night/   (Dark mode resources)
│   │       │   ├── anim/          (Animation resources)
│   │       │   ├── mipmap-*/      (App icons in various densities)
│   │       │   └── xml/           (XML configuration files)
│   │       └── AndroidManifest.xml
│   ├── build.gradle.kts
│   └── proguard-rules.pro
├── gradle/
├── build.gradle.kts
├── settings.gradle.kts
└── gradle.properties
```

### Key Activities

- **SplashActivity** - Application entry point with splash screen
- **MainActivity** - Main hub activity
- **OnboardingActivities** (1, 2, 3) - User onboarding flow
- **SignUpActivity** - User registration
- **LoginActivity** - User authentication
- **HomepageActivity** - Main content feed and featured stories
- **ReadOrListenActivity** - User choice selection
- **ReadingActivity** - Story reading interface
- **NowListeningActivity** - Audiobook playback interface
- **LibraryActivity** - User's saved stories and library
- **ProfileActivity** - User profile and social features
- **WriteStoryActivity** - Story creation and publishing
- **SettingsActivity** - App preferences and configuration

## Installation & Setup

### Prerequisites
- Android Studio (latest version recommended)
- JDK 11 or later
- Android SDK with API level 36+

### Steps

1. **Clone the Repository**
   ```bash
   git clone https://github.com/nilumi-d/TaleGo_Reading_and_Writing_mobile_application.git
   cd TaleGo_Reading_and_Writing_mobile_application
   ```

2. **Open in Android Studio**
   - Open Android Studio
   - Select "Open an Existing Project"
   - Navigate to the project directory
   - Click "Open"

3. **Build the Project**
   ```bash
   ./gradlew build
   ```

4. **Run the Application**
   - Connect an Android device or start an emulator
   - Click "Run" or press `Shift + F10`
   - Select your target device

### Gradle Build

The project uses Gradle with Kotlin DSL. To build from command line:

```bash
# Debug build
./gradlew assembleDebug

# Release build
./gradlew assembleRelease

# Run tests
./gradlew test

# Run Android tests
./gradlew connectedAndroidTest
```

## UI/UX Features

### Visual Design
- **Material Design Principles** for modern, intuitive interface
- **Custom Drawables** for branding (featured_gradient_bg, button_orange_selector, etc.)
- **Smooth Animations** (fade_in, zoom_in_out) for polished transitions
- **Bottom Navigation** for easy access to main sections
- **Dark Mode Support** with dedicated night-time resources

### Responsive Layouts
- **ConstraintLayout** for flexible, responsive UI
- **Support for Multiple Screen Sizes** (hdpi, mdpi, xhdpi, xxhdpi, xxxhdpi)
- **RTL Support** for international accessibility

## Configuration Files

### build.gradle.kts
Main configuration file containing:
- App ID: `com.example.talego`
- Version: 1.0
- Kotlin JVM Target: 11
- Dependencies management

### AndroidManifest.xml
Defines:
- Application structure and activities
- Required permissions
- App theme and icons
- Screen orientation constraints

### gradle.properties
Contains project-wide Gradle settings and properties.

## Support

For issues, feature requests, or questions, please open an issue on the GitHub repository.

**Current Version:** 1.0
