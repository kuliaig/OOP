package org.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

class QuoteTest {

    @Test
    void simpleText() {
        Quote quote = new Quote("Hello");

        assertEquals("> Hello", quote.toMarkdown());
    }

    @Test
    void nullText() {
        Quote quote = new Quote((String) null);

        assertEquals("> ", quote.toMarkdown());
    }

    @Test
    void builderSimple() {
        Quote quote = Quote.builder()
                .addElement("Hello")
                .build();

        assertEquals("> Hello", quote.toMarkdown());
    }

    @Test
    void builderMultiple() {
        Quote quote = Quote.builder()
                .addElement("Hello")
                .addElement("World")
                .build();

        assertEquals("> Hello\n> World", quote.toMarkdown());
    }

    @Test
    void formatting() {
        Quote quote = Quote.builder()
                .addElement(new Text.Bold("Bold"))
                .addElement(new Text.Italicized("Italic"))
                .build();

        assertEquals("> **Bold**\n> *Italic*", quote.toMarkdown());
    }

    @Test
    void multiline() {
        Quote quote = Quote.builder()
                .addElement(new Text("Line1\nLine2"))
                .build();

        assertEquals("> Line1\n> Line2", quote.toMarkdown());
    }

    @Test
    void multilineWithMultiple() {
        Quote quote = Quote.builder()
                .addElement(new Text("A\nB"))
                .addElement(new Text("C"))
                .build();

        assertEquals("> A\n> B\n> C", quote.toMarkdown());
    }

    @Test
    void withElements() {
        List<Element> elements = List.of(
                new Text("Hello"),
                new Text.Italicized("World")
        );

        Quote quote = Quote.builder()
                .withElements(elements)
                .build();

        assertEquals("> Hello\n> *World*", quote.toMarkdown());
    }

    @Test
    void withElementsReplaces() {
        Quote quote = Quote.builder()
                .addElement("Old")
                .withElements(List.of(new Text("New")))
                .build();

        assertEquals("> New", quote.toMarkdown());
    }

    @Test
    void withNullElements() {
        Quote quote = Quote.builder()
                .withElements(null)
                .build();

        assertEquals("", quote.toMarkdown());
    }

    @Test
    void empty() {
        Quote quote = Quote.builder().build();

        assertEquals("", quote.toMarkdown());
    }

    @Test
    void nullList() {
        Quote quote = new Quote((List<Element>) null);

        assertEquals("", quote.toMarkdown());
    }

    @Test
    void blockInBuilder() {
        assertThrows(
                IllegalArgumentException.class,
                () -> Quote.builder().addElement(new Heading("Title"))
        );
    }

    @Test
    void blockInConstructor() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Quote(List.of(new Heading("Title")))
        );
    }

    @Test
    void nullInConstructor() {
        assertThrows(
                NullPointerException.class,
                () -> new Quote(Arrays.asList((Element) null))
        );
    }

    @Test
    void nullInBuilder() {
        assertThrows(
                NullPointerException.class,
                () -> Quote.builder().addElement(null)
        );
    }

    @Test
    void isBlock() {
        Quote quote = new Quote("Hello");

        assertTrue(quote.isBlock());
    }

    @Test
    void getElements() {
        Quote quote = Quote.builder()
                .addElement("Hello")
                .addElement("World")
                .build();

        assertEquals(2, quote.getElements().size());
    }

    @Test
    void equalsTest() {
        Quote first = new Quote("Hello");
        Quote second = Quote.builder().addElement("Hello").build();
        Quote third = new Quote("World");

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
        assertNotEquals(first, third);
        assertNotEquals(null, first);
    }

    @Test
    void differentElements() {
        Quote first = Quote.builder()
                .addElement("Hello")
                .addElement("World")
                .build();

        Quote second = Quote.builder()
                .addElement("Hello")
                .build();

        assertNotEquals(first, second);
    }

    @Test
    void formattingEquals() {
        Quote first = Quote.builder()
                .addElement("A")
                .addElement(new Text.Bold("B"))
                .build();

        Quote second = Quote.builder()
                .addElement(new Text("A"))
                .addElement(new Text.Bold("B"))
                .build();

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }
}