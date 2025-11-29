# HealthConnect - App Flow Guide

## 🏠 App Navigation Flow

```
┌─────────────────┐
│   Home Screen   │  (Select Role)
└────────┬────────┘
         │
    ┌────┴────┐
    │         │
    ▼         ▼
┌─────────┐  ┌──────────────┐
│ Patient │  │    Doctor    │
│  Side   │  │     Side     │
└────┬────┘  └──────┬───────┘
     │              │
     ▼              ▼
┌─────────────┐  ┌──────────────────┐
│   Patient   │  │     Doctor       │
│ Information │  │   Dashboard      │
└─────┬───────┘  └────────┬─────────┘
      │                   │
      ▼                   ▼
┌─────────────┐  ┌──────────────────┐
│   Doctor    │  │     Patient      │
│Recommenda-  │  │  Detail View     │
│   tions     │  │   (Summary)      │
└─────────────┘  └──────────────────┘
```

## 📋 Feature Checklist

### Patient Features:
- ✅ Personal information input (Name, Age)
- ✅ Allergy documentation
- ✅ Medical history entry
- ✅ Report upload simulation
- ✅ Wearable data display (Auto-synced)
- ✅ Doctor recommendations based on history
- ✅ Insurance compatibility display
- ✅ Cost estimates
- ✅ Doctor ratings
- ✅ Availability information
- ✅ Book appointment button

### Doctor Features:
- ✅ Patient queue view
- ✅ Quick patient summary cards
- ✅ Detailed patient information
- ✅ AI-extracted medical keywords
- ✅ Wearable health data (real-time)
- ✅ Accept patient button
- ✅ Request more info button
- ✅ Medical report access

## 🎨 Design Elements

### Color Scheme (Healthcare Theme):
- **Primary (Blue)**: #1976D2 - Trust, professionalism
- **Secondary (Green)**: #388E3C - Health, wellness
- **Tertiary (Teal)**: #00796B - Medical care

### Key UI Components:
- Material Design 3 cards
- Outlined text fields
- Floating action buttons
- Icon integration (emojis for quick recognition)
- Color-coded information cards
- Rating displays
- Status badges

## 📊 Hardcoded Data

### Mock Doctors (4):
1. **Dr. Sarah Johnson** - Cardiologist
   - Insurance: Blue Cross, Aetna, UnitedHealth
   - Cost: $150-$200
   - Rating: 4.8★

2. **Dr. Michael Chen** - Allergist
   - Insurance: Cigna, Aetna, Medicare
   - Cost: $120-$180
   - Rating: 4.9★

3. **Dr. Emily Williams** - General Physician
   - Insurance: Blue Cross, Kaiser, UnitedHealth
   - Cost: $100-$150
   - Rating: 4.7★

4. **Dr. James Anderson** - Endocrinologist
   - Insurance: Aetna, Humana, Medicare
   - Cost: $180-$250
   - Rating: 4.6★

### Mock Patients (3):
1. **John Smith**, 45
   - Conditions: Hypertension, Type 2 Diabetes
   - Keywords: Cardiac Risk, Blood Sugar Monitoring

2. **Mary Johnson**, 32
   - Conditions: Asthma, Seasonal Allergies
   - Keywords: Respiratory Issues, Environmental Triggers

3. **Robert Davis**, 58
   - Conditions: Arthritis, High Cholesterol
   - Keywords: Joint Pain, Cardiovascular Health

## 🚀 Quick Start Guide

### Running the App:

1. **Build Project**:
   ```bash
   ./gradlew build
   ```

2. **Run on Emulator**:
   - Select device (API 29+)
   - Click Run button

3. **Test Patient Flow**:
   - Tap "I'm a Patient"
   - Fill in form fields
   - Upload reports (tap button)
   - Click "Find Recommended Doctors"
   - View doctor list with details
   - Tap "Book Appointment"

4. **Test Doctor Flow**:
   - Go back to home
   - Tap "I'm a Doctor"
   - View patient queue (3 patients)
   - Tap "View Full Summary"
   - Review patient details
   - See extracted keywords
   - Check wearable data
   - Tap action buttons

## 🎯 Key Selling Points

1. **Time Efficiency**: Pre-processed patient data saves consultation time
2. **Better Matching**: AI keywords help match patients to right specialists
3. **Insurance Clarity**: Upfront insurance and cost information
4. **Health Monitoring**: Wearable integration for continuous health data
5. **Increased Throughput**: Doctors can see more patients efficiently
6. **Better Preparation**: Doctors review summaries before appointments

## 🔄 Workflow Example

### Patient Journey:
```
1. Opens app → Selects "Patient"
2. Enters personal info (Name: "Sarah", Age: "28")
3. Lists allergies ("Latex, Aspirin")
4. Describes history ("Chronic migraines, anxiety")
5. Uploads 2 reports (MRI, Blood work)
6. Reviews wearable data (auto-synced)
7. Clicks "Find Doctors"
8. Views 4 matched specialists
9. Sees Dr. Chen accepts her insurance (Cigna)
10. Notes cost estimate ($120-180)
11. Books appointment
```

### Doctor Journey:
```
1. Opens app → Selects "Doctor"
2. Sees 3 patients in queue
3. Reviews quick summaries
4. Selects "John Smith"
5. Reads full medical history
6. Reviews extracted keywords:
   - Hypertension ✓
   - Diabetes ✓
   - Cardiac Risk ✓
7. Checks wearable data:
   - Heart rate: 78 bpm
   - Steps: 8,542
   - Sleep: 6.5 hours
8. Reviews 2 uploaded reports
9. Clicks "Accept Patient"
10. Appointment confirmed
```

## 📱 Minimum Requirements

- Android 10 (API 29) or higher
- Android Studio Hedgehog or later
- Kotlin 1.9+
- Gradle 8.0+

---

**Built with ❤️ for better healthcare access**

