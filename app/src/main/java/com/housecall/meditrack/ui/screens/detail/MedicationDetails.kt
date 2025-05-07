package com.housecall.meditrack.ui.screens.detail

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.housecall.meditrack.R
import com.housecall.meditrack.ui.component.CustomButton
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun MedicationDetails(
    modifier: Modifier = Modifier,
    medicineName: String = "Medicine 1",
    genericName: String = "Generic Name",
    details: String = "Tablet:\n\n• Adult: 1–2 tablets every 4 to 6 hours up to a maximum of 4 gm (8 tablets) daily.\n• Children (6–12 years): ½ to 1 tablet 3 to 4 times daily. For long term treatment it is wise not to exceed the dose beyond 2.6 gm/day.\n\nExtended Release Tablet:\n\n• Adults & Children over 12 years: Two tablets, swallowed whole, every 6 to 8 hours (maximum of 6 tablets in any 24 hours). The tablet must not be crushed.\n\nSyrup/Suspension:\n\n• Children under 3 months: 10 mg/kg body weight (reduce to 5 mg/kg if...)",
    onBack: () -> Unit = {},
    onAdd: () -> Unit = {}
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFF7F7F9))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 0.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(24.dp))
            // Top bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp, start = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_arrow_right),
                    contentDescription = "Back",
                    modifier = Modifier
                        .size(32.dp)
                        .clickable { onBack() }
                        .padding(4.dp)
                        .then(Modifier),
                    tint = Color(0xFF007AFF)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Details",
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    color = Color.Black,
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.width(40.dp)) // To balance the back icon
            }
            Spacer(modifier = Modifier.height(8.dp))
            // Medicine Icon
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .background(Color(0xFFFFB94A), shape = RoundedCornerShape(50.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_medician),
                    contentDescription = "Medicine Icon",
                    modifier = Modifier.size(64.dp),
                    tint = Color.Unspecified
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            // Medicine Name
            Text(
                text = medicineName,
                style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                color = Color.Black
            )
            // Generic Name
            Text(
                text = genericName,
                style = MaterialTheme.typography.bodyLarge.copy(color = Color.Gray),
                modifier = Modifier.padding(top = 2.dp, bottom = 16.dp)
            )
            // Details Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = "Details",
                        style = MaterialTheme.typography.bodyLarge.copy(color = Color.Gray, fontWeight = FontWeight.Medium),
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                    Text(
                        text = details,
                        style = MaterialTheme.typography.bodyMedium.copy(color = Color.Black, fontSize = 16.sp)
                    )
                }
            }
            Spacer(modifier = Modifier.weight(1f))
            // Add Medication Button
            Box(modifier = Modifier.padding(16.dp)) {
                CustomButton(
                    text = "Add Medication to List",
                    onClick = onAdd
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Preview(showBackground = true, apiLevel = 34)
@Composable
private fun PreviewMedicationDetails() {
    MedicationDetails()
}