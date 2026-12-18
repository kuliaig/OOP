package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Таблица.
 */
public class Table extends Element {

    public static final String ALIGN_LEFT = "left";
    public static final String ALIGN_RIGHT = "right";
    public static final String ALIGN_CENTER = "center";
    public static final String ALIGN_DEFAULT = "default";

    private final List<String> alignments;
    private final List<List<Element>> rows;
    private final int rowLimit;

    private Table(List<String> alignments,
                  List<List<Element>> rows,
                  int rowLimit) {
        this.alignments = List.copyOf(alignments);
        this.rows = List.copyOf(rows);
        this.rowLimit = rowLimit;
    }

    /**
     * Создаёт билдер таблицы.
     *
     * @return новый билдер
     */
    public static Builder builder() {
        return new Builder();
    }

    @Override
    public String toMarkdown() {
        if (rows.isEmpty()) {
            return "";
        }

        int columns = alignments.size();
        StringBuilder result = new StringBuilder();

        result.append("|");
        for (int i = 0; i < columns; i++) {
            Element cell = i < rows.get(0).size() ? rows.get(0).get(i) : null;
            result.append(" ")
                    .append(cell == null ? "" : cell.toMarkdown())
                    .append(" |");
        }
        result.append("\n");

        result.append("|");
        for (String align : alignments) {
            if (ALIGN_RIGHT.equals(align)) {
                result.append(" -----:|");
            } else if (ALIGN_CENTER.equals(align)) {
                result.append(" :-----: |");
            } else {
                result.append(" ------ |");
            }
        }

        for (int r = 1; r < rows.size(); r++) {
            result.append("\n|");
            for (int i = 0; i < columns; i++) {
                Element cell = i < rows.get(r).size() ? rows.get(r).get(i) : null;
                result.append(" ")
                        .append(cell == null ? "" : cell.toMarkdown())
                        .append(" |");
            }
        }

        return result.toString();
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

        Table table = (Table) obj;

        return rowLimit == table.rowLimit
                && alignments.equals(table.alignments)
                && rows.equals(table.rows);
    }

    @Override
    public int hashCode() {
        return Objects.hash(alignments, rows, rowLimit);
    }

    /**
     * Билдер таблицы.
     */
    public static class Builder {

        private final List<String> alignments = new ArrayList<>();
        private final List<List<Element>> rows = new ArrayList<>();
        private int rowLimit = 0;

        /**
         * Задаёт выравнивания столбцов.
         *
         * @param alignments выравнивания
         * @return текущий билдер
         */
        public Builder withAlignments(String... alignments) {
            this.alignments.clear();

            if (alignments != null) {
                for (String align : alignments) {
                    this.alignments.add(
                            Objects.requireNonNullElse(align, ALIGN_DEFAULT)
                    );
                }
            }

            return this;
        }

        /**
         * Задаёт максимальное количество строк.
         *
         * @param rowLimit максимум строк (0 — без ограничения)
         * @return текущий билдер
         */
        public Builder withRowLimit(int rowLimit) {
            if (rowLimit < 0) {
                throw new IllegalArgumentException(
                        "Row limit cannot be negative"
                );
            }

            this.rowLimit = rowLimit;
            return this;
        }

        /**
         * Добавляет строку.
         *
         * @param values ячейки строки
         * @return текущий билдер
         */
        public Builder addRow(Object... values) {
            if (values == null || values.length == 0) {
                throw new IllegalArgumentException(
                        "Table row cannot be empty"
                );
            }

            List<Element> row = new ArrayList<>();

            for (Object value : values) {
                Objects.requireNonNull(value, "Table cell cannot be null");

                Element element = Element.from(value);

                if (element.isBlock()) {
                    throw new IllegalArgumentException(
                            "Block elements cannot be added to a table cell"
                    );
                }

                row.add(element);
            }

            rows.add(row);
            return this;
        }

        /**
         * Создаёт таблицу.
         *
         * @return готовая таблица
         */
        public Table build() {
            List<List<Element>> limitedRows = rows;

            if (rowLimit > 0 && rows.size() > rowLimit) {
                limitedRows = rows.subList(0, rowLimit);
            }

            return new Table(alignments, limitedRows, rowLimit);
        }
    }
}