package com.example.kaushalyakarnataka

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.kaushalyakarnataka.data.MockData
import com.example.kaushalyakarnataka.model.Worker
import com.example.kaushalyakarnataka.model.Service
import com.example.kaushalyakarnataka.ui.screens.*
import com.example.kaushalyakarnataka.ui.theme.KaushalyaKarnatakaTheme

enum class Screen {
    Login, AdminDashboard, UserDashboard, Profile, EditService, UserProfile
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            KaushalyaKarnatakaTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    var currentScreen by remember { mutableStateOf(Screen.Login) }
                    var selectedWorker by remember { mutableStateOf<Worker?>(null) }
                    var selectedService by remember { mutableStateOf<Service?>(null) }
                    var isUserAdmin by remember { mutableStateOf(false) }

                    when (currentScreen) {
                        Screen.Login -> {
                            LoginScreen(onLoginAttempt = { password ->
                                if (password == "admin123") {
                                    isUserAdmin = true
                                    Toast.makeText(this, "Logged in as Admin", Toast.LENGTH_SHORT).show()
                                    currentScreen = Screen.AdminDashboard
                                } else {
                                    isUserAdmin = false
                                    Toast.makeText(this, "Logged in as User", Toast.LENGTH_SHORT).show()
                                    currentScreen = Screen.UserDashboard
                                }
                            })
                        }
                        Screen.AdminDashboard -> {
                            AdminDashboardScreen(
                                workers = MockData.workers,
                                onWorkerClick = { worker ->
                                    selectedWorker = worker
                                    currentScreen = Screen.Profile
                                },
                                onLogout = { currentScreen = Screen.Login }
                            )
                        }
                        Screen.UserDashboard -> {
                            UserDashboardScreen(
                                workers = MockData.workers,
                                onWorkerClick = { worker ->
                                    selectedWorker = worker
                                    currentScreen = Screen.Profile
                                },
                                onLogout = { currentScreen = Screen.Login },
                                onProfileClick = { currentScreen = Screen.UserProfile }
                            )
                        }
                        Screen.UserProfile -> {
                            ProfileDashboardScreen(
                                onBackClick = { currentScreen = Screen.UserDashboard },
                                onLogoutClick = { currentScreen = Screen.Login }
                            )
                        }
                        Screen.Profile -> {
                            selectedWorker?.let { worker ->
                                WorkerProfileScreen(
                                    worker = worker,
                                    services = MockData.services.filter { it.workerId == worker.id },
                                    reviews = MockData.reviews.filter { it.workerId == worker.id },
                                    canEdit = isUserAdmin,
                                    onHireMeClick = {
                                        Toast.makeText(this, "Call Request Sent to ${worker.name}", Toast.LENGTH_SHORT).show()
                                    },
                                    onBackClick = { 
                                        currentScreen = if (isUserAdmin) Screen.AdminDashboard else Screen.UserDashboard 
                                    },
                                    onEditServiceClick = { service ->
                                        selectedService = service
                                        currentScreen = Screen.EditService
                                    }
                                )
                            }
                        }
                        Screen.EditService -> {
                            selectedService?.let { service ->
                                EditServiceScreen(
                                    service = service,
                                    onSave = { updatedService ->
                                        Toast.makeText(this, "Service Updated", Toast.LENGTH_SHORT).show()
                                        currentScreen = Screen.Profile
                                    },
                                    onCancel = {
                                        currentScreen = Screen.Profile
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
