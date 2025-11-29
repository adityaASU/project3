# HealthConnect - Healthcare Appointment App Mockup

A mock Android application designed to streamline the healthcare appointment process by connecting patients with the right specialists based on their medical history and needs.

## 🎯 Problem Statement

In healthcare, especially with specialist doctors:
- Getting appointments is very difficult
- Appointment duration is often very limited
- Patients must repeatedly explain medical history to staff
- Time constraints affect quality of care

## 💡 Solution

HealthConnect creates a two-sided platform that:

### For Patients:
- Enter basic info and allergies
- Upload previous medical reports
- AI-powered extraction of medical keywords
- Smart doctor recommendations based on medical history
- See doctors who accept your insurance
- View estimated visit costs
- Integration with wearable devices (heart rate, steps, sleep)

### For Doctors:
- View patient queue with pre-processed summaries
- Access AI-extracted keywords from patient history
- Review wearable health data
- Accept/request more information from patients
- Increase patient throughput with better preparation

## 📱 App Structure

### Screens:

1. **Home Screen** - Role selection (Patient/Doctor)
2. **Patient Information Screen** - Input form with:
   - Personal details
   - Allergies
   - Medical history
   - Report uploads
   - Wearable data sync
   
3. **Doctor Recommendations Screen** - Shows:
   - Matched doctors by specialty
   - Insurance compatibility
   - Cost estimates
   - Doctor ratings & availability
   - Book appointment option

4. **Doctor Dashboard** - Lists:
   - Patient queue
   - Quick summary view
   - Medical keywords
   - Patient reports count

5. **Patient Detail Screen** (Doctor view) - Displays:
   - Complete patient information
   - AI-extracted medical keywords
   - Real-time wearable data
   - Action buttons (Accept/Request Info)

## 🎨 Features

- ✅ Smart medical history summary
- ✅ AI-powered doctor recommendations
- ✅ Wearable data integration (heart rate, steps, sleep)
- ✅ Insurance compatibility check
- ✅ Cost estimates
- ✅ Report upload simulation
- ✅ Modern Material Design 3 UI
- ✅ Healthcare-themed color scheme (Blue/Green/Teal)

## 🛠️ Tech Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Design System**: Material Design 3
- **Architecture**: Simple state-based navigation
- **Data**: Hardcoded mock data for demonstration

## 📝 Mockup Details

This is a **functional mockup** with:
- Hardcoded sample doctors (4 specialists)
- Hardcoded patient summaries (3 patients)
- Simulated wearable data
- No backend integration
- No real data persistence
- UI/UX demonstration only

## 🚀 Getting Started

1. Open the project in Android Studio
2. Wait for Gradle sync to complete
3. Run the app on an emulator or device (Android 10+)
4. Select Patient or Doctor role to explore features

## 📂 Project Structure

```
app/src/main/java/com/absahasr/project3/
├── MainActivity.kt                 # Main entry point & navigation
├── models/
│   └── Models.kt                  # Data classes
├── data/
│   └── MockData.kt                # Hardcoded sample data
├── screens/
│   ├── HomeScreen.kt              # Role selection
│   ├── PatientScreen.kt           # Patient info form
│   ├── DoctorRecommendationsScreen.kt  # Doctor list
│   ├── DoctorDashboardScreen.kt   # Doctor's patient queue
│   └── PatientDetailScreen.kt     # Patient summary (doctor view)
└── ui/theme/
    ├── Color.kt                   # Healthcare color scheme
    ├── Theme.kt                   # Material 3 theme
    └── Type.kt                    # Typography
```

## 🎯 Future Enhancements (Not Implemented)

- Real backend API integration
- Database for data persistence
- Actual wearable device integration (Fitbit, Apple Watch, etc.)
- Real-time notifications
- Video consultation integration
- Prescription management
- Payment processing
- Review and rating system
- Search and filter functionality
- Calendar integration
- Medical record encryption

## 📄 License

This is a demonstration project for educational purposes.

---

**Note**: This is a mockup application with hardcoded data. No real medical information is processed or stored.

