package org.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;

class ImageTest {

    @Test
    void simple() {
        Image image = new Image("Alt", "https://example.com/img.png");

        assertEquals("![Alt](https://example.com/img.png)", image.toMarkdown());
    }

    @Test
    void nullAlt() {
        Image image = new Image(null, "https://example.com/img.png");

        assertEquals("![](https://example.com/img.png)", image.toMarkdown());
    }

    @Test
    void nullUrl() {
        Image image = new Image("Alt", null);

        assertEquals("![Alt]()", image.toMarkdown());
    }

    @Test
    void bothNull() {
        Image image = new Image(null, null);

        assertEquals("![]()", image.toMarkdown());
    }

    @Test
    void builder() {
        Image image = Image.builder()
                .withAlt("Alt")
                .withUrl("https://example.com/img.png")
                .build();

        assertEquals("![Alt](https://example.com/img.png)", image.toMarkdown());
    }

    @Test
    void builderEmpty() {
        Image image = Image.builder().build();

        assertEquals("![]()", image.toMarkdown());
    }

    @Test
    void builderNullValues() {
        Image image = Image.builder()
                .withAlt(null)
                .withUrl(null)
                .build();

        assertEquals("![]()", image.toMarkdown());
    }

    @Test
    void getters() {
        Image image = new Image("Alt", "https://example.com/img.png");

        assertEquals("Alt", image.getAlt());
        assertEquals("https://example.com/img.png", image.getUrl());
    }

    @Test
    void isBlock() {
        Image image = new Image("Alt", "https://example.com/img.png");

        assertFalse(image.isBlock());
    }

    @Test
    void equalsTest() {
        Image first = new Image("Alt", "https://example.com/img.png");
        Image second = Image.builder()
                .withAlt("Alt")
                .withUrl("https://example.com/img.png")
                .build();
        Image third = new Image("Other", "https://example.com/other.png");

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
        assertNotEquals(first, third);
        assertNotEquals(null, first);
    }

    @Test
    void differentAlt() {
        Image first = new Image("A", "https://x.com/img.png");
        Image second = new Image("B", "https://x.com/img.png");

        assertNotEquals(first, second);
    }

    @Test
    void differentUrl() {
        Image first = new Image("A", "https://x.com/img.png");
        Image second = new Image("A", "https://y.com/img.png");

        assertNotEquals(first, second);
    }
}