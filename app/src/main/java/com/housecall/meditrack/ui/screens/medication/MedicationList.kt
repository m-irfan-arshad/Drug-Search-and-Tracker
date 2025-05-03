package com.housecall.meditrack.ui.screens.medication

import androidx.compose.foundation.layout.Box
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun MedicationList(
    modifier: Modifier = Modifier
) {
    Box(modifier) {
        Text(text = "MedicationList")
    }
}

@Preview(name = "MedicationList")
@Composable
private fun PreviewMedicationList() {
    MedicationList()
}