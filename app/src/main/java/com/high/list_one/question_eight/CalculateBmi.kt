package com.high.list_one.question_eight

import kotlin.math.pow

class CalculateBmi {

    fun calcBmi(weight: Double, height: Double): Double {
        return weight / height.pow(2.0)
    }

    fun classify(bmi: Double): String {
        return when {
            bmi < 18.5 -> "Abaixo do peso"
            bmi < 25 -> "Peso normal"
            bmi < 30 -> "Sobrepeso"
            bmi < 35 -> "Obesidade grau I"
            bmi < 40 -> "Obesidade grau II"
            else -> "Obesidade grau III"
        }
    }

    fun isValidWeight(weight: Double): Boolean {
        return weight in 1.0..500.0
    }

    fun isValidHeight(height: Double): Boolean {
        return height in 0.5..3.0
    }
}
