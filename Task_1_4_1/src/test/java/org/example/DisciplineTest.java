package org.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DisciplineTest {

    private Discipline discipline;

    @BeforeEach
    void setUp() {
        discipline = new Discipline("Математика");
    }

    @Test
    void testDisciplineName() {
        assertEquals("Математика", discipline.getName());
    }

    @Test
    void testAddAttempt() {
        Attempt attempt = new Attempt(
                1, ControlType.EXAM, Mark.EXCELLENT, false
        );

        discipline.addAttempt(attempt, 1);

        assertEquals(1, discipline.getAttempts().size());
        assertEquals(attempt, discipline.getAttempts().getFirst());
    }

    @Test
    void testAttemptsForDifferentSemesters() {
        Attempt first = new Attempt(
                1, ControlType.EXAM, Mark.GOOD, false
        );

        Attempt second = new Attempt(
                2, ControlType.DIF_CREDIT, Mark.EXCELLENT, false
        );

        discipline.addAttempt(first, 2);
        discipline.addAttempt(second, 2);

        assertEquals(2, discipline.getAttempts().size());
    }

    @Test
    void testReplaceAttemptInSameSemester() {
        Attempt first = new Attempt(
                1, ControlType.EXAM, Mark.SATISFACTORY, false
        );

        Attempt retake = new Attempt(
                1, ControlType.EXAM, Mark.EXCELLENT, true
        );

        discipline.addAttempt(first, 1);
        discipline.addAttempt(retake, 1);

        assertEquals(1, discipline.getAttempts().size());
        assertEquals(Mark.EXCELLENT,
                discipline.getAttempts().getFirst().getMark());
        assertTrue(discipline.getAttempts().getFirst().isRetake());
    }

    @Test
    void testAttemptFromFutureSemester() {
        Attempt attempt = new Attempt(
                3, ControlType.EXAM, Mark.EXCELLENT, false
        );

        assertThrows(IllegalArgumentException.class, () ->
                discipline.addAttempt(attempt, 2)
        );
    }
}