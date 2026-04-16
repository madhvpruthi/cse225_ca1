package com.example.ca1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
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

class ProfileActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val patientName1 = intent.getStringExtra("patientName1") ?: "No Name"
        val patientAge1 = intent.getStringExtra("patientAge1") ?: "No Age"
        val patientId1 = intent.getStringExtra("patientId1") ?: "No ID"
        val disease1 = intent.getStringExtra("disease1") ?: "No Disease"
        val patientName2 = intent.getStringExtra("patientName2") ?: "No Name"
        val patientAge2 = intent.getStringExtra("patientAge2") ?: "No Age"
        val patientId2 = intent.getStringExtra("patientId2") ?: "No ID"
        val disease2 = intent.getStringExtra("disease2") ?: "No Disease"

        setContent {
            CA1Theme {
                profilescreen(
                    patientname1 = patientName1,
                    patientage1 = patientAge1,
                    patientid1 = patientId1,
                    disease1 = disease1,
                    patientname2 = patientName2,
                    patientage2 = patientAge2,
                    patientid2 = patientId2,
                    disease2 = disease2
                )
            }
        }
    }
}

@Composable
fun profilescreen(
    patientname1: String,
    patientage1: String,
    patientid1: String,
    disease1: String,
    patientname2: String,
    patientage2: String,
    patientid2: String,
    disease2: String
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 30.dp)
            .padding(15.dp),
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = "Patient Profile",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        Card(modifier = Modifier
            .fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Patient 1", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Name: $patientname1", style = MaterialTheme.typography.bodyLarge)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Age: $patientage1", style = MaterialTheme.typography.bodyLarge)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Patient ID: $patientid1", style = MaterialTheme.typography.bodyLarge)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Disease: $disease1", style = MaterialTheme.typography.bodyLarge)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(modifier = Modifier
            .fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Patient 2", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Name: $patientname2", style = MaterialTheme.typography.bodyLarge)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Age: $patientage2", style = MaterialTheme.typography.bodyLarge)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Patient ID: $patientid2", style = MaterialTheme.typography.bodyLarge)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Disease: $disease2", style = MaterialTheme.typography.bodyLarge)
            }
        }
    }
}
