package org.example;

import java.util.Objects;
import java.util.function.Function;

/**
 * Простой текст и его форматирования.
 */
public class Text extends Element {

    private final String text;

    /**
     * Конструктор.
     *
     * @param text текст
     */
    public Text(String text) {
        this.text = Objects.requireNonNullElse(text, "");
    }

    /**
     * Общий builder для создания текста.
     */
    public static class Builder<T extends Text> {

        private final Function<String, T> constructor;
        private String text = "";

        public Builder(Function<String, T> constructor) {
            this.constructor = constructor;
        }

        public Builder<T> withText(String text) {
            this.text = text;
            return this;
        }

        public T build() {
            return constructor.apply(text);
        }
    }

    /**
     * Builder для создания текста.
     */
    public static Builder<Text> builder() {
        return new Builder<>(Text::new);
    }

    /**
     * Builder для создания текста
     * с выделением.
     */
    public static Builder<Bold> boldBuilder() {
        return new Builder<>(Bold::new);
    }

    /**
     * Builder для создания текста
     * курсивом.
     */
    public static Builder<Italicized> italicizedBuilder() {
        return new Builder<>(Italicized::new);
    }

    /**
     * Builder для создания
     * однострочного кода.
     */
    public static Builder<SingleLine> singleLineBuilder() {
        return new Builder<>(SingleLine::new);
    }

    /**
     * Builder для создания
     * зачеркнутого текста.
     */
    public static Builder<Strikethrough> strikethroughBuilder() {
        return new Builder<>(Strikethrough::new);
    }

    @Override
    public boolean isBlock() {
        return false;
    }

    @Override
    public String toMarkdown() {
        return text;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Text other = (Text) obj;

        return text.equals(other.text);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), text);
    }

    /**
     * Текст с выделением.
     */
    public static class Bold extends Text {

        /**
         * Конструктор.
         *
         * @param text текст
         */
        public Bold(String text) {
            super(text);
        }

        @Override
        public String toMarkdown() {
            return "**" + super.toMarkdown() + "**";
        }
    }

    /**
     * Текст курсивом.
     */
    public static class Italicized extends Text {

        /**
         * Конструктор.
         *
         * @param text текст
         */
        public Italicized(String text) {
            super(text);
        }

        @Override
        public String toMarkdown() {
            return "*" + super.toMarkdown() + "*";
        }
    }

    /**
     * Зачеркнутый текст.
     */
    public static class Strikethrough extends Text {

        /**
         * Конструктор.
         *
         * @param text текст
         */
        public Strikethrough(String text) {
            super(text);
        }

        @Override
        public String toMarkdown() {
            return "~~" + super.toMarkdown() + "~~";
        }
    }

    /**
     * Однострочный код.
     */
    public static class SingleLine extends Text {

        /**
         * Конструктор.
         *
         * @param text текст
         */
        public SingleLine(String text) {
            super(text);
        }

        @Override
        public String toMarkdown() {
            return "`" + super.toMarkdown() + "`";
        }
    }
}
