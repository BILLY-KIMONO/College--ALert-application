# College Alert Application

A beginner-friendly Android app that sends notifications about campus events to students.

## Features

- Receive notifications for seminars, exams, fests, and important notices
- Store events in Firebase Realtime Database

## Tech Stack

- Android (Java)
- Firebase (Notifications and Realtime Database)

## Setup

1. **Prerequisites:**
   - Android Studio or VS Code with Android extensions
   - Android SDK
   - Java 8+

2. **Firebase Setup:**
   - Create a Firebase project in the Firebase console
   - Enable Realtime Database and set database rules to allow read/write during development
   - Enable Cloud Messaging for push notifications
   - Download `google-services.json` from Firebase Project Settings and place it in the `app/` directory, replacing the placeholder file

3. **Event Storage:**
   - Add events under the `events` node in Realtime Database
   - Each event should include `title`, `description`, `date`, and `type`

4. **Build and Run:**
   - Open the project in Android Studio or VS Code with Android extensions
   - Sync Gradle files
   - Run on an emulator or Android device

## Usage

- The app displays a simple interface
- Notifications will be sent via Firebase when events are added to the database

## Note

This is a basic implementation. For production, enhance the UI, add event management features, etc.