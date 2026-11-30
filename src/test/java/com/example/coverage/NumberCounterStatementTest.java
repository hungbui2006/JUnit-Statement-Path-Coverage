package com.example.coverage;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NumberCounterStatementTest {

    @Test
    void countsBothPositiveNumbers() {
        assertEquals(2, NumberCounter.countPositiveNumbers(4, 7));
    }

    @Test
    void countsNoPositiveNumbersWhenValuesAreNonPositive() {
        assertEquals(0, NumberCounter.countPositiveNumbers(-4, 0));
    }
}
