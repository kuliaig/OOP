package org.example;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

class MarkTest {

    @ParameterizedTest
    @EnumSource(Mark.class)
    void testMarkValues(Mark mark) {
        int expected = switch (mark) {
            case EXCELLENT -> 5;
            case GOOD -> 4;
            case SATISFACTORY -> 3;
            case UNSATISFACTORY -> 2;
        };
        assertEquals(expected, mark.getValue());
    }

    @Test
    void testNumberOfMarks() {
        assertEquals(4, Mark.values().length);
    }
}