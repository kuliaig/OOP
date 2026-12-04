package org.example;

/**
 * Оценка.
 */
public enum Mark {
    EXCELLENT(5),
    GOOD(4),
    SATISFACTORY(3),
    UNSATISFACTORY(2);

    private final int value;

    Mark(int value) {
        this.value = value;
    }

    /**
     * Получить значение оценки.
     *
     * @return значение
     */
    public int getValue() {
        return value;
    }
}

