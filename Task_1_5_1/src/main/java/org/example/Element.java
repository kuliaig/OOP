package org.example;

/**
 * Базовый класс.
 */
public abstract class Element {

    /**
     * Преобразует другие типы данных в текст.
     *
     * @param value значение
     * @return текст
     */
    public static Element from(Object value) {
        if (value == null) {
            return new Text("");
        }

        if (value instanceof Element element) {
            return element;
        }

        return new Text(String.valueOf(value));
    }

    /**
     * Преобразования элемента в строку
     * формата Markdown.
     *
     * @return строка нужного формата
     */
    public abstract String toMarkdown();

    /**
     * Является ли элемент блочным.
     *
     * @return true если да
     */
    public abstract boolean isBlock();

    @Override
    public abstract boolean equals(Object obj);

    @Override
    public abstract int hashCode();

    @Override
    public String toString() {
        return toMarkdown();
    }
}
