package ru.netology

import org.junit.Assert.assertEquals
import org.junit.Test

class MainTest {

    @Test
    fun testVisaMinimumCommission() {
        val result = calculatePrice(1000, 1, 0, "Visa")
        assertEquals(35, result)
    }

    @Test
    fun testVisaNormalCommission() {
        val result = calculatePrice(10000, 1, 0, "Visa")
        assertEquals(75, result) // 0.75% от 10000
    }

    @Test
    fun testMastercardNoCommission() {
        val result = calculatePrice(500, 1, 500, "Mastercard")
        assertEquals(0, result)
    }

    @Test
    fun testMastercardWithCommission() {
        val result = calculatePrice(100000, 6, 80000, "Mastercard")
        assertEquals(620, result) // 0.6% + 20
    }

    @Test
    fun testMirMinimumCommission() {
        val result = calculatePrice(100, 1, 0, "Мир")
        assertEquals(35, result)
    }

    @Test
    fun testUnknownCard() {
        val result = calculatePrice(1000, 1, 0, "UnionPay")
        assertEquals(0, result)
    }
}