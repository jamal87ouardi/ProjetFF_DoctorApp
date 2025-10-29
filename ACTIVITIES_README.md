# Android Activities Documentation

This document provides an overview of the Kotlin activities created for the Sky Health application.

## Activities Overview

### 1. MainActivity
**Layout:** `activity_main.xml`
**Purpose:** Home screen with search functionality and "Top Doctor" section
**Features:**
- Search bar with cyan accent
- Top Doctor header
- Bottom navigation bar
- Navigation to DoctorHomeActivity

**Key Methods:**
- `navigateToDoctorHome()`: Navigate to full doctor list

---

### 2. DoctorHomeActivity
**Layout:** `activity_doctor_home.xml`
**Purpose:** Display featured doctor and list of all doctors
**Features:**
- Search functionality
- Featured doctor card
- RecyclerView with doctor list
- Bottom navigation
- Click to view doctor details

**Key Components:**
- `DoctorAdapter`: RecyclerView adapter for doctor list
- `Doctor` data class: Doctor information model

**Key Methods:**
- `setupRecyclerView()`: Initialize doctor list
- `navigateToDoctorDetails()`: Navigate to doctor details with data

---

### 3. DoctorDetailsActivity
**Layout:** `activity_doctor_details.xml`
**Purpose:** Display detailed doctor information and contact details
**Features:**
- Doctor profile with rating
- Contact information (phone, email, address)
- Click-to-call functionality
- Click-to-email functionality
- Map view placeholder
- Book appointment button

**Intent Extras:**
- `DOCTOR_NAME`: String
- `DOCTOR_SPECIALIZATION`: String
- `DOCTOR_RATING`: Float
- `DOCTOR_PHONE`: String
- `DOCTOR_EMAIL`: String
- `DOCTOR_ADDRESS`: String

**Key Methods:**
- `makePhoneCall()`: Open dialer with doctor's number
- `sendEmail()`: Open email app
- `navigateToAppointment()`: Navigate to appointment booking

---

### 4. AppointmentActivity
**Layout:** `activity_appointment.xml`
**Purpose:** Book an appointment by selecting date and time
**Features:**
- Doctor information display
- Horizontal date selector (RecyclerView)
- Time slot grid
- Done button to confirm appointment

**Key Components:**
- `DateAdapter`: RecyclerView adapter for date selection
- `AppointmentDate` data class: Date information model

**Intent Extras:**
- `DOCTOR_NAME`: String

**Key Methods:**
- `setupDateRecyclerView()`: Initialize date selection
- `navigateToSuccess()`: Navigate to success screen

---

### 5. NotificationsActivity
**Layout:** `activity_notifications.xml`
**Purpose:** Display list of appointment notifications
**Features:**
- RecyclerView with notification cards
- Doctor avatar display
- Notification message and time
- Close button for each notification

**Key Components:**
- `NotificationAdapter`: RecyclerView adapter for notifications
- `Notification` data class: Notification information model

---

### 6. BookingSuccessActivity
**Layout:** `activity_booking_success.xml`
**Purpose:** Show booking confirmation message
**Features:**
- Success icon with cyan circle
- Booking confirmation message
- Exercise service cards
- Auto-navigate to home after 3 seconds

**Key Methods:**
- `autoNavigateToHome()`: Navigate to MainActivity after delay
- `navigateToHome()`: Clear activity stack and go to home

---

### 7. DoctorProfileActivity
**Layout:** `activity_doctor_profile.xml`
**Purpose:** User profile and settings screen
**Features:**
- Profile information display
- Personal info section
- Security settings (change password, forgot password)
- General settings (notifications, languages, help)

**Key Methods:**
- `navigateToNotifications()`: Navigate to notifications screen

---

## Data Models

### Doctor
```kotlin
data class Doctor(
    val name: String,
    val specialization: String,
    val rating: Float,
    val workingHours: String,
    val phone: String = "91+8546652338",
    val email: String = "alexasharma@gmail.com",
    val address: String = "k-74,saraswati vihar,ph-1\nrohini,delhi-110085"
)
```

### AppointmentDate
```kotlin
data class AppointmentDate(
    val day: String,
    val dayName: String,
    var isSelected: Boolean = false
)
```

### Notification
```kotlin
data class Notification(
    val doctorName: String,
    val message: String,
    val time: String
)
```

---

## Navigation Flow

```
MainActivity
    ↓
DoctorHomeActivity
    ↓
DoctorDetailsActivity
    ↓
AppointmentActivity
    ↓
BookingSuccessActivity
    ↓
MainActivity (auto-return)
```

**Side Navigation:**
- NotificationsActivity (accessible from DoctorProfileActivity)
- DoctorProfileActivity (accessible from bottom navigation)

---

## Required Permissions

Add to `AndroidManifest.xml`:
```xml
<uses-permission android:name="android.permission.CALL_PHONE" />
<uses-permission android:name="android.permission.INTERNET" />
```

---

## Color Scheme

- **Primary Cyan:** `#00FFCB` (headers, accents, buttons)
- **Red Accent:** `#FF0034` (specialty labels)
- **Gold Star:** `#FFC700` (ratings)
- **Black:** `#FF000000` (text, cards)
- **White:** `#FFFFFFFF` (backgrounds)
- **Gray Light:** `#E8E8E8` (cards)
- **Gray Card:** `#E7E4E4` (inactive items)

---

## Design Patterns Used

1. **RecyclerView Pattern:** Used for lists (doctors, dates, notifications)
2. **CardView Pattern:** Used for all card-based UI elements
3. **Intent Extras:** Data passing between activities
4. **Click Listeners:** User interaction handling
5. **Data Classes:** Kotlin data models for type-safe data handling

---

## Future Enhancements

- Implement actual backend API integration
- Add image loading library (Glide/Picasso) for doctor photos
- Implement time slot selection functionality
- Add database for local data persistence
- Implement user authentication
- Add loading states and error handling
- Implement search functionality
- Add animations and transitions

---

## Notes

- All activities use ConstraintLayout for responsive design
- Layouts follow Material Design principles
- Font: Poppins (using system sans-serif as fallback)
- All dimensions and spacings match Figma design specifications
