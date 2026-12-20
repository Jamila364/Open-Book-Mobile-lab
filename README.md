# Campus Emergency Alert

**Campus Emergency Alert** is a native Android application built in Java and XML to help students and campus staff quickly send emergency alerts, manage emergency contacts, and keep track of alert history.

---

## Features

- **Quick Alert Dispatch** – Send emergency alerts from a dedicated screen (`SendAlertActivity`) designed for fast access during urgent situations.
- **Emergency Contacts Management** – Add, view, and manage trusted emergency contacts (`ContactsActivity`).
- **Alert History Log** – View a structured list of previously sent alerts (`HistoryActivity`) using a custom adapter (`AlertAdapter`) and item layout (`item_alert.xml`).
- **Local Database Storage** – Stores alert records and contact information locally on the device using SQLite (`DatabaseHelper`).
- **Light & Dark Theme Support** – Configured with both standard (`values/themes.xml`) and night (`values-night/themes.xml`) theme resources.

---

## App Screens & Components

| Screen / Component | Java Class | Layout File | Purpose |
| :--- | :--- | :--- | :--- |
| **Home Screen** | `MainActivity.java` | `activity_main.xml` | Main entry point and navigation hub for the app |
| **Send Alert** | `SendAlertActivity.java` | `activity_send_alert.xml` | Interface for composing and triggering an emergency alert |
| **Emergency Contacts** | `ContactsActivity.java` | `activity_contacts.xml` | Manage saved emergency contact details |
| **Alert History** | `HistoryActivity.java` | `activity_history.xml` | Display the list of past alerts |
| **Alert List Item** | `AlertAdapter.java` | `item_alert.xml` | Binds individual alert records into the history list |
| **Database Layer** | `DatabaseHelper.java` | — | Handles local SQLite database creation and queries |

---

## Tech Stack

- **Language:** Java
- **UI:** Android XML Layouts
- **Local Storage:** SQLite (`DatabaseHelper`)
- **Build System:** Gradle (`libs.versions.toml` version catalog)
- **Package Name:** `com.example.campusemergencyalert`

---

## Project Structure

```text
CampusEmergencyAlert/
├── app/
│   ├── build.gradle
│   ├── proguard-rules.pro
│   └── src/
│       ├── main/
│       │   ├── AndroidManifest.xml
│       │   ├── java/com/example/campusemergencyalert/
│       │   │   ├── AlertAdapter.java
│       │   │   ├── ContactsActivity.java
│       │   │   ├── DatabaseHelper.java
│       │   │   ├── HistoryActivity.java
│       │   │   ├── MainActivity.java
│       │   │   └── SendAlertActivity.java
│       │   └── res/
│       │       ├── drawable/
│       │       ├── layout/
│       │       │   ├── activity_contacts.xml
│       │       │   ├── activity_history.xml
│       │       │   ├── activity_main.xml
│       │       │   ├── activity_send_alert.xml
│       │       │   └── item_alert.xml
│       │       ├── mipmap-*/
│       │       ├── values/
│       │       │   ├── colors.xml
│       │       │   ├── strings.xml
│       │       │   └── themes.xml
│       │       ├── values-night/
│       │       │   └── themes.xml
│       │       └── xml/
│       ├── test/
│       └── androidTest/
├── gradle/
│   ├── libs.versions.toml
│   └── wrapper/
├── build.gradle
├── gradle.properties
└── settings.gradle
