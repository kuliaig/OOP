package org.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CodeBlockTest {

    @Test
    void simple() {
        CodeBlock block = new CodeBlock("int x = 1;");

        assertEquals("```\nint x = 1;\n```", block.toMarkdown());
    }

    @Test
    void withLanguage() {
        CodeBlock block = new CodeBlock("int x = 1;", "java");

        assertEquals("```java\nint x = 1;\n```", block.toMarkdown());
    }

    @Test
    void multiline() {
        CodeBlock block = new CodeBlock("line1\nline2", "java");

        assertEquals("```java\nline1\nline2\n```", block.toMarkdown());
    }

    @Test
    void nullCode() {
        CodeBlock block = new CodeBlock(null);

        assertEquals("```\n\n```", block.toMarkdown());
    }

    @Test
    void nullLanguage() {
        CodeBlock block = new CodeBlock("code", null);

        assertEquals("```\ncode\n```", block.toMarkdown());
    }

    @Test
    void builder() {
        CodeBlock block = CodeBlock.builder()
                .withCode("int x = 1;")
                .withLanguage("java")
                .build();

        assertEquals("```java\nint x = 1;\n```", block.toMarkdown());
    }

    @Test
    void builderEmpty() {
        CodeBlock block = CodeBlock.builder().build();

        assertEquals("```\n\n```", block.toMarkdown());
    }

    @Test
    void builderNullValues() {
        CodeBlock block = CodeBlock.builder()
                .withCode(null)
                .withLanguage(null)
                .build();

        assertEquals("```\n\n```", block.toMarkdown());
    }

    @Test
    void getters() {
        CodeBlock block = new CodeBlock("code", "java");

        assertEquals("code", block.getCode());
        assertEquals("java", block.getLanguage());
    }

    @Test
    void isBlock() {
        CodeBlock block = new CodeBlock("code");

        assertTrue(block.isBlock());
    }

    @Test
    void equalsTest() {
        CodeBlock first = new CodeBlock("code", "java");
        CodeBlock second = CodeBlock.builder()
                .withCode("code")
                .withLanguage("java")
                .build();
        CodeBlock third = new CodeBlock("other", "java");

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
        assertNotEquals(first, third);
        assertNotEquals(null, first);
    }

    @Test
    void differentLanguage() {
        CodeBlock first = new CodeBlock("code", "java");
        CodeBlock second = new CodeBlock("code", "python");

        assertNotEquals(first, second);
    }

    @Test
    void differentCode() {
        CodeBlock first = new CodeBlock("a", "java");
        CodeBlock second = new CodeBlock("b", "java");

        assertNotEquals(first, second);
    }
}