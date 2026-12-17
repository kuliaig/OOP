package org.example;

import java.util.Objects;

/**
 * Ссылка.
 */
public class Link extends Element {

    private final String text;
    private final String url;

    /**
     * Создаёт ссылку.
     *
     * @param text текст ссылки
     * @param url  адрес ссылки
     */
    public Link(String text, String url) {
        this.text = Objects.requireNonNullElse(text, "");
        this.url = Objects.requireNonNullElse(url, "");
    }

    /**
     * Возвращает текст ссылки.
     *
     * @return текст ссылки
     */
    public String getText() {
        return text;
    }

    /**
     * Возвращает адрес ссылки.
     *
     * @return адрес ссылки
     */
    public String getUrl() {
        return url;
    }

    /**
     * Создаёт билдер ссылки.
     *
     * @return новый билдер
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * Преобразует ссылку в Markdown.
     *
     * @return строка в формате Markdown
     */
    @Override
    public String toMarkdown() {
        return "[" + text + "](" + url + ")";
    }

    /**
     * Проверяет, является ли элемент блочным.
     *
     * @return false, так как ссылка является встроенным элементом
     */
    @Override
    public boolean isBlock() {
        return false;
    }

    /**
     * Сравнивает две ссылки.
     *
     * @param obj объект для сравнения
     * @return true, если ссылки равны
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Link link = (Link) obj;

        return text.equals(link.text)
                && url.equals(link.url);
    }

    /**
     * Возвращает хеш-код ссылки.
     *
     * @return хеш-код
     */
    @Override
    public int hashCode() {
        return Objects.hash(text, url);
    }

    /**
     * Билдер ссылки.
     */
    public static class Builder {

        private String text = "";
        private String url = "";

        /**
         * Задаёт текст ссылки.
         *
         * @param text текст ссылки
         * @return текущий билдер
         */
        public Builder withText(String text) {
            this.text = Objects.requireNonNullElse(text, "");
            return this;
        }

        /**
         * Задаёт адрес ссылки.
         *
         * @param url адрес ссылки
         * @return текущий билдер
         */
        public Builder withUrl(String url) {
            this.url = Objects.requireNonNullElse(url, "");
            return this;
        }

        /**
         * Создаёт ссылку.
         *
         * @return готовая ссылка
         */
        public Link build() {
            return new Link(text, url);
        }
    }
}