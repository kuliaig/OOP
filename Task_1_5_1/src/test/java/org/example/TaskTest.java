package org.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaskTest {

    @Test
    void simple() {
        Task task = Task.builder()
                .addElement("Buy milk")
                .build();

        assertEquals("- [ ] Buy milk", task.toMarkdown());
    }

    @Test
    void checked() {
        Task task = Task.builder()
                .addCheckedElement("Buy milk")
                .build();

        assertEquals("- [x] Buy milk", task.toMarkdown());
    }

    @Test
    void multiple() {
        Task task = Task.builder()
                .addElement("Buy milk")
                .addCheckedElement("Walk dog")
                .addElement("Sleep")
                .build();

        assertEquals(
                "- [ ] Buy milk\n"
                        + "- [x] Walk dog\n"
                        + "- [ ] Sleep",
                task.toMarkdown()
        );
    }

    @Test
    void formatting() {
        Task task = Task.builder()
                .addElement("Buy ", new Text.Bold("milk"))
                .build();

        assertEquals("- [ ] Buy **milk**", task.toMarkdown());
    }

    @Test
    void nested() {
        Task task = Task.builder()
                .addElement("Parent")
                .increaseLevel()
                .addElement("Child")
                .addCheckedElement("Checked child")
                .decreaseLevel()
                .addElement("Second parent")
                .build();

        assertEquals(
                "- [ ] Parent\n"
                        + "  - [ ] Child\n"
                        + "  - [x] Checked child\n"
                        + "- [ ] Second parent",
                task.toMarkdown()
        );
    }

    @Test
    void deepNesting() {
        Task task = Task.builder()
                .addElement("A")
                .increaseLevel()
                .addElement("B")
                .increaseLevel()
                .addElement("C")
                .decreaseLevel()
                .decreaseLevel()
                .addElement("D")
                .build();

        assertEquals(
                "- [ ] A\n"
                        + "  - [ ] B\n"
                        + "    - [ ] C\n"
                        + "- [ ] D",
                task.toMarkdown()
        );
    }

    @Test
    void addText() {
        Task task = Task.builder()
                .addElement("Buy milk")
                .addText("Important")
                .build();

        assertEquals(
                "- [ ] Buy milk\n"
                        + "  Important",
                task.toMarkdown()
        );
    }

    @Test
    void withElements() {
        Task task = Task.builder()
                .withElements(java.util.List.of(
                        new Text("One"),
                        new Text("Two")
                ))
                .build();

        assertEquals("- [ ] One\n- [ ] Two", task.toMarkdown());
    }

    @Test
    void empty() {
        Task task = Task.builder().build();

        assertEquals("", task.toMarkdown());
    }

    @Test
    void blockElementNotAllowed() {
        assertThrows(
                IllegalArgumentException.class,
                () -> Task.builder().addElement(new Heading("Title"))
        );
    }

    @Test
    void emptyItem() {
        assertThrows(
                IllegalArgumentException.class,
                () -> Task.builder().addElement()
        );
    }

    @Test
    void nullItem() {
        assertThrows(
                IllegalArgumentException.class,
                () -> Task.builder().addElement((Object[]) null)
        );
    }

    @Test
    void addTextWithoutItem() {
        assertThrows(
                IllegalStateException.class,
                () -> Task.builder().addText("text")
        );
    }

    @Test
    void nestedWithoutItem() {
        assertThrows(
                IllegalStateException.class,
                () -> Task.builder().increaseLevel()
        );
    }

    @Test
    void decreaseRoot() {
        assertThrows(
                IllegalStateException.class,
                () -> Task.builder().decreaseLevel()
        );
    }

    @Test
    void isBlock() {
        Task task = Task.builder().addElement("Buy milk").build();

        assertTrue(task.isBlock());
    }

    @Test
    void equalsTest() {
        Task first = Task.builder()
                .addElement("A")
                .build();

        Task second = Task.builder()
                .addElement("A")
                .build();

        Task third = Task.builder()
                .addElement("B")
                .build();

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
        assertNotEquals(first, third);
        assertNotEquals(null, first);
    }

    @Test
    void checkedNotEqual() {
        Task first = Task.builder()
                .addElement("A")
                .build();

        Task second = Task.builder()
                .addCheckedElement("A")
                .build();

        assertNotEquals(first, second);
    }

    @Test
    void nestedEquals() {
        Task first = Task.builder()
                .addElement("A")
                .increaseLevel()
                .addElement("B")
                .build();

        Task second = Task.builder()
                .addElement("A")
                .increaseLevel()
                .addElement("B")
                .build();

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void differentNested() {
        Task first = Task.builder()
                .addElement("A")
                .increaseLevel()
                .addElement("B")
                .build();

        Task second = Task.builder()
                .addElement("A")
                .increaseLevel()
                .addElement("C")
                .build();

        assertNotEquals(first, second);
    }
}