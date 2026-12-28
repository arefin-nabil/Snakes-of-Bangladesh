# Snakes of Bangladesh

An Android application (`com.binarybardbd.snakesofbangladesh`) providing information about the snakes of Bangladesh, snakebite guidance, emergency hospital directories, and snake rescuer contacts.

## Features

- **Snake Species Directory**: Browse snakes categorized into Venomous, Mid-Venomous, Non-Venomous, and Sea Snakes, with detailed species profiles and zoomable images.
- **Snakebite & Emergency Support**: Access snakebite guidance, emergency contacts, and medical college / district (zela) hospital lists.
- **Rescuer Network**: Find nearby snake rescuers, submit rescue requests, or apply to become a rescuer.
- **Educational Resources**: Read articles, browse books and awareness posters, and explore frequently asked Q&A.
- **Push Notifications**: Firebase Cloud Messaging (FCM) and In-App Messaging integration.

## Tech Stack

- **Language**: Java (Java 11)
- **Android SDK**: `minSdk 24`, `targetSdk 36`, `compileSdk 36`
- **Build System**: Gradle (AGP `8.11.2`)
- **UI & Media**: AndroidX (`AppCompat`, `ConstraintLayout`, `SwipeRefreshLayout`, `Core SplashScreen`), Material Components (`1.12.0`), Lottie, Glide, PhotoView, SSP/SDP
- **Networking & Services**: Volley, Firebase (`firebase-analytics`, `firebase-messaging`, `firebase-inappmessaging-display`), Google Mobile Ads (`play-services-ads`, `SmartAdmob`)

## Getting Started

1. Clone the repository:
   ```bash
   git clone <repository-url>
   ```
2. Open the project in **Android Studio**.
3. Place your `google-services.json` in the `app/` directory if required for your Firebase environment.
4. Build the debug APK:
   ```bash
   ./gradlew assembleDebug
   ```
   On Windows:
   ```cmd
   gradlew.bat assembleDebug
   ```

## Project Structure

- `app/src/main/java/com/binarybardbd/snakesofbangladesh/`
  - `homefragments/` — Main home, articles, Q&A, rescuer, and web views
  - `snakefragments/` — Categorized snake list fragments
  - `listfragments/` — Hospital, rescuer, emergency, Q&A, article, and photo viewer fragments
  - `allfragments/` — Detail, snakebite, books, poster, and rescuer request fragments
  - `adapter/` & `models/` — RecyclerView/Tab adapters, data fetching, and models
- `app/src/main/res/` — Layouts, drawables, menus, and resources
