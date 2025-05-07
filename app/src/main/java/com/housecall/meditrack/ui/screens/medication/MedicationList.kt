package com.housecall.meditrack.ui.screens.medication

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.housecall.meditrack.data.model.ConceptProperty
import com.housecall.meditrack.ui.component.MedicineListItem

@Composable
fun MedicationList(
    modifier: Modifier = Modifier,
    medications: List<ConceptProperty> = emptyList(),
    onSearchClick: () -> Unit = {}
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xF7F7F9FF))
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            Text(
                text = "My Medications",
                style = MaterialTheme.typography.headlineMedium.copy(color = Color.Black),
                modifier = Modifier.padding(start = 24.dp, top = 40.dp, bottom = 16.dp)
            )
            Box(
                modifier = Modifier
                    .padding(horizontal = 16.dp)
                    .background(Color.White, shape = MaterialTheme.shapes.medium)
            ) {
                LazyColumn {
                    items(medications) { med ->
                        MedicineListItem(name = med.name ?: "Unknown")
                    }
                }
            }
        }
        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 32.dp)
                .clickable(onClick = onSearchClick),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.Add, contentDescription = "Add Medication", tint = Color(0xFF007AFF))
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Search Medications",
                color = Color(0xFF007AFF),
                style = MaterialTheme.typography.bodyLarge.copy(
                    color = Color(0xFF007AFF),
                    fontSize = 20.sp
                )
            )
        }
    }
}

@Preview(showBackground = true, apiLevel = 34)
@Composable
private fun PreviewMedicationList() {
    val sampleMeds = listOf(
        ConceptProperty(name = "Medicine 1", language = null, psn = null, rxcui = null, suppress = null, synonym = null, tty = null, umlscui = null),
        ConceptProperty(name = "Medicine 1", language = null, psn = null, rxcui = null, suppress = null, synonym = null, tty = null, umlscui = null),
        ConceptProperty(name = "Medicine 1", language = null, psn = null, rxcui = null, suppress = null, synonym = null, tty = null, umlscui = null),
        ConceptProperty(name = "Medicine 1", language = null, psn = null, rxcui = null, suppress = null, synonym = null, tty = null, umlscui = null)
    )
    MedicationList(medications = sampleMeds)
}