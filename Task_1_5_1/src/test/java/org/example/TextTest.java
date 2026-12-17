package org.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class TextTest {

    @Test
    void testTextToMarkdown() {
        Text text = new Text("Hello");

        assertEquals("Hello", text.toMarkdown());
    }

    @Test
    void testNullText() {
        Text text = new Text(null);

        assertEquals("", text.toMarkdown());
    }

    @ParameterizedTest
    @CsvSource({
            "Bold, '**Hello**'",
            "Italicized, '*Hello*'",
            "Strikethrough, '~~Hello~~'",
            "SingleLine, '`Hello`'"
    })
    void testFormattingToMarkdown(String style, String expected) {
        Text text = switch (style) {
            case "Bold" -> new Text.Bold("Hello");
            case "Italicized" -> new Text.Italicized("Hello");
            case "Strikethrough" -> new Text.Strikethrough("Hello");
            case "SingleLine" -> new Text.SingleLine("Hello");
            default -> throw new IllegalArgumentException("Unknown style");
        };

        assertEquals(expected, text.toMarkdown());
    }

    @Test
    void testTextBuilder() {
        Text text = Text.builder()
                .withText("Hello")
                .build();

        assertEquals("Hello", text.toMarkdown());
    }

    @Test
    void testEmptyTextBuilder() {
        Text text = Text.builder().build();

        assertEquals("", text.toMarkdown());
    }

    @ParameterizedTest
    @CsvSource({
            "Bold, '**Hello**'",
            "Italicized, '*Hello*'",
            "Strikethrough, '~~Hello~~'",
            "SingleLine, '`Hello`'"
    })
    void testFormattingBuilder(String style, String expected) {
        Text text = switch (style) {
            case "Bold" -> Text.boldBuilder()
                    .withText("Hello").build();
            case "Italicized" -> Text.italicizedBuilder()
                    .withText("Hello").build();
            case "Strikethrough" -> Text.strikethroughBuilder()
                    .withText("Hello").build();
            case "SingleLine" -> Text.singleLineBuilder()
                    .withText("Hello").build();
            default -> throw new IllegalArgumentException("Unknown style");
        };

        assertEquals(expected, text.toMarkdown());
    }

    @Test
    void testEquals() {
        Text first = new Text("Hello");
        Text second = new Text("Hello");
        Text third = new Text("World");

        assertEquals(first, second);
        assertNotEquals(first, third);
        assertNotEquals(null, first);
    }

    @Test
    void testTypesNotEqual() {
        Text highlighted = new Text.Bold("Hello");
        Text italicized = new Text.Italicized("Hello");
        Text plain = new Text("Hello");

        assertNotEquals(highlighted, italicized);
        assertNotEquals(highlighted, plain);
    }

    @Test
    void testHashCode() {
        Text first = new Text("Hello");
        Text second = new Text("Hello");

        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void testTypesHashCode() {
        Text.Bold first = new Text.Bold("Hello");
        Text.Bold second = new Text.Bold("Hello");

        assertEquals(first.hashCode(), second.hashCode());
    }

    @ParameterizedTest
    @CsvSource({
            "Text",
            "Bold",
            "Italicized",
            "Strikethrough",
            "SingleLine"
    })
    void testIsBlock(String style) {
        Text text = switch (style) {
            case "Text" -> new Text("Hello");
            case "Bold" -> new Text.Bold("Hello");
            case "Italicized" -> new Text.Italicized("Hello");
            case "Strikethrough" -> new Text.Strikethrough("Hello");
            case "SingleLine" -> new Text.SingleLine("Hello");
            default -> throw new IllegalArgumentException("Unknown style");
        };

        assertFalse(text.isBlock());
    }
}
