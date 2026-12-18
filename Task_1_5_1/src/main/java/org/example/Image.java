package org.example;

import java.util.Objects;

/**
 * Изображение.
 */
public class Image extends Element {

    private final String alt;
    private final String url;

    /**
     * Создаёт изображение.
     *
     * @param alt текст альтернативного описания
     * @param url адрес изображения
     */
    public Image(String alt, String url) {
        this.alt = Objects.requireNonNullElse(alt, "");
        this.url = Objects.requireNonNullElse(url, "");
    }

    /**
     * Возвращает альтернативное описание.
     *
     * @return альтернативное описание
     */
    public String getAlt() {
        return alt;
    }

    /**
     * Возвращает адрес изображения.
     *
     * @return адрес изображения
     */
    public String getUrl() {
        return url;
    }

    /**
     * Создаёт билдер изображения.
     *
     * @return новый билдер
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * Преобразует изображение в Markdown.
     *
     * @return строка в формате Markdown
     */
    @Override
    public String toMarkdown() {
        return "![" + alt + "](" + url + ")";
    }

    /**
     * Проверяет, является ли элемент блочным.
     *
     * @return false, так как изображение является встроенным элементом
     */
    @Override
    public boolean isBlock() {
        return false;
    }

    /**
     * Сравнивает два изображения.
     *
     * @param obj объект для сравнения
     * @return true, если изображения равны
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Image image = (Image) obj;

        return alt.equals(image.alt)
                && url.equals(image.url);
    }

    /**
     * Возвращает хеш-код изображения.
     *
     * @return хеш-код
     */
    @Override
    public int hashCode() {
        return Objects.hash(alt, url);
    }

    /**
     * Билдер изображения.
     */
    public static class Builder {

        private String alt = "";
        private String url = "";

        /**
         * Задаёт альтернативное описание.
         *
         * @param alt альтернативное описание
         * @return текущий билдер
         */
        public Builder withAlt(String alt) {
            this.alt = Objects.requireNonNullElse(alt, "");
            return this;
        }

        /**
         * Задаёт адрес изображения.
         *
         * @param url адрес изображения
         * @return текущий билдер
         */
        public Builder withUrl(String url) {
            this.url = Objects.requireNonNullElse(url, "");
            return this;
        }

        /**
         * Создаёт изображение.
         *
         * @return готовое изображение
         */
        public Image build() {
            return new Image(alt, url);
        }
    }
}