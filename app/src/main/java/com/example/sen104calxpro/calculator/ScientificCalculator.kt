package com.example.sen104calxpro.calculator

import kotlin.math.*

/**
 * ScientificCalculator provides implementations for advanced mathematical functions.
 */
object ScientificCalculator {
    
    fun factorial(n: Double): Double {
        if (n < 0) return Double.NaN
        if (n == 0.0 || n == 1.0) return 1.0
        
        // For non-integers, we could use Gamma function, 
        // but for a standard calculator, we usually restrict to integers or return NaN.
        val intN = n.toLong()
        if (intN.toDouble() != n) return Double.NaN
        
        var result = 1.0
        for (i in 2..intN) {
            result *= i
        }
        return result
    }

    fun reciprocal(n: Double): Double = 1.0 / n

    fun square(n: Double): Double = n.pow(2.0)

    fun cube(n: Double): Double = n.pow(3.0)
    
    // Add other helpers if needed, though most are in kotlin.math
}
