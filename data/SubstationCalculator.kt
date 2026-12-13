package com.example.pw2.data

import kotlin.math.sqrt

class SubstationCalculator {
    fun calculateThreePhasePower(
        voltageKv: String,
        currentA: String,
        powerFactor: String
    ): Double {
        val u = voltageKv.toDoubleOrNull() ?: 0.0
        val i = currentA.toDoubleOrNull() ?: 0.0
        val cosPhi = powerFactor.toDoubleOrNull()?.coerceIn(0.0, 1.0) ?: 0.0
        return sqrt(3.0) * u * i * cosPhi
    }
}