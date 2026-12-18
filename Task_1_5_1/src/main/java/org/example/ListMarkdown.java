package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Маркированный или нумерованный список.
 */
public class ListMarkdown extends Element {
    private final List<ListItem> elements;
    private final boolean numbered;
    private final int start;

    /**
     * Создаёт список.
     *
     * @param elements пункты списка
     * @param numbered тип списка
     * @param start начальный номер
     */
    private ListMarkdown(List<ListItem> elements, boolean numbered, int start) {
        if (start < 1) {
            throw new IllegalArgumentException(
                    "Start number must be greater than zero"
            );
        }

        this.elements = List.copyOf(elements);
        this.numbered = numbered;
        this.start = start;
    }

    /**
     * Создаёт Builder для нового списка.
     *
     * @return Builder списка
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * Преобразует список в Markdown.
     *
     * @return строка с Markdown-разметкой
     */
    @Override
    public String toMarkdown() {
        return render("");
    }

    /**
     * Проверяет, является ли список блочным элементом.
     *
     * @return true, так как список является блочным элементом
     */
    @Override
    public boolean isBlock() {
        return true;
    }

    /**
     * Сравнивает списки по содержимому, типу и начальному номеру.
     *
     * @param obj объект для сравнения
     * @return true, если объекты равны
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        ListMarkdown list = (ListMarkdown) obj;

        return numbered == list.numbered
                && start == list.start
                && elements.equals(list.elements);
    }

    /**
     * Возвращает хеш-код списка.
     *
     * @return хеш-код списка
     */
    @Override
    public int hashCode() {
        return Objects.hash(elements, numbered, start);
    }

    /**
     * Создаёт список с помощью цепочки вызовов.
     */
    public static class Builder {
        private final ListBuilder root = new ListBuilder();
        private ListBuilder current = root;

        /**
         * Создаёт Builder.
         */
        private Builder() {
        }

        /**
         * Добавляет новый пункт списка.
         *
         * @param values элементы пункта
         */
        public Builder addElement(Object... values) {
            if (values == null || values.length == 0) {
                throw new IllegalArgumentException(
                        "List item cannot be empty"
                );
            }

            List<Element> elements = new ArrayList<>();

            for (Object value : values) {
                Objects.requireNonNull(
                        value, "List item element cannot be null"
                );

                Element element = Element.from(value);

                if (element.isBlock()) {
                    throw new IllegalArgumentException(
                            "Block elements cannot be added to a list item"
                    );
                }

                elements.add(element);
            }

            current.items.add(new ListItemBuilder(elements));

            return this;
        }

        /**
         * Добавляет пояснение к последнему пункту списка.
         *
         * @param value текст пояснения
         * @return текущий Builder
         */
        public Builder addText(Object value) {
            Objects.requireNonNull(
                    value, "Additional content cannot be null"
            );

            if (current.items.isEmpty()) {
                throw new IllegalStateException(
                        "Add a list item first"
                );
            }

            Element element = Element.from(value);

            if (element.isBlock()) {
                throw new IllegalArgumentException(
                        "Additional content must be an inline element"
                );
            }

            current.items.getLast().content.add(element);

            return this;
        }

        /**
         * Заменяет пункты текущего списка переданными элементами.
         *
         * @param elements элементы нового списка
         * @return текущий Builder
         */
        public Builder withElements(List<Element> elements) {
            current.items.clear();

            if (elements != null) {
                for (Element element : elements) {
                    addElement(element);
                }
            }

            return this;
        }

        /**
         * Задаёт тип текущего списка.
         *
         * @param numbered true для нумерованного списка
         * @return текущий Builder
         */
        public Builder withNumbered(boolean numbered) {
            current.numbered = numbered;
            return this;
        }

        /**
         * Задаёт начальный номер нумерованного списка.
         *
         * @param start начальный номер
         * @return текущий Builder
         */
        public Builder withStart(int start) {
            if (start < 1) {
                throw new IllegalArgumentException(
                        "Start number must be greater than zero"
                );
            }

            current.start = start;
            return this;
        }

        /**
         * Создаёт вложенный маркированный список.
         *
         * @return текущий Builder
         */
        public Builder increaseLevel() {
            return increaseLevel(false);
        }

        /**
         * Создаёт вложенный список заданного типа.
         *
         * @param numbered true для нумерованного списка
         * @return текущий Builder
         */
        public Builder increaseLevel(boolean numbered) {
            if (current.items.isEmpty()) {
                throw new IllegalStateException(
                        "Cannot create a nested list without a parent item"
                );
            }

            ListBuilder nested = new ListBuilder();
            nested.numbered = numbered;

            current.items.getLast().content.add(nested);

            nested.parent = current;
            current = nested;

            return this;
        }

        /**
         * Возвращается к родительскому списку.
         *
         * @return текущий Builder
         */
        public Builder decreaseLevel() {
            if (current.parent == null) {
                throw new IllegalStateException(
                        "Cannot decrease the list level below the root"
                );
            }

            current = current.parent;
            return this;
        }

        /**
         * Создаёт готовый список.
         *
         * @return готовый список Markdown
         */
        public ListMarkdown build() {
            return root.build();
        }
    }

    /**
     * Хранит элементы одного пункта списка.
     */
    private record ListItem(List<Element> elements, List<Object> content) {
        /**
         * Компактный конструктор: копирует списки для иммутабельности.
         */
        private ListItem {
            elements = List.copyOf(elements);
            content = List.copyOf(content);
        }
    }

    /**
     * Внутренний Builder одного уровня списка.
     */
    private static class ListBuilder {
        private final List<ListItemBuilder> items = new ArrayList<>();
        private ListBuilder parent;
        private boolean numbered;
        private int start = 1;

        /**
         * Создаёт готовый список из текущих данных.
         *
         * @return готовый список Markdown
         */
        private ListMarkdown build() {
            List<ListItem> result = new ArrayList<>();

            for (ListItemBuilder item : items) {
                List<Object> content = new ArrayList<>();

                for (Object value : item.content) {
                    if (value instanceof ListBuilder list) {
                        if (!list.items.isEmpty()) {
                            content.add(list.build());
                        }
                    } else {
                        content.add(value);
                    }
                }

                result.add(new ListItem(item.elements, content));
            }

            return new ListMarkdown(result, numbered, start);
        }
    }

    /**
     * Внутренний Builder одного пункта списка.
     */
    private static class ListItemBuilder {
        private final List<Element> elements;
        private final List<Object> content = new ArrayList<>();

        /**
         * Создаёт Builder пункта.
         *
         * @param elements элементы основного текста пункта
         */
        private ListItemBuilder(List<Element> elements) {
            this.elements = elements;
        }
    }

    /**
     * Преобразует список в строку с учётом отступа.
     *
     * @param indent отступ текущего уровня
     * @return строка с Markdown-разметкой
     */
    private String render(String indent) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < elements.size(); i++) {
            ListItem item = elements.get(i);

            String marker = numbered
                    ? (start + i) + ". "
                    : "- ";

            String itemIndent = indent + " ".repeat(marker.length());

            result.append(indent)
                    .append(marker);

            for (Element element : item.elements) {
                result.append(element.toMarkdown());
            }

            boolean previousWasList = false;

            for (Object content : item.content) {
                if (content instanceof ListMarkdown list) {
                    if (!list.elements.isEmpty()) {
                        result.append(previousWasList ? "\n\n" : "\n")
                                .append(list.render(itemIndent));
                        previousWasList = true;
                    }
                } else if (content instanceof Element element) {
                    result.append("\n")
                            .append(itemIndent)
                            .append(element.toMarkdown());

                    previousWasList = false;
                }
            }

            if (i < elements.size() - 1) {
                result.append("\n");
            }
        }

        return result.toString();
    }
}