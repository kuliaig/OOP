package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Задача.
 */
public class Task extends Element {

    private final List<TaskItem> elements;

    /**
     * Создаёт задачу из списка пунктов.
     *
     * @param elements пункты задачи
     */
    private Task(List<TaskItem> elements) {
        this.elements = List.copyOf(elements);
    }

    /**
     * Создаёт билдер задачи.
     *
     * @return новый билдер
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * Преобразует задачу в Markdown.
     *
     * @return строка в формате Markdown
     */
    @Override
    public String toMarkdown() {
        return render("");
    }

    /**
     * Проверяет, является ли элемент блочным.
     *
     * @return true, так как задача является блочным элементом
     */
    @Override
    public boolean isBlock() {
        return true;
    }

    /**
     * Сравнивает две задачи.
     *
     * @param obj объект для сравнения
     * @return true, если задачи равны
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Task task = (Task) obj;

        return elements.equals(task.elements);
    }

    /**
     * Возвращает хеш-код задачи.
     *
     * @return хеш-код
     */
    @Override
    public int hashCode() {
        return Objects.hash(elements);
    }

    /**
     * Билдер задачи.
     */
    public static class Builder {

        private final TaskBuilder root = new TaskBuilder();
        private TaskBuilder current = root;

        /**
         * Создаёт билдер.
         */
        private Builder() {
        }

        /**
         * Добавляет невыполненный пункт.
         *
         * @param values элементы пункта
         * @return текущий билдер
         */
        public Builder addElement(Object... values) {
            return addElement(false, values);
        }

        /**
         * Добавляет выполненный пункт.
         *
         * @param values элементы пункта
         * @return текущий билдер
         */
        public Builder addCheckedElement(Object... values) {
            return addElement(true, values);
        }

        /**
         * Добавляет пункт с указанным состоянием.
         *
         * @param checked выполнена ли задача
         * @param values  элементы пункта
         * @return текущий билдер
         */
        public Builder addElement(boolean checked, Object... values) {
            if (values == null || values.length == 0) {
                throw new IllegalArgumentException(
                        "Task item cannot be empty"
                );
            }

            List<Element> elements = new ArrayList<>();

            for (Object value : values) {
                Objects.requireNonNull(
                        value, "Task item element cannot be null"
                );

                Element element = Element.from(value);

                if (element.isBlock()) {
                    throw new IllegalArgumentException(
                            "Block elements cannot be added to a task item"
                    );
                }

                elements.add(element);
            }

            current.items.add(new TaskItemBuilder(elements, checked));

            return this;
        }

        /**
         * Добавляет пояснение к последнему пункту.
         *
         * @param value текст пояснения
         * @return текущий билдер
         */
        public Builder addText(Object value) {
            Objects.requireNonNull(
                    value, "Additional content cannot be null"
            );

            if (current.items.isEmpty()) {
                throw new IllegalStateException(
                        "Add a task item first"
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
         * Заменяет пункты текущего уровня.
         *
         * @param elements новые пункты
         * @return текущий билдер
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
         * Создаёт вложенный список задач.
         *
         * @return текущий билдер
         */
        public Builder increaseLevel() {
            if (current.items.isEmpty()) {
                throw new IllegalStateException(
                        "Cannot create a nested task without a parent item"
                );
            }

            TaskBuilder nested = new TaskBuilder();

            current.items.getLast().content.add(nested);

            nested.parent = current;
            current = nested;

            return this;
        }

        /**
         * Возвращается к родительскому уровню.
         *
         * @return текущий билдер
         */
        public Builder decreaseLevel() {
            if (current.parent == null) {
                throw new IllegalStateException(
                        "Cannot decrease the task level below the root"
                );
            }

            current = current.parent;
            return this;
        }

        /**
         * Создаёт задачу.
         *
         * @return готовая задача
         */
        public Task build() {
            return root.build();
        }
    }

    /**
     * Пункт задачи.
     */
    private record TaskItem(List<Element> elements,
                            List<Object> content,
                            boolean checked) {

        /**
         * Компактный конструктор: копирует списки для иммутабельности.
         */
        private TaskItem {
            elements = List.copyOf(elements);
            content = List.copyOf(content);
        }
    }

    /**
     * Внутренний билдер одного уровня.
     */
    private static class TaskBuilder {

        private final List<TaskItemBuilder> items = new ArrayList<>();
        private TaskBuilder parent;

        /**
         * Создаёт готовую задачу из текущих данных.
         *
         * @return готовая задача
         */
        private Task build() {
            List<TaskItem> result = new ArrayList<>();

            for (TaskItemBuilder item : items) {
                List<Object> content = new ArrayList<>();

                for (Object value : item.content) {
                    if (value instanceof TaskBuilder list) {
                        if (!list.items.isEmpty()) {
                            content.add(list.build());
                        }
                    } else {
                        content.add(value);
                    }
                }

                result.add(new TaskItem(
                        item.elements,
                        content,
                        item.checked
                ));
            }

            return new Task(result);
        }
    }

    /**
     * Внутренний билдер одного пункта.
     */
    private static class TaskItemBuilder {

        private final List<Element> elements;
        private final List<Object> content = new ArrayList<>();
        private final boolean checked;

        /**
         * Создаёт билдер пункта.
         *
         * @param elements элементы основного текста
         * @param checked  выполнена ли задача
         */
        private TaskItemBuilder(List<Element> elements, boolean checked) {
            this.elements = elements;
            this.checked = checked;
        }
    }

    /**
     * Преобразует задачу в строку с учётом отступа.
     *
     * @param indent отступ текущего уровня
     * @return строка с Markdown-разметкой
     */
    private String render(String indent) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < elements.size(); i++) {
            TaskItem item = elements.get(i);

            String marker = "- [" + (item.checked() ? "x" : " ") + "] ";

            String itemIndent = indent + "  ";

            result.append(indent).append(marker);

            for (Element element : item.elements()) {
                result.append(element.toMarkdown());
            }

            boolean previousWasList = false;

            for (Object content : item.content()) {
                if (content instanceof Task nested) {
                    if (!nested.elements.isEmpty()) {
                        result.append(previousWasList ? "\n\n" : "\n")
                                .append(nested.render(itemIndent));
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