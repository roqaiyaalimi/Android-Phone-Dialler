
# Android Phone Dialler Application

### Native Android Development | Kotlin | Jetpack Compose

![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)
![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack_Compose-4285F4?style=for-the-badge)
![Material Design 3](https://img.shields.io/badge/Material_Design_3-6750A4?style=for-the-badge)

---

## Project Overview

A native Android phone dialler application developed using Kotlin, Jetpack Compose and Material Design 3.

The application provides an interactive telephone keypad, dynamic number display, digit deletion, runtime permission handling and integration with Android's native calling functionality.

| Category | Details |
|---|---|
| Project Type | Individual Academic Project |
| University | Massey University |
| Course | Mobile Application Development |
| Year | 2026 |
| Programming Language | Kotlin |
| Development Environment | Android Studio |
| Minimum Android API | 26 |
| Target Android API | 36 |

---

## Key Features

- Interactive 12-button telephone keypad.
- Dynamic telephone number display.
- Numeric and special-character input.
- Backspace functionality.
- Telephone keypad letter labels.
- Native Android phone call integration.
- Runtime call permission handling.
- Incoming ACTION_DIAL intent handling.
- Telephone URI extraction.
- Number state preservation during configuration changes.
- Empty-number call prevention.
- Reusable keypad components.
- Material Design 3 user interface.
- Accessibility descriptions for icons.

---

## Technology Stack

| Technology | Purpose |
|---|---|
| Kotlin | Application logic |
| Jetpack Compose | Declarative user interface |
| Material Design 3 | UI components and styling |
| Android SDK | Native platform integration |
| Android Intents | Dialling and phone calls |
| Activity Result API | Runtime permission handling |
| Gradle Kotlin DSL | Build and dependency management |
| XML | Manifest and drawable resources |
| Android Studio | Application development |

---

## Application Structure

| Component | Responsibility |
|---|---|
| MainActivity | Application entry point and incoming intent handling |
| Greeting | Main dialler interface and state management |
| DialButton | Reusable telephone keypad component |
| AndroidManifest.xml | Permissions and intent-filter configuration |
| UI Theme | Application colours and typography |
| Drawable Resources | Call, backspace and voicemail icons |

---

## Application Workflow

```mermaid
flowchart TD
    A[Launch Application] --> B[Display Dialler]
    B --> C[Enter Telephone Number]
    C --> D[Update Number Display]
    D --> E[Press Call Button]
    E --> F{Number Not Empty?}
    F -->|No| B
    F -->|Yes| G{Permission Granted?}
    G -->|Yes| H[Launch Android Call Intent]
    G -->|No| I[Request Call Permission]
    I --> J{User Grants Permission?}
    J -->|Yes| H
    J -->|No| B
```

---

## Technical Implementation

### Declarative User Interface

Built the application interface using Jetpack Compose components, including:

- Scaffold
- Row and Column
- Button and IconButton
- Text and Icon
- Spacer
- HorizontalDivider

### State Management

Used rememberSaveable and mutableStateOf to manage telephone number input and preserve the entered number during supported activity recreation.

### Android Intent Integration

Implemented:

- ACTION_CALL for initiating telephone calls.
- ACTION_DIAL for receiving telephone numbers from external intents.
- Telephone URI parsing using the tel scheme.

### Runtime Permission Management

Implemented runtime CALL_PHONE permission checks and permission requests using ActivityResultContracts.RequestPermission.

The application initiates a call only when the required permission is granted and the number is not blank.

### Reusable UI Components

Created a reusable DialButton composable supporting:

- Custom keypad symbols.
- Secondary letter labels.
- Click-event callbacks.
- Consistent circular button styling.

### Accessibility

Added descriptive labels to call, backspace and voicemail icons to support accessibility.

---

## Technical Competencies Demonstrated

- Native Android application development
- Kotlin programming
- Declarative UI development
- Event-driven programming
- Reactive state management
- Android activity lifecycle fundamentals
- Runtime permission management
- Android intent handling
- URI processing
- Reusable component design
- Material Design principles
- Gradle build configuration

---

## Future Enhancements

- Contact integration.
- Call history.
- International number formatting.
- Long-press keypad interactions.
- Additional input validation.
- Feature-specific automated testing.

---


## Application Screenshots

| Main Dialler | Number Entry |
|---|---|
| <img src="dialler-home.png" width="280"> | <img src="dialler-number-entry.png" width="280"> |


---

## Repository Purpose

This repository documents an individual academic mobile application project as part of my software engineering portfolio.

Source-code publication is subject to university requirements.

---

## Author

**Roqaiya Alimi**

Computer Science Graduate | Software Engineering Student

[GitHub](https://github.com/roqaiyaalimi) |
[LinkedIn](https://www.linkedin.com/in/roqaiya-alimi-b9556a252)

---

*Engineering reliable solutions. Driving innovation. Pursuing excellence.*
