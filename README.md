# WeatherNow ☁️

A clean, modern single-screen Android Weather application built with **Jetpack Compose**, **Retrofit**, **Kotlin Coroutines**, **ViewModel**, and **StateFlow** following **Clean Architecture** guidelines.

---

## 📱 Screenshots & Preview

| Home Screen (Mist) | Home Screen (Clear) |
| :---: | :---: |
| <img src="app/src/main/res/drawable/preview1.png" width="280" alt="Home Screen - Mist" /> | <img src="app/src/main/res/drawable/preview2.png" width="280" alt="Home Screen - Clear" /> |

| Forecast & Details | Manage Cities Screen |
| :---: | :---: |
| <img src="app/src/main/res/drawable/preview3.png" width="280" alt="Forecast and Details" /> | <img src="app/src/main/res/drawable/manage_city.png" width="280" alt="Manage Cities" /> |

---

## ✨ Key Features

- 🔍 **Live City Search**: Instant weather lookup by city name worldwide using OpenWeatherMap REST API.
- 🎨 **Dynamic Animated Sky Background**: Real-time 60fps fluid gradient background that dynamically adapts based on live weather conditions (Sunny, Rainy, Cloudy, etc.).
- 💎 **Glassmorphism UI**: Translucent Material 3 cards displaying weather metrics cleanly over the animated sky background.
- 📊 **Essential Weather Metrics**: Displays current temperature, condition, location (City, Country), Humidity (%), Wind Speed (m/s), Air Pressure (hPa), and Feels Like temperature.
- ⚡ **Reactive State Management**: Sealed Interface UI state handling (`Idle`, `Loading`, `Success`, `Error`) powered by `StateFlow`.

---

## 🏗️ Architecture & Tech Stack

WeatherNow is built using modern Android development practices and **Clean Architecture**:

- **Language**: [Kotlin](https://kotlinlang.org/)
- **UI Toolkit**: [Jetpack Compose](https://developer.android.com/jetpack/compose) (Material 3)
- **Networking**: [Retrofit 2](https://square.github.io/retrofit/) + [Gson Converter](https://github.com/google/gson)
- **Asynchronous Processing**: [Kotlin Coroutines](https://kotlinlang.org/docs/coroutines-overview.html) (`Dispatchers.IO`, `viewModelScope`)
- **State Management**: [ViewModel](https://developer.android.com/topic/libraries/architecture/viewmodel) + `StateFlow`
- **Data Pattern**: Repository Pattern (Decoupling data sources from UI state logic)

---

## 🔄 Application Data Flow

```text
[ User Action ] ➔ Compose UI ➔ WeatherViewModel ➔ WeatherRepository ➔ Retrofit API Service
                                                                              │
[ Screen Update ] ◄─ Compose UI ◄─ StateFlow ◄─ WeatherViewModel ◄─ JSON Response ─┘
```

---

## 🚀 Setup & Installation

1. **Clone the Repository**:
   ```bash
   git clone https://github.com/YOUR_USERNAME/WeatherNow.git
   cd WeatherNow
   ```

2. **Obtain an OpenWeatherMap API Key**:
   - Register a free account at [OpenWeatherMap](https://openweathermap.org/api).
   - Copy your 32-character API key.

3. **Configure API Key Locally**:
   - Open `local.properties` in the project root directory.
   - Add your API key at the bottom:
     ```properties
     WEATHER_API_KEY=your_actual_api_key_here
     ```

4. **Build & Run**:
   - Open the project in **Android Studio**.
   - Sync Gradle project files and click **Run ▶️**!
