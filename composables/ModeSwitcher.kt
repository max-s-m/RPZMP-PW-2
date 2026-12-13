package com.example.pw2.composables

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.pw2.ComplexityLevel

@Composable
fun ModeSwitcher(
    currentLevel: ComplexityLevel,
    onLevelChange: (ComplexityLevel) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Оберіть рівень складності",
            style = MaterialTheme.typography.titleSmall
        )
        Spacer(modifier = Modifier.height(8.dp))

        ComplexityLevel.entries.forEach { level ->
            Button(
                onClick = { onLevelChange(level) },
                enabled = level != currentLevel,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 3.dp)
            ) {
                Text(
                    text = when (level) {
                        ComplexityLevel.BASIC -> "Базовий рівень"
                        ComplexityLevel.MEDIUM -> "Середній рівень"
                        ComplexityLevel.ADVANCED -> "Просунутий рівень"
                    }
                )
            }
        }
    }
}