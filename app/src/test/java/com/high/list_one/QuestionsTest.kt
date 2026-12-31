package com.high.list_one

import com.high.list_one.question_eight.CalculateBmi
import com.high.list_one.question_five.CalculateMediaResults
import com.high.list_one.question_four.CalculateKilometers
import com.high.list_one.question_six.CalculateTemperature
import com.high.list_one.question_three.CalculateYears
import java.time.LocalDateTime
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class QuestionsTest {

    @Test
    fun yearOutsideRangeIsInvalid() {
        val currentYear = LocalDateTime.now().year

        assertTrue(CalculateYears().checkYear(1899))
        assertTrue(CalculateYears().checkYear(currentYear + 1))
    }

    @Test
    fun yearInsideRangeIsValid() {
        val currentYear = LocalDateTime.now().year

        assertFalse(CalculateYears().checkYear(1900))
        assertFalse(CalculateYears().checkYear(1995))
        assertFalse(CalculateYears().checkYear(currentYear))
    }

    @Test
    fun consumptionIsKilometersPerLiter() {
        assertEquals(10.0, CalculateKilometers().calcKilometersForQuantity(400.0, 40.0), 0.001)
    }

    @Test
    fun gradeOutsideRangeIsInvalid() {
        assertTrue(CalculateMediaResults().isValidValue(11.0))
        assertFalse(CalculateMediaResults().isValidValue(10.0))
    }

    @Test
    fun temperatureIsConvertedWithItsSign() {
        val calc = CalculateTemperature()

        assertEquals(77.0, calc.convertToFahrenheit(calc.checkNegativeValue(25.0, false)), 0.001)
        assertEquals(-13.0, calc.convertToFahrenheit(calc.checkNegativeValue(25.0, true)), 0.001)
    }

    @Test
    fun bmiIsWeightDividedByHeightSquared() {
        assertEquals(22.857, CalculateBmi().calcBmi(70.0, 1.75), 0.001)
    }

    @Test
    fun bmiIsClassifiedAtRangeLimits() {
        val calc = CalculateBmi()

        assertEquals("Abaixo do peso", calc.classify(18.49))
        assertEquals("Peso normal", calc.classify(18.5))
        assertEquals("Sobrepeso", calc.classify(25.0))
        assertEquals("Obesidade grau I", calc.classify(30.0))
        assertEquals("Obesidade grau II", calc.classify(35.0))
        assertEquals("Obesidade grau III", calc.classify(40.0))
    }

    @Test
    fun weightAndHeightOutsideRangeAreInvalid() {
        val calc = CalculateBmi()

        assertFalse(calc.isValidWeight(0.0))
        assertTrue(calc.isValidWeight(70.0))
        assertFalse(calc.isValidHeight(0.0))
        assertFalse(calc.isValidHeight(175.0))
        assertTrue(calc.isValidHeight(1.75))
    }
}
