package com.example.ca1

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ca1.ui.theme.CA1Theme
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            CA1Theme {
                var showsplash by remember { mutableStateOf(true) }

                LaunchedEffect(Unit) {
                    delay(2000)
                    showsplash = false
                }

                if (showsplash) {
                    splashscreen()
                } else {
                   dashboardscreen(this)
                }
            }
        }
    }
}

@Composable
fun splashscreen() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Hospital App",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "Please wait while the app starts",
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}

@Composable
fun dashboardscreen(activity: ComponentActivity) {
    val menuItems = listOf("Patient Profile", "Appointments", "Billing")
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 30.dp)
                .padding(15.dp)
        ) {
            Text(
                text = "Dashboard",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Select an option",
                style = MaterialTheme.typography.bodyLarge
            )

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(
                contentPadding = PaddingValues(bottom = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(menuItems) { item ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                when (item) {
                                    "Patient Profile" -> {
                                        val intent = Intent(activity, ProfileActivity::class.java)
                                        intent.putExtra("patientName1", "Madhav")
                                        intent.putExtra("patientAge1", "21")
                                        intent.putExtra("patientId1", "P102")
                                        intent.putExtra("disease1", "Viral Fever")

                                        intent.putExtra("patientName2", "Sia ")
                                        intent.putExtra("patientAge2", "19")
                                        intent.putExtra("patientId2", "P118")
                                        intent.putExtra("disease2", "Fever")
                                        activity.startActivity(intent)
                                    }

                                    "Appointments" -> {
                                        val intent = Intent(activity, AppointmentActivity::class.java)
                                        intent.putExtra("doctorName1", "Dr. Mehta")
                                        intent.putExtra("appointmentTime1", "10:30 AM")
                                        intent.putExtra("doctorName2", "Dr. Sharma")
                                        intent.putExtra("appointmentTime2", "10:30 AM")
                                        activity.startActivity(intent)
                                    }

                                    "Billing" -> {
                                        val intent = Intent(activity, BillingActivity::class.java)
                                        intent.putExtra("billAmount1", "₹2500")
                                        intent.putExtra("paymentStatus1", "Paid")
                                        intent.putExtra("billAmount2", "₹1800")
                                        intent.putExtra("paymentStatus2", "Paid")
                                        activity.startActivity(intent)
                                    }
                                }
                            },
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant
                        )
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = item,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Tap to open $item",
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                }
            }
        }

}
