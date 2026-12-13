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
fun SubstationCalcLevel1() {
    var currentInput by remember { mutableStateOf("") }
    var powerResult by remember { mutableDoubleStateOf(0.0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Базовий рівень: оцінка навантаження за струмом",
            style = MaterialTheme.typography.titleMedium
        )
        OutlinedTextField(
            value = currentInput,
            onValueChange = { currentInput = it },
            label = { Text("Струм навантаження (А)") },
            modifier = Modifier.fillMaxWidth()
        )
        Button(onClick = { powerResult = computeBasicSubstationPower(currentInput) }) {
            Text("Розрахувати")
        }
        Text(
            text = "Орієнтовна потужність: ${String.format("%.2f", powerResult)} кВт",
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

fun computeBasicSubstationPower(currentText: String): Double {
    val current = currentText.toDoubleOrNull() ?: 0.0
    // Спрощений розрахунок для фіксованої напруги 10 кВ
    return current * 10.0 * 1.732
}