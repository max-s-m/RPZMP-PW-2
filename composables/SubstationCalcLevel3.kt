package com.example.pw2.composables

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.pw2.data.SubstationCalculator

@Composable
fun SubstationCalcLevel3() {
    var voltage by remember { mutableStateOf("") }
    var current by remember { mutableStateOf("") }
    var powerFactor by remember { mutableStateOf("") }
    var resultKw by remember { mutableDoubleStateOf(0.0) }

    val calculator = remember { SubstationCalculator() }
    val loadRatio = (resultKw / 50000.0).toFloat().coerceIn(0f, 1f)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.Default.Bolt,
                contentDescription = "Підстанція",
                tint = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Просунутий рівень: модульний розрахунок",
                style = MaterialTheme.typography.titleMedium
            )
        }

        OutlinedTextField(
            value = voltage,
            onValueChange = { voltage = it },
            label = { Text("Напруга на шинах U (кВ)") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = current,
            onValueChange = { current = it },
            label = { Text("Струм навантаження I (А)") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = powerFactor,
            onValueChange = { powerFactor = it },
            label = { Text("Коефіцієнт потужності cos φ") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                resultKw = calculator.calculateThreePhasePower(voltage, current, powerFactor)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Розрахувати")
        }

        Text(
            text = "Активна потужність: ${String.format("%.2f", resultKw)} кВт",
            style = MaterialTheme.typography.bodyLarge
        )
        Text(
            text = "Завантаження трансформатора (від 50 МВт): ${(loadRatio * 100).toInt()}%",
            style = MaterialTheme.typography.bodyMedium
        )
        LinearProgressIndicator(
            progress = { loadRatio },
            modifier = Modifier.fillMaxWidth()
        )
    }
}