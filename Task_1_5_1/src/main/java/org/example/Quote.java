package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Цитата.
 */
public class Quote extends Element {
    private final List<Element> elements;

    /**
     * Создаёт цитату из списка элементов.
     *
     * @param elements элементы цитаты
     */
    public Quote(List<Element> elements) {
        List<Element> safeElements =
                Objects.requireNonNullElse(elements, List.of());

        validateElements(safeElements);

        this.elements = List.copyOf(safeElements);
    }

    /**
     * Создаёт цитату из текста.
     *
     * @param text текст цитаты
     */
    public Quote(String text) {
        this(List.of(new Text(text)));
    }

    /**
     * Возвращает элементы цитаты.
     *
     * @return список элементов
     */
    public List<Element> getElements() {
        return elements;
    }

    private void validateElements(List<Element> safeElements) {
        for (Element element : safeElements) {
            Objects.requireNonNull(element, "Quote element cannot be null");

            if (element.isBlock()) {
                throw new IllegalArgumentException(
                        "Quote cannot contain block elements"
                );
            }
        }
    }

    /**
     * Создаёт построитель цитаты.
     *
     * @return новый построитель
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * Преобразует цитату в Markdown.
     *
     * @return строка в формате Markdown
     */
    @Override
    public String toMarkdown() {
        StringBuilder result = new StringBuilder();

        for (Element element : elements) {
            String text = element.toMarkdown();
            String[] lines = text.split("\n", -1);

            for (String line : lines) {
                if (!result.isEmpty()) {
                    result.append("\n");
                }

                result.append("> ").append(line);
            }
        }

        return result.toString();
    }

    /**
     * Проверяет, является ли элемент блочным.
     *
     * @return true, так как цитата является блочным элементом
     */
    @Override
    public boolean isBlock() {
        return true;
    }

    /**
     * Сравнивает две цитаты.
     *
     * @param obj объект для сравнения
     * @return true, если цитаты равны
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Quote quote = (Quote) obj;

        return elements.equals(quote.elements);
    }

    /**
     * Возвращает хеш-код цитаты.
     *
     * @return хеш-код
     */
    @Override
    public int hashCode() {
        return Objects.hash(elements);
    }

    /**
     * Построитель цитаты.
     */
    public static class Builder {
        private final List<Element> elements = new ArrayList<>();

        /**
         * Добавляет элемент в цитату.
         *
         * @param value добавляемое значение
         * @return текущий построитель
         */
        public Builder addElement(Object value) {
            Objects.requireNonNull(value, "Quote element cannot be null");

            Element element = Element.from(value);

            if (element.isBlock()) {
                throw new IllegalArgumentException(
                        "Quote cannot contain block elements"
                );
            }

            elements.add(element);
            return this;
        }

        /**
         * Заменяет элементы цитаты.
         *
         * @param elements новый список элементов
         * @return текущий построитель
         */
        public Builder withElements(List<Element> elements) {
            this.elements.clear();

            if (elements != null) {
                for (Element element : elements) {
                    addElement(element);
                }
            }

            return this;
        }

        /**
         * Создаёт цитату.
         *
         * @return готовая цитата
         */
        public Quote build() {
            return new Quote(elements);
        }
    }
}