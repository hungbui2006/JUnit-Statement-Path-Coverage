package com.example.coverage;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NumberCounterPathTest {

    @Test
    void followsTrueTruePath() {
        assertEquals(2, NumberCounter.countPositiveNumbers(3, 8));
    }

    @Test
    void followsTrueFalsePath() {
        assertEquals(1, NumberCounter.countPositiveNumbers(3, 0));
    }

    @Test
    void followsFalseTruePath() {
        assertEquals(1, NumberCounter.countPositiveNumbers(-3, 8));
    }

    @Test
    void followsFalseFalsePath() {
        assertEquals(0, NumberCounter.countPositiveNumbers(-3, 0));
    }
}
