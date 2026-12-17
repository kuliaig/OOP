package org.example;

import java.util.Objects;

/**
 * Блок кода.
 */
public class CodeBlock extends Element {

    private final String code;
    private final String language;

    /**
     * Создаёт блок кода.
     *
     * @param code код
     * @param language язык кода (может быть пустым)
     */
    public CodeBlock(String code, String language) {
        this.code = Objects.requireNonNullElse(code, "");
        this.language = Objects.requireNonNullElse(language, "");
    }

    /**
     * Создаёт блок кода без языка.
     *
     * @param code код
     */
    public CodeBlock(String code) {
        this(code, "");
    }

    /**
     * Возвращает код.
     *
     * @return код
     */
    public String getCode() {
        return code;
    }

    /**
     * Возвращает язык кода.
     *
     * @return язык кода
     */
    public String getLanguage() {
        return language;
    }

    /**
     * Создаёт билдер блока кода.
     *
     * @return новый билдер
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * Преобразует блок кода в Markdown.
     *
     * @return строка в формате Markdown
     */
    @Override
    public String toMarkdown() {
        return "```" + language + "\n" + code + "\n```";
    }

    /**
     * Проверяет, является ли элемент блочным.
     *
     * @return true, так как блок кода является блочным элементом
     */
    @Override
    public boolean isBlock() {
        return true;
    }

    /**
     * Сравнивает два блока кода.
     *
     * @param obj объект для сравнения
     * @return true, если блоки кода равны
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        CodeBlock other = (CodeBlock) obj;

        return code.equals(other.code)
                && language.equals(other.language);
    }

    /**
     * Возвращает хеш-код блока кода.
     *
     * @return хеш-код
     */
    @Override
    public int hashCode() {
        return Objects.hash(code, language);
    }

    /**
     * Билдер блока кода.
     */
    public static class Builder {

        private String code = "";
        private String language = "";

        /**
         * Задаёт код.
         *
         * @param code код
         * @return текущий билдер
         */
        public Builder withCode(String code) {
            this.code = Objects.requireNonNullElse(code, "");
            return this;
        }

        /**
         * Задаёт язык кода.
         *
         * @param language язык кода
         * @return текущий билдер
         */
        public Builder withLanguage(String language) {
            this.language = Objects.requireNonNullElse(language, "");
            return this;
        }

        /**
         * Создаёт блок кода.
         *
         * @return готовый блок кода
         */
        public CodeBlock build() {
            return new CodeBlock(code, language);
        }
    }
}