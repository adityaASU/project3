package com.absahasr.project3.data

import com.absahasr.project3.models.Doctor
import com.absahasr.project3.models.PatientInfo
import com.absahasr.project3.models.PatientSummary
import com.absahasr.project3.models.WearableData

object MockData {
    
    val mockDoctors = listOf(
        Doctor(
            id = 1,
            name = "Dr. Sarah Johnson",
            specialty = "Cardiologist",
            insuranceAccepted = listOf("Blue Cross", "Aetna", "UnitedHealth"),
            estimatedCost = "$150 - $200",
            rating = 4.8f,
            availability = "Available Tomorrow"
        ),
        Doctor(
            id = 2,
            name = "Dr. Michael Chen",
            specialty = "Allergist",
            insuranceAccepted = listOf("Cigna", "Aetna", "Medicare"),
            estimatedCost = "$120 - $180",
            rating = 4.9f,
            availability = "Available Today"
        ),
        Doctor(
            id = 3,
            name = "Dr. Emily Williams",
            specialty = "General Physician",
            insuranceAccepted = listOf("Blue Cross", "Kaiser", "UnitedHealth"),
            estimatedCost = "$100 - $150",
            rating = 4.7f,
            availability = "Available in 2 days"
        ),
        Doctor(
            id = 4,
            name = "Dr. James Anderson",
            specialty = "Endocrinologist",
            insuranceAccepted = listOf("Aetna", "Humana", "Medicare"),
            estimatedCost = "$180 - $250",
            rating = 4.6f,
            availability = "Available Next Week"
        )
    )
    
    val mockPatients = listOf(
        PatientSummary(
            patientInfo = PatientInfo(
                name = "John Smith",
                age = "45",
                allergies = "Penicillin, Peanuts",
                medicalHistory = "Hypertension, Type 2 Diabetes",
                reports = listOf("Blood Test - June 2024", "ECG - May 2024")
            ),
            extractedKeywords = listOf("Hypertension", "Diabetes", "Cardiac Risk", "Blood Sugar Monitoring"),
            wearableData = WearableData(
                heartRate = "78 bpm",
                steps = "8,542",
                sleepHours = "6.5 hours"
            )
        ),
        PatientSummary(
            patientInfo = PatientInfo(
                name = "Mary Johnson",
                age = "32",
                allergies = "Dust, Latex",
                medicalHistory = "Asthma, Seasonal Allergies",
                reports = listOf("Chest X-Ray - July 2024")
            ),
            extractedKeywords = listOf("Respiratory Issues", "Allergies", "Asthma", "Environmental Triggers"),
            wearableData = WearableData(
                heartRate = "72 bpm",
                steps = "10,234",
                sleepHours = "7.2 hours"
            )
        ),
        PatientSummary(
            patientInfo = PatientInfo(
                name = "Robert Davis",
                age = "58",
                allergies = "None",
                medicalHistory = "Arthritis, High Cholesterol",
                reports = listOf("Lipid Panel - August 2024", "MRI Knee - July 2024")
            ),
            extractedKeywords = listOf("Joint Pain", "Cholesterol", "Cardiovascular Health", "Mobility"),
            wearableData = WearableData(
                heartRate = "82 bpm",
                steps = "5,891",
                sleepHours = "6.0 hours"
            )
        )
    )
}

