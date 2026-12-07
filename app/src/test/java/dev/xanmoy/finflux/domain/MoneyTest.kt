package dev.xanmoy.finflux.domain

import org.junit.Assert.assertEquals
import org.junit.Test

class MoneyTest {
    @Test fun exactAddition() {
        assertEquals(30L, (Money.parse("0.10") + Money.parse("0.20")).paise)
    }
    @Test fun exactSubtraction() {
        assertEquals("9.99", (Money.parse("10.00") - Money.parse("0.01")).decimal())
    }
    @Test fun negativeAmount() {
        assertEquals(-123L, Money.parse("-1.23").paise)
    }
    @Test(expected = ArithmeticException::class)
    fun rejectsFractionalPaise() { Money.parse("1.001") }
    @Test(expected = ArithmeticException::class)
    fun rejectsOverflow() { Money(Long.MAX_VALUE) + Money(1) }
    @Test(expected = NumberFormatException::class)
    fun rejectsInvalidInput() { Money.parse("unknown") }
}
