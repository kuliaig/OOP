package org.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class AttemptTest {

    @Test
    void testExamAttempt() {
        Attempt attempt = new Attempt(
                1, ControlType.EXAM, Mark.EXCELLENT, false
        );

        assertEquals(1, attempt.getSemester());
        assertEquals(ControlType.EXAM, attempt.getControlType());
        assertEquals(Mark.EXCELLENT, attempt.getMark());
        assertFalse(attempt.isRetake());
    }

    @Test
    void testDiffCreditAttempt() {
        Attempt attempt = new Attempt(
                2, ControlType.DIF_CREDIT, Mark.GOOD, true
        );

        assertEquals(2, attempt.getSemester());
        assertEquals(ControlType.DIF_CREDIT, attempt.getControlType());
        assertEquals(Mark.GOOD, attempt.getMark());
        assertTrue(attempt.isRetake());
    }

    @Test
    void testCreditAttempt() {
        Attempt attempt = new Attempt(
                3, ControlType.CREDIT, true, false
        );

        assertEquals(3, attempt.getSemester());
        assertEquals(ControlType.CREDIT, attempt.getControlType());
        assertNull(attempt.getMark());
        assertTrue(attempt.isCreditPassed());
        assertFalse(attempt.isRetake());
    }

    @Test
    void testFailedCreditAttempt() {
        Attempt attempt = new Attempt(
                3, ControlType.CREDIT, false, false
        );

        assertFalse(attempt.isCreditPassed());
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 9, -1, 10})
    void testInvalidSemester(int semester) {
        assertThrows(IllegalArgumentException.class, () ->
                new Attempt(
                        semester, ControlType.EXAM,
                        Mark.EXCELLENT, false
                )
        );
    }

    @Test
    void testCreditCannotHaveMarkConstructor() {
        assertThrows(IllegalArgumentException.class, () ->
                new Attempt(
                        1, ControlType.CREDIT,
                        Mark.EXCELLENT, false
                )
        );
    }
}