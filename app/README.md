# Sky-Style

Sky-Style is an Android application that helps users choose a general outfit style based on selected cities and weather conditions.

The app uses mock data for cities, weather, and clothing, which are manually created and stored in Firebase. Therefore, all cities and weather conditions are conditional and used for demonstration and testing purposes.

---

## Features

- Select a city from a predefined list
- View weather conditions (temperature-based, mock data)
- Choose outfit suggestions based on:
    - Clothing category
    - Clothing style
    - Temperature
- Google Maps integration for city visualization
- Offline data support using local database
- User authentication using Firebase Authentication

---

## Technologies Used

- **Kotlin**
- **MVVM architecture**
- **Clean Architecture**
- **Room Database** (offline-first data storage)
- **DataStore** (saving selected temperature)
- **Firebase**
    - Firebase Authentication
    - Firebase as a backend for mock APIs
- **Google Maps SDK** *(API key expires in 30 days)*
- **Coroutines & Flow**
- **Hilt (Dependency Injection)**

---

## Data Handling

- All data is fetched from Firebase-based mock APIs
- Data is saved locally in Room database on first load
- The app works with cached data after initial fetch
- Temperature value is stored using DataStore

---

## How to Run the Project

1. Clone the repository
2. Open the project in Android Studio
3. Add your Google Maps API key to `local.properties` or `strings.xml`
4. Sync Gradle
5. Run the app on an emulator or physical device

---

## Notes

- City and weather data are not real and are used only for testing purposes
- Google Maps API key has a limited validity period (30 days)

---

## Author

**Irma Kapanadze**
