package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * Заголовок.
 */
public class Heading extends Element {

    private final List<Element> elements;
    private final int level;

    /**
     * Конструктор.
     *
     * @param elements элементы содержимого заголовка
     * @param level уровень заголовка (от 1 до 6)
     */
    public Heading(List<Element> elements, int level) {
        if (level < 1 || level > 6) {
            throw new IllegalArgumentException(
                    "Heading level must be between 1 and 6"
            );
        }

        List<Element> safeElements =
                Objects.requireNonNullElse(elements, List.of());

        validateElements(safeElements);

        this.elements = new ArrayList<>(safeElements);
        this.level = level;
    }

    /**
     * Конструктор с уровнем заголовка по умолчанию.
     *
     * @param elements элементы содержимого заголовка
     */
    public Heading(List<Element> elements) {
        this(elements, 1);
    }

    /**
     * Конструктор для заголовка с обычным текстом.
     *
     * @param text текст заголовка
     * @param level уровень заголовка
     */
    public Heading(String text, int level) {
        this(List.of(new Text(text)), level);
    }

    /**
     * Конструктор с обычным текстом и уровнем по умолчанию.
     *
     * @param text текст заголовка
     */
    public Heading(String text) {
        this(text, 1);
    }

    /**
     * Builder.
     */
    public static class Builder {

        private final List<Element> elements = new ArrayList<>();
        private int level = 1;

        /**
         * Добавляет элемент в заголовок.
         *
         * @param element добавляемый элемент
         * @return билдер
         */
        public Builder addElement(Object element) {
            elements.add(Element.from(element));
            return this;
        }

        /**
         * Заменяет содержимое заголовка.
         *
         * @param elements элементы заголовка
         * @return билдер
         */
        public Builder withElements(List<Element> elements) {
            this.elements.clear();
            this.elements.addAll(
                    Objects.requireNonNullElse(elements, List.of())
            );
            return this;
        }

        /**
         * Добавляет уровень в билдер.
         *
         * @param level уровень заголовка
         * @return билдер
         */
        public Builder withLevel(int level) {
            if (level < 1 || level > 6) {
                throw new IllegalArgumentException(
                        "Heading level must be between 1 and 6"
                );
            }

            this.level = level;
            return this;
        }

        /**
         * Создает новый заголовок.
         *
         * @return заголовок
         */
        public Heading build() {
            return new Heading(elements, level);
        }
    }

    /**
     * Builder для создания заголовка.
     *
     * @return билдер
     */
    public static Builder builder() {
        return new Builder();
    }

    @Override
    public String toMarkdown() {
        String content = elements.stream()
                .map(Element::toMarkdown)
                .collect(Collectors.joining(" "));

        return "#".repeat(level) + " " + content;
    }

    @Override
    public boolean isBlock() {
        return true;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Heading other = (Heading) obj;

        return level == other.level
                && elements.equals(other.elements);
    }

    @Override
    public int hashCode() {
        return Objects.hash(elements, level);
    }

    private static void validateElements(List<Element> elements) {
        for (Element element : elements) {
            Objects.requireNonNull(element, "Heading element cannot be null");

            if (element.isBlock()) {
                throw new IllegalArgumentException(
                        "Element cannot be added to a heading"
                );
            }
        }
    }
}
