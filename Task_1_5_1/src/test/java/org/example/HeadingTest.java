package org.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class HeadingTest {

    @Test
    void testToMarkdown() {
        Heading heading = new Heading("Hello", 2);

        assertEquals("## Hello", heading.toMarkdown());
    }

    @Test
    void testAllLevels() {
        for (int level = 1; level <= 6; level++) {
            Heading heading = new Heading("Hello", level);

            assertEquals(
                    "#".repeat(level) + " Hello",
                    heading.toMarkdown()
            );
        }
    }

    @Test
    void testDefaultLevel() {
        Heading heading = new Heading("Hello");

        assertEquals("# Hello", heading.toMarkdown());
    }

    @Test
    void testEmptyHeading() {
        Heading heading = new Heading((String) null);

        assertEquals("# ", heading.toMarkdown());
    }

    @Test
    void testNullElements() {
        Heading heading = new Heading((List<Element>) null);

        assertEquals("# ", heading.toMarkdown());
    }

    @Test
    void testFormattingToMarkdown() {
        Heading heading = Heading.builder()
                .addElement("Hello")
                .addElement(new Text.Bold("World"))
                .addElement("!")
                .build();

        assertEquals("# Hello **World** !", heading.toMarkdown());
    }

    @Test
    void testBuilderWithDifferentTypes() {
        Heading heading = Heading.builder()
                .addElement("Value:")
                .addElement(123)
                .build();

        assertEquals("# Value: 123", heading.toMarkdown());
    }

    @Test
    void testBuilderWithElements() {
        List<Element> elements = List.of(
                new Text("Hello"),
                new Text.Italicized("World")
        );

        Heading heading = Heading.builder()
                .withElements(elements)
                .withLevel(3)
                .build();

        assertEquals("### Hello *World*", heading.toMarkdown());
    }

    @Test
    void testBuilderWithElementsReplacesPrevious() {
        Heading heading = Heading.builder()
                .addElement("Old")
                .withElements(List.of(new Text("New")))
                .build();

        assertEquals("# New", heading.toMarkdown());
    }

    @Test
    void testBuilderDefaultLevel() {
        Heading heading = Heading.builder()
                .addElement("Hello")
                .build();

        assertEquals("# Hello", heading.toMarkdown());
    }

    @Test
    void testInvalidLevelInConstructor() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Heading("Hello", 0)
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> new Heading("Hello", 7)
        );
    }

    @Test
    void testInvalidLevelInBuilder() {
        Heading.Builder builder = Heading.builder();

        assertThrows(
                IllegalArgumentException.class,
                () -> builder.withLevel(0)
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> builder.withLevel(7)
        );
    }

    @Test
    void testNullElementNotAllowed() {
        assertThrows(
                NullPointerException.class,
                () -> new Heading(
                        java.util.Arrays.asList((Element) null),
                        1
                )
        );
    }

    @Test
    void testIsBlock() {
        Heading heading = new Heading("Hello");

        assertTrue(heading.isBlock());
    }

    @Test
    void testEquals() {
        Heading first = new Heading("Hello", 2);
        Heading second = new Heading("Hello", 2);
        Heading third = new Heading("World", 2);

        assertEquals(first, second);
        assertNotEquals(first, third);
        assertNotEquals(null, first);
    }

    @Test
    void testDifferentLevelsNotEqual() {
        Heading first = new Heading("Hello", 1);
        Heading second = new Heading("Hello", 2);

        assertNotEquals(first, second);
    }

    @Test
    void testHashCode() {
        Heading first = new Heading("Hello", 2);
        Heading second = new Heading("Hello", 2);

        assertEquals(first.hashCode(), second.hashCode());
    }
}
