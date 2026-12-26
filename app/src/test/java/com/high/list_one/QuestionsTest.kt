package com.high.list_one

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
}
