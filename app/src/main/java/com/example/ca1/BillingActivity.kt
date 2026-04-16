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

class BillingActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val billAmount1 = intent.getStringExtra("billAmount1") ?: "No Amount"
        val paymentStatus1 = intent.getStringExtra("paymentStatus1") ?: "No Status"
        val billAmount2 = intent.getStringExtra("billAmount2") ?: "No Amount"
        val paymentStatus2 = intent.getStringExtra("paymentStatus2") ?: "No Status"

        setContent {
            CA1Theme {
                billingscreen(
                    billAmount1 = billAmount1,
                    paymentStatus1 = paymentStatus1,
                    billAmount2 = billAmount2,
                    paymentStatus2 = paymentStatus2
                )
            }
        }
    }
}

@Composable
fun billingscreen(
    billAmount1: String,
    paymentStatus1: String,
    billAmount2: String,
    paymentStatus2: String
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 30.dp)
            .padding(15.dp),
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = "Billing",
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
                Text("Bill 1", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Bill Amount: $billAmount1", style = MaterialTheme.typography.bodyLarge)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Payment Status: $paymentStatus1", style = MaterialTheme.typography.bodyLarge)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant
            )
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Bill 2", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Bill Amount: $billAmount2", style = MaterialTheme.typography.bodyLarge)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Payment Status: $paymentStatus2", style = MaterialTheme.typography.bodyLarge)
            }
        }
    }
}
