package org.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;

class LinkTest {

    @Test
    void simple() {
        Link link = new Link("Google", "https://google.com");

        assertEquals("[Google](https://google.com)", link.toMarkdown());
    }

    @Test
    void nullText() {
        Link link = new Link(null, "https://google.com");

        assertEquals("[](https://google.com)", link.toMarkdown());
    }

    @Test
    void nullUrl() {
        Link link = new Link("Google", null);

        assertEquals("[Google]()", link.toMarkdown());
    }

    @Test
    void bothNull() {
        Link link = new Link(null, null);

        assertEquals("[]()", link.toMarkdown());
    }

    @Test
    void builder() {
        Link link = Link.builder()
                .withText("Google")
                .withUrl("https://google.com")
                .build();

        assertEquals("[Google](https://google.com)", link.toMarkdown());
    }

    @Test
    void builderEmpty() {
        Link link = Link.builder().build();

        assertEquals("[]()", link.toMarkdown());
    }

    @Test
    void builderNullValues() {
        Link link = Link.builder()
                .withText(null)
                .withUrl(null)
                .build();

        assertEquals("[]()", link.toMarkdown());
    }

    @Test
    void getters() {
        Link link = new Link("Google", "https://google.com");

        assertEquals("Google", link.getText());
        assertEquals("https://google.com", link.getUrl());
    }

    @Test
    void isBlock() {
        Link link = new Link("Google", "https://google.com");

        assertFalse(link.isBlock());
    }

    @Test
    void equalsTest() {
        Link first = new Link("Google", "https://google.com");
        Link second = Link.builder()
                .withText("Google")
                .withUrl("https://google.com")
                .build();
        Link third = new Link("Yandex", "https://yandex.ru");

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
        assertNotEquals(first, third);
        assertNotEquals(null, first);
    }

    @Test
    void differentText() {
        Link first = new Link("A", "https://x.com");
        Link second = new Link("B", "https://x.com");

        assertNotEquals(first, second);
    }

    @Test
    void differentUrl() {
        Link first = new Link("A", "https://x.com");
        Link second = new Link("A", "https://y.com");

        assertNotEquals(first, second);
    }
}