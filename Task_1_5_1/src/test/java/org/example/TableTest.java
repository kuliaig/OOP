package org.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TableTest {

    @Test
    void simple() {
        Table table = Table.builder()
                .withAlignments(Table.ALIGN_RIGHT, Table.ALIGN_LEFT)
                .addRow("Index", "Random")
                .addRow(1, 2)
                .addRow(3, 4)
                .build();

        assertEquals(
                "| Index | Random |\n" +
                        "| -----:| ------ |\n" +
                        "| 1 | 2 |\n" +
                        "| 3 | 4 |",
                table.toMarkdown()
        );
    }

    @Test
    void exampleFromTask() {
        Table.Builder builder = new Table.Builder()
                .withAlignments(Table.ALIGN_RIGHT, Table.ALIGN_LEFT)
                .withRowLimit(8)
                .addRow("Index", "Random");

        builder.addRow(1, new Text.Bold("8"));
        builder.addRow(2, 2);
        builder.addRow(3, 3);
        builder.addRow(4, new Text.Bold("6"));
        builder.addRow(5, 3);

        assertEquals(
                "| Index | Random |\n" +
                        "| -----:| ------ |\n" +
                        "| 1 | **8** |\n" +
                        "| 2 | 2 |\n" +
                        "| 3 | 3 |\n" +
                        "| 4 | **6** |\n" +
                        "| 5 | 3 |",
                builder.build().toMarkdown()
        );
    }

    @Test
    void centerAlignment() {
        Table table = Table.builder()
                .withAlignments(Table.ALIGN_CENTER)
                .addRow("A")
                .addRow(1)
                .build();

        assertEquals(
                "| A |\n" +
                        "| :-----: |\n" +
                        "| 1 |",
                table.toMarkdown()
        );
    }

    @Test
    void defaultAlignment() {
        Table table = Table.builder()
                .withAlignments(Table.ALIGN_DEFAULT)
                .addRow("A")
                .addRow(1)
                .build();

        assertEquals(
                "| A |\n" +
                        "| ------ |\n" +
                        "| 1 |",
                table.toMarkdown()
        );
    }

    @Test
    void rowLimit() {
        Table table = Table.builder()
                .withAlignments(Table.ALIGN_LEFT)
                .withRowLimit(2)
                .addRow("A")
                .addRow(1)
                .addRow(2)
                .addRow(3)
                .build();

        assertEquals(
                "| A |\n" +
                        "| ------ |\n" +
                        "| 1 |",
                table.toMarkdown()
        );
    }

    @Test
    void rowLimitZeroMeansNoLimit() {
        Table table = Table.builder()
                .withAlignments(Table.ALIGN_LEFT)
                .withRowLimit(0)
                .addRow("A")
                .addRow(1)
                .addRow(2)
                .addRow(3)
                .build();

        assertEquals(
                "| A |\n" +
                        "| ------ |\n" +
                        "| 1 |\n" +
                        "| 2 |\n" +
                        "| 3 |",
                table.toMarkdown()
        );
    }

    @Test
    void negativeRowLimit() {
        assertThrows(
                IllegalArgumentException.class,
                () -> Table.builder().withRowLimit(-1)
        );
    }

    @Test
    void emptyRow() {
        assertThrows(
                IllegalArgumentException.class,
                () -> Table.builder().addRow()
        );
    }

    @Test
    void nullRow() {
        assertThrows(
                IllegalArgumentException.class,
                () -> Table.builder().addRow((Object[]) null)
        );
    }

    @Test
    void nullCell() {
        assertThrows(
                NullPointerException.class,
                () -> Table.builder().addRow("A", null)
        );
    }

    @Test
    void emptyTable() {
        Table table = Table.builder().build();

        assertEquals("", table.toMarkdown());
    }

    @Test
    void missingCells() {
        Table table = Table.builder()
                .withAlignments(Table.ALIGN_LEFT, Table.ALIGN_LEFT)
                .addRow("A", "B")
                .addRow(1)
                .build();

        assertEquals(
                "| A | B |\n" +
                        "| ------ | ------ |\n" +
                        "| 1 |  |",
                table.toMarkdown()
        );
    }

    @Test
    void blockElementNotAllowed() {
        assertThrows(
                IllegalArgumentException.class,
                () -> Table.builder()
                        .withAlignments(Table.ALIGN_LEFT)
                        .addRow(new Heading("Title"))
        );
    }

    @Test
    void isBlock() {
        Table table = Table.builder()
                .withAlignments(Table.ALIGN_LEFT)
                .addRow("A")
                .build();

        assertTrue(table.isBlock());
    }

    @Test
    void equalsTest() {
        Table first = Table.builder()
                .withAlignments(Table.ALIGN_LEFT)
                .addRow("A")
                .addRow(1)
                .build();

        Table second = Table.builder()
                .withAlignments(Table.ALIGN_LEFT)
                .addRow("A")
                .addRow(1)
                .build();

        Table third = Table.builder()
                .withAlignments(Table.ALIGN_RIGHT)
                .addRow("A")
                .addRow(1)
                .build();

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
        assertNotEquals(first, third);
        assertNotEquals(null, first);
    }

    @Test
    void differentRows() {
        Table first = Table.builder()
                .withAlignments(Table.ALIGN_LEFT)
                .addRow("A")
                .build();

        Table second = Table.builder()
                .withAlignments(Table.ALIGN_LEFT)
                .addRow("B")
                .build();

        assertNotEquals(first, second);
    }
}