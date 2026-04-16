package com.example.ca1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ca1.ui.theme.CA1Theme

class AppointmentActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val doctor_name1 = intent.getStringExtra("doctorName1") ?: "No Doctor"
        val appointment_time1 = intent.getStringExtra("appointmentTime1") ?: "No Time"

        val doctor_name2 = intent.getStringExtra("doctorName2") ?: "No Doctor"
        val appointment_time2 = intent.getStringExtra("appointmentTime2") ?: "No Time"

        setContent {
            CA1Theme {
                appointmentscreen(
                    doctorname1 = doctor_name1,
                    appointmenttime1 = appointment_time1,
                    doctorname2 = doctor_name2,
                    appointmenttime2 = appointment_time2
                )
            }
        }
    }
}

@Composable
fun appointmentscreen(
    doctorname1: String,
    appointmenttime1: String,
    doctorname2: String,
    appointmenttime2: String
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 30.dp)
            .padding(15.dp),
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = "Appointments",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant
            )
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Appointment 1", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Doctor: $doctorname1", style = MaterialTheme.typography.bodyLarge)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Time: $appointmenttime1", style = MaterialTheme.typography.bodyLarge)
            }

        }
    }
}
