package dev.nick.stepcounter.domain.calculator

/**
 * Calculates the active calories burned based on cadence, weight, and duration.
 *
 * Uses calibrated Metabolic Equivalent of Task (MET) estimations:
 * - < 80 steps/min: Slow pace (2.5 METs)
 * - 80-99 steps/min: Light pace (2.8 - 3.2 METs)
 * - 100-119 steps/min: Moderate pace (3.2 - 3.9 METs)
 * - 120+ steps/min: Brisk/Power walk (3.9 - 5.0 METs max)
 */
fun calculateActiveCaloriesDelta(cadence:Int,weight:Double,minutes:Double):Double
{
    val grossMet = when {
        cadence <= 0 -> 1.0
        cadence < 80 -> 2.5
        cadence < 100 -> 2.8 + (cadence - 80) * 0.02   
        cadence < 120 -> 3.2 + (cadence - 100) * 0.035
        else -> (3.9 + (cadence - 120) * 0.04).coerceAtMost(5.0)
    }.coerceIn(1.0, 5.0)

    val netMet = (grossMet - 1.0).coerceAtLeast(0.5)
    val batchHours=minutes/60.0
    return netMet * weight * batchHours
}