package org.example;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ListMarkdownTest {

    @Test
    void simpleList() {
        ListMarkdown list = ListMarkdown.builder()
                .addElement("Hello World")
                .addElement("Goodbye World")
                .build();

        assertEquals(
                "- Hello World\n- Goodbye World",
                list.toMarkdown()
        );
    }

    @Test
    void numberedList() {
        ListMarkdown list = ListMarkdown.builder()
                .withNumbered(true)
                .addElement("First")
                .addElement("Second")
                .build();

        assertEquals(
                "1. First\n2. Second",
                list.toMarkdown()
        );
    }

    @Test
    void startNumber() {
        ListMarkdown list = ListMarkdown.builder()
                .withNumbered(true)
                .withStart(5)
                .addElement("First")
                .addElement("Second")
                .build();

        assertEquals(
                "5. First\n6. Second",
                list.toMarkdown()
        );
    }

    @Test
    void severalElements() {
        ListMarkdown list = ListMarkdown.builder()
                .addElement(
                        "Hello ",
                        new Text.Bold("World")
                )
                .build();

        assertEquals(
                "- Hello **World**",
                list.toMarkdown()
        );
    }

    @Test
    void nestedList() {
        ListMarkdown list = ListMarkdown.builder()
                .addElement("Fruits")
                .increaseLevel()
                .addElement("Apple")
                .addElement("Orange")
                .decreaseLevel()
                .addElement("Vegetables")
                .build();

        assertEquals(
                "- Fruits\n" +
                        "  - Apple\n" +
                        "  - Orange\n" +
                        "- Vegetables",
                list.toMarkdown()
        );
    }

    @Test
    void differentLevels() {
        ListMarkdown list = ListMarkdown.builder()
                .addElement("Animals")
                .increaseLevel()
                .addElement("Mammals")
                .increaseLevel()
                .addElement("Cats")
                .decreaseLevel()
                .decreaseLevel()
                .build();

        assertEquals(
                "- Animals\n" +
                        "  - Mammals\n" +
                        "    - Cats",
                list.toMarkdown()
        );
    }

    @Test
    void nestedNumberedList() {
        ListMarkdown list = ListMarkdown.builder()
                .withNumbered(true)
                .withStart(3)
                .addElement("First")
                .increaseLevel(true)
                .withStart(5)
                .addElement("Nested first")
                .addElement("Nested second")
                .decreaseLevel()
                .build();

        assertEquals(
                "3. First\n" +
                        "   5. Nested first\n" +
                        "   6. Nested second",
                list.toMarkdown()
        );
    }

    @Test
    void addText() {
        ListMarkdown list = ListMarkdown.builder()
                .addElement("Hello World")
                .addText("This is an additional line")
                .build();

        assertEquals(
                "- Hello World\n" +
                        "  This is an additional line",
                list.toMarkdown()
        );
    }

    @Test
    void addFormattedText() {
        ListMarkdown list = ListMarkdown.builder()
                .addElement("Hello World")
                .addText(new Text.Italicized("Important"))
                .build();

        assertEquals(
                "- Hello World\n" +
                        "  *Important*",
                list.toMarkdown()
        );
    }

    @Test
    void withElements() {
        ListMarkdown list = ListMarkdown.builder()
                .withElements(List.of(
                        new Text("First"),
                        new Text("Second")
                ))
                .build();

        assertEquals(
                "- First\n- Second",
                list.toMarkdown()
        );
    }

    @Test
    void replaceElements() {
        ListMarkdown list = ListMarkdown.builder()
                .addElement("Old")
                .withElements(List.of(
                        new Text("New")
                ))
                .build();

        assertEquals("- New", list.toMarkdown());
    }

    @Test
    void emptyList() {
        ListMarkdown list = ListMarkdown.builder().build();

        assertEquals("", list.toMarkdown());
    }

    @Test
    void emptyElements() {
        ListMarkdown list = ListMarkdown.builder()
                .withElements(null)
                .build();

        assertEquals("", list.toMarkdown());
    }

    @Test
    void blockElement() {
        assertThrows(
                IllegalArgumentException.class,
                () -> ListMarkdown.builder()
                        .addElement(new Heading("Title"))
        );
    }

    @Test
    void blockText() {
        assertThrows(
                IllegalArgumentException.class,
                () -> ListMarkdown.builder()
                        .addElement("Hello")
                        .addText(new Heading("Title"))
        );
    }

    @Test
    void emptyItem() {
        assertThrows(
                IllegalArgumentException.class,
                () -> ListMarkdown.builder().addElement()
        );
    }

    @Test
    void nullItems() {
        assertThrows(
                IllegalArgumentException.class,
                () -> ListMarkdown.builder().addElement((Object[]) null)
        );
    }

    @Test
    void addTextWithoutItem() {
        assertThrows(
                IllegalStateException.class,
                () -> ListMarkdown.builder().addText("Text")
        );
    }

    @Test
    void nestedWithoutItem() {
        assertThrows(
                IllegalStateException.class,
                () -> ListMarkdown.builder().increaseLevel()
        );
    }

    @Test
    void decreaseRoot() {
        assertThrows(
                IllegalStateException.class,
                () -> ListMarkdown.builder().decreaseLevel()
        );
    }

    @Test
    void wrongStart() {
        assertThrows(
                IllegalArgumentException.class,
                () -> ListMarkdown.builder().withStart(0)
        );
    }

    @Test
    void negativeStart() {
        assertThrows(
                IllegalArgumentException.class,
                () -> ListMarkdown.builder().withStart(-1)
        );
    }

    @Test
    void equalLists() {
        ListMarkdown first = ListMarkdown.builder()
                .addElement("Hello World")
                .addElement("Goodbye World")
                .build();

        ListMarkdown second = ListMarkdown.builder()
                .addElement("Hello World")
                .addElement("Goodbye World")
                .build();

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void differentLists() {
        ListMarkdown first = ListMarkdown.builder()
                .addElement("Hello")
                .build();

        ListMarkdown second = ListMarkdown.builder()
                .addElement("World")
                .build();

        assertNotEquals(first, second);
    }

    @Test
    void differentTypes() {
        ListMarkdown first = ListMarkdown.builder()
                .addElement("Hello")
                .build();

        ListMarkdown second = ListMarkdown.builder()
                .withNumbered(true)
                .addElement("Hello")
                .build();

        assertNotEquals(first, second);
    }

    @Test
    void differentStarts() {
        ListMarkdown first = ListMarkdown.builder()
                .withNumbered(true)
                .withStart(1)
                .addElement("Hello")
                .build();

        ListMarkdown second = ListMarkdown.builder()
                .withNumbered(true)
                .withStart(5)
                .addElement("Hello")
                .build();

        assertNotEquals(first, second);
    }

    @Test
    void equalNestedLists() {
        ListMarkdown first = ListMarkdown.builder()
                .addElement("Hello")
                .increaseLevel()
                .addElement("World")
                .build();

        ListMarkdown second = ListMarkdown.builder()
                .addElement("Hello")
                .increaseLevel()
                .addElement("World")
                .build();

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void differentNestedLists() {
        ListMarkdown first = ListMarkdown.builder()
                .addElement("Hello")
                .increaseLevel()
                .addElement("First")
                .build();

        ListMarkdown second = ListMarkdown.builder()
                .addElement("Hello")
                .increaseLevel()
                .addElement("Second")
                .build();

        assertNotEquals(first, second);
    }

    @Test
    void isBlock() {
        ListMarkdown list = ListMarkdown.builder().build();

        assertTrue(list.isBlock());
    }

    @Test
    void buildTwice() {
        ListMarkdown.Builder builder = ListMarkdown.builder()
                .addElement("First");

        ListMarkdown first = builder.build();

        builder.addElement("Second");

        ListMarkdown second = builder.build();

        assertEquals("- First", first.toMarkdown());
        assertEquals("- First\n- Second", second.toMarkdown());
    }
}
