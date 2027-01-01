# Steps Log 🚶

A modern, lightweight, and privacy-first Android step tracker. Built entirely with Kotlin and Jetpack Compose, Steps Log runs efficiently in the background using hardware sensors and calculates active calorie burn based on dynamic cadence tracking.

**No ads, no gamification, and 100% offline data storage.**

<p align="center">
  <img src="pics/dashboard.jpg" alt="Steps Log Dashboard" width="220" />
  <img src="pics/history.jpg" alt="Steps Log History Calendar" width="220" />
  <img src="pics/notification.jpg" alt="Steps Log Foreground Notification" width="220" />
</p>
## 📥 Download & Install (Recommended)

You can install the latest signed release directly on your Android device without building from source:

1. Go to the [Releases](https://github.com/NickKalam/StepsLog/releases) page and download the **StepsLog v1.1** `.apk` file.
2. Open the downloaded APK and allow **Install from unknown sources** if prompted.
3. Launch the app and grant the required **Physical Activity** and **Notifications** permissions.

## 🛠 Tech Stack & Architecture

This project is built using modern Android development practices and the Jetpack library suite:

* **UI:** Jetpack Compose for a fully declarative UI layer.
* **Architecture:** MVVM (Model-View-ViewModel) with Clean Architecture principles (Repositories, UseCases).
* **Concurrency:** Kotlin Coroutines and Flow / StateFlow for asynchronous, reactive data streams.
* **Dependency Injection:** Dagger Hilt.
* **Local Storage:**
    * Room Database for persistent historical step data.
    * Preferences DataStore for lightweight user settings and daily totals.
* **Background Processing:** Foreground Services configured for the modern `health` service type.

## ✨ Key Features

* **Hardware Sensor Integration:** Utilizes `Sensor.TYPE_STEP_COUNTER` for accurate, low-battery step tracking.
* **Dynamic Calorie Calculation:** Calculates Metabolic Equivalent of Task (MET) by analyzing walking cadence (steps per minute) and user measurements to estimate active calories burned.
* **Month-by-Month History & Totals:** Interactive calendar view with month-by-month navigation and a circular cumulative monthly step summary.
* **Data Portability:** Complete CSV export and import functionality (`stepslog_backup.csv`), allowing users to back up or migrate their step history via the Android Storage Access Framework.
* **Fully Localized:** Multi-language support out of the box (English, Greek, German, French, Spanish, Italian, Portuguese, Russian).

## 🧠 Technical Challenges Solved

**1. Efficient Background Tracking & Batching**  
To prevent OS-level background restrictions from killing the tracker, the app utilizes a Foreground Service bound to a custom notification channel. Database writes to Room and DataStore are batched and processed sequentially via Coroutines to optimize battery life and prevent race conditions during wake-up bursts.

**2. State Preservation, Reboots & Recovery**  
Hardware step sensors reset on device reboot, and services can be restarted by the OS. `StepsSensorListener` and `StepTrackingService` detect baseline drops across power cycles, recover missing active minutes after service restarts, and enforce proactive midnight date rollovers so no steps are lost or duplicated.

**3. Proportional Active Time & Calorie Accuracy**  
Walking minutes and kcal calculations use proportional active time alongside cadence clamping to prevent calorie inflation during buffered sensor events.

**4. Reactive UI Lifecycle**  
The UI layer safely observes data streams using `collectAsStateWithLifecycle()`, ensuring that database queries and Flow emissions pause when the app is minimized, preventing memory leaks and unnecessary CPU cycles.

## 🚀 Build from Source

### Prerequisites
* Android Studio (Latest stable version)
* A physical Android device (emulators do not natively support hardware step sensors)

### Build Instructions
1. Clone the repository:
   ```bash
   git clone [https://github.com/NickKalam/StepsLog.git](https://github.com/NickKalam/StepsLog.git)
2. Open the project in Android Studio.
3. Sync Gradle and run the app on your physical device.
4. Grant the required Physical Activity and Notifications permissions upon launch.

### GitHub Release Notes — `v1.1`

```markdown
## What's New in Steps Log v1.1

### ✨ Features & UI
* Added a **circular monthly steps summary** in the History tab displaying cumulative steps for the selected month.
* Refactored History calendar to support **month-by-month navigation**.

### 🐛 Fixes & Accuracy
* Fixed **missing active minutes recovery** after background service restarts.
* Improved **walking minutes and calorie (kcal) calculations** using proportional active time.
* Updated default CSV export filename to **`stepslog_backup.csv`**.

### 📦 Installation
Download the signed APK attached below, install it on your Android device (allow unknown sources if prompted), and grant **Physical Activity** and **Notifications** permissions on first launch.