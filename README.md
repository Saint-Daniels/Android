# Saint Daniels Healthcare Rewards - Android App

Native Android application for Saint Daniels Healthcare Rewards platform, built with Kotlin and Jetpack Compose.

## Overview

The Saint Daniels Healthcare Rewards Android app provides a comprehensive platform for managing healthcare rewards and private subsidies on Android devices. The app allows users to:

- **Track Rewards**: Monitor private subsidy balance in real-time with interactive charts
- **Engage with Campaigns**: View and interact with health brand campaigns to earn rewards
- **Find Pharmacies**: Discover nearby pharmacies in the network using location services
- **Manage Transactions**: View complete transaction history with detailed information
- **Submit Applications**: Complete health insurance enrollment applications with digital signature
- **Access Resources**: Browse program guides, documents, and support materials

## Features

- **Native Android Experience**: Built with Jetpack Compose for a modern, responsive interface
- **Authentication**: Secure login with email/password and Google Sign-In support via Auth0
- **Dashboard**: Comprehensive dashboard with tabs for Balance, Mailbox, Pharmacy Network, and Transaction History
- **Real-time Balance Tracking**: Interactive charts showing balance history across multiple time periods
- **Ad Campaign Mailbox**: Gmail-style interface for viewing and engaging with health brand campaigns
- **Pharmacy Network**: Location-based pharmacy finder with search functionality
- **Multi-step Application Form**: Complete enrollment process with signature capture
- **Resources Library**: Access to program guides, documents, and support materials
- **Profile Management**: Account settings, notifications, and privacy controls

## Requirements

- Android Studio Hedgehog (2023.1.1) or later
- Android SDK 24 (Android 7.0) or higher
- Target SDK 34 (Android 14)
- Kotlin 1.9.20 or later
- Gradle 8.2.0 or later

## Project Structure

```
SaintDanielsAndroid/
├── app/
│   ├── src/main/
│   │   ├── java/com/saintdaniels/healthcare/
│   │   │   ├── MainActivity.kt
│   │   │   ├── data/
│   │   │   │   ├── AuthenticationManager.kt
│   │   │   │   ├── APIService.kt
│   │   │   │   └── models/
│   │   │   │       ├── DashboardModels.kt
│   │   │   │       └── ApplicationModels.kt
│   │   │   └── ui/
│   │   │       ├── theme/
│   │   │       ├── navigation/
│   │   │       └── screens/
│   │   ├── res/
│   │   └── AndroidManifest.xml
│   └── build.gradle.kts
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
```

## Getting Started

### Installation

1. **Clone the repository:**
   ```bash
   git clone https://github.com/Saint-Daniels/Android.git
   cd Android
   ```

2. **Open the project in Android Studio:**
   - Open Android Studio
   - Select "Open an Existing Project"
   - Navigate to the cloned repository folder
   - Click "OK"

3. **Sync Gradle:**
   - Android Studio will automatically sync Gradle dependencies
   - Wait for the sync to complete

4. **Configure the project:**
   - Update the `applicationId` in `app/build.gradle.kts` if needed
   - Add your API endpoints in `APIService.kt`
   - Configure Auth0 credentials in `AuthenticationManager.kt`

5. **Build and Run:**
   - Connect an Android device or start an emulator
   - Click the "Run" button or press `Shift + F10`
   - Select your target device
   - The app will build and launch

### Configuration

#### API Configuration

Update the base URL in `APIService.kt`:

```kotlin
private const val BASE_URL = "https://your-api-domain.com/api"
```

#### Auth0 Configuration

1. Add your Auth0 credentials to `strings.xml`:
   ```xml
   <string name="auth0_domain">your-domain.auth0.com</string>
   <string name="auth0_client_id">your_client_id</string>
   ```

2. Update `AuthenticationManager.kt` to use Auth0 SDK

#### Location Services

The app requests location permissions to find nearby pharmacies. Ensure `AndroidManifest.xml` includes:

- `ACCESS_FINE_LOCATION`
- `ACCESS_COARSE_LOCATION`

## Architecture

### MVVM Pattern

The app follows the Model-View-ViewModel architecture:

- **Models**: Data structures and business logic (`DashboardModels.kt`, `ApplicationModels.kt`)
- **Views**: Jetpack Compose UI screens
- **ViewModels**: State management and business logic (to be implemented)
- **Repository**: Data layer abstraction (to be implemented)

### State Management

- `State` and `MutableState` for local UI state
- `Flow` and `StateFlow` for reactive data streams
- `remember` and `rememberCoroutineScope` for Compose state

## Key Components

### Authentication

- `AuthenticationManager`: Handles user authentication and session management using DataStore
- `LoginScreen`: Login screen with email/password and Google Sign-In

### Dashboard

- `DashboardScreen`: Main dashboard with tab navigation
- `BalanceTab`: Balance display with charts and statistics
- `MailboxTab`: Ad campaign mailbox interface
- `PharmacyNetworkTab`: Pharmacy finder with location services
- `TransactionHistoryTab`: Transaction list with filtering

### Application

- `ApplicationScreen`: Multi-step enrollment form
- Form steps for personal info, family info, address, insurance, review, and signature

### Resources

- `ResourcesScreen`: Document library with categorized resources
- Links to program guides, policies, and support materials

## Dependencies

- **Jetpack Compose**: Modern UI toolkit
- **Material 3**: Material Design components
- **Navigation Compose**: Navigation between screens
- **Retrofit**: HTTP client for API calls
- **Gson**: JSON serialization
- **DataStore**: Data persistence
- **Auth0 SDK**: Authentication
- **Google Play Services**: Location and Maps
- **Coroutines**: Asynchronous programming

## API Integration

The app includes a comprehensive API service layer (`APIService.kt`) for:

- Authentication endpoints
- Dashboard data (balance, ads, transactions)
- Pharmacy network data
- Application submission

### Example API Call

```kotlin
val balanceData = apiService.fetchBalanceData()
```

## Building for Production

1. **Generate a signed APK:**
   - Build > Generate Signed Bundle / APK
   - Follow the wizard to create a keystore
   - Select "Release" build variant

2. **Configure ProGuard:**
   - Update `proguard-rules.pro` with necessary rules
   - Enable ProGuard in `build.gradle.kts`

## Future Enhancements

- [ ] ViewModel implementation for better state management
- [ ] Repository pattern for data layer
- [ ] Push notifications for campaign alerts
- [ ] Receipt scanning with camera
- [ ] Offline mode with Room database
- [ ] Biometric authentication
- [ ] Dark mode support
- [ ] Accessibility improvements
- [ ] Unit and UI tests

## Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/new-feature`)
3. Commit your changes (`git commit -m "Add new feature"`)
4. Push to the branch (`git push origin feature/new-feature`)
5. Open a pull request

## License

Copyright © 2025 Saint Daniels Healthcare. All rights reserved.

## Support

For support, email support@saintdaniels.com or visit the Help Center in the app.

## Version History

- **1.0.0** (2025-01-XX): Initial release
  - Authentication system with Auth0
  - Dashboard with tabs
  - Application form
  - Resources library
  - Profile management

