package com.example.pw2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.pw2.composables.ModeSwitcher
import com.example.pw2.composables.SubstationCalcLevel1
import com.example.pw2.composables.SubstationCalcLevel2
import com.example.pw2.composables.SubstationCalcLevel3

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                var currentLevel by remember { mutableStateOf(ComplexityLevel.BASIC) }
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Column {
                        ModeSwitcher(
                            currentLevel = currentLevel,
                            onLevelChange = { currentLevel = it }
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        when (currentLevel) {
                            ComplexityLevel.BASIC -> SubstationCalcLevel1()
                            ComplexityLevel.MEDIUM -> SubstationCalcLevel2()
                            ComplexityLevel.ADVANCED -> SubstationCalcLevel3()
                        }
                    }
                }
            }
        }
    }
}