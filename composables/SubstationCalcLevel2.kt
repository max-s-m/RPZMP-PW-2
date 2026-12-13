package com.example.pw2.composables

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SubstationCalcLevel2() {
    var voltageInput by remember { mutableStateOf("") }
    var currentInput by remember { mutableStateOf("") }
    var apparentPower by remember { mutableDoubleStateOf(0.0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Середній рівень: розрахунок повної потужності",
            style = MaterialTheme.typography.titleMedium
        )
        OutlinedTextField(
            value = voltageInput,
            onValueChange = { voltageInput = it },
            label = { Text("Напруга на шинах (кВ)") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = currentInput,
            onValueChange = { currentInput = it },
            label = { Text("Струм навантаження (А)") },
            modifier = Modifier.fillMaxWidth()
        )
        Button(onClick = { apparentPower = computeMediumPower(voltageInput, currentInput) }) {
            Text("Розрахувати")
        }
        Text(
            text = "Повна потужність: ${String.format("%.2f", apparentPower)} кВА",
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

fun computeMediumPower(voltageText: String, currentText: String): Double {
    val u = voltageText.toDoubleOrNull() ?: 0.0
    val i = currentText.toDoubleOrNull() ?: 0.0
    return 1.732 * u * i
}