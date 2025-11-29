package com.absahasr.project3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import com.absahasr.project3.models.PatientInfo
import com.absahasr.project3.models.PatientSummary
import com.absahasr.project3.screens.*
import com.absahasr.project3.ui.theme.Project3Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Project3Theme {
                HealthConnectApp()
            }
        }
    }
}

@Composable
fun HealthConnectApp() {
    var currentScreen by remember { mutableStateOf<Screen>(Screen.Home) }
    var currentPatientInfo by remember { mutableStateOf<PatientInfo?>(null) }
    var currentPatientSummary by remember { mutableStateOf<PatientSummary?>(null) }
    
    when (val screen = currentScreen) {
        is Screen.Home -> {
            HomeScreen(
                onPatientClick = { currentScreen = Screen.Patient },
                onDoctorClick = { currentScreen = Screen.DoctorDashboard }
            )
        }
        
        is Screen.Patient -> {
            PatientScreen(
                onBack = { currentScreen = Screen.Home },
                onFindDoctors = { patientInfo ->
                    currentPatientInfo = patientInfo
                    currentScreen = Screen.DoctorRecommendations
                }
            )
        }
        
        is Screen.DoctorRecommendations -> {
            currentPatientInfo?.let { patientInfo ->
                DoctorRecommendationsScreen(
                    patientInfo = patientInfo,
                    onBack = { currentScreen = Screen.Patient }
                )
            }
        }
        
        is Screen.DoctorDashboard -> {
            DoctorDashboardScreen(
                onBack = { currentScreen = Screen.Home },
                onViewPatient = { patientSummary ->
                    currentPatientSummary = patientSummary
                    currentScreen = Screen.PatientDetail
                }
            )
        }
        
        is Screen.PatientDetail -> {
            currentPatientSummary?.let { patientSummary ->
                PatientDetailScreen(
                    patientSummary = patientSummary,
                    onBack = { currentScreen = Screen.DoctorDashboard }
                )
            }
        }
    }
}

sealed class Screen {
    object Home : Screen()
    object Patient : Screen()
    object DoctorRecommendations : Screen()
    object DoctorDashboard : Screen()
    object PatientDetail : Screen()
}
