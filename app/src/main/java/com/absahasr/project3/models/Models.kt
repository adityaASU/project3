package com.absahasr.project3.models

data class PatientInfo(
    val name: String = "",
    val age: String = "",
    val allergies: String = "",
    val medicalHistory: String = "",
    val reports: List<String> = emptyList()
)

data class Doctor(
    val id: Int,
    val name: String,
    val specialty: String,
    val insuranceAccepted: List<String>,
    val estimatedCost: String,
    val rating: Float,
    val availability: String
)

data class PatientSummary(
    val patientInfo: PatientInfo,
    val extractedKeywords: List<String>,
    val wearableData: WearableData?
)

data class WearableData(
    val heartRate: String,
    val steps: String,
    val sleepHours: String
)

