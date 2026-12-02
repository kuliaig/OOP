package org.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Дисциплина в зачетной книжке.
 */
public class Discipline {
    private final String name;
    private final List<Attempt> attempts = new ArrayList<>();

    public Discipline(String name) {
        this.name = name;
    }

    /**
     * Получить имя дисциплины.
     *
     * @return имя
     */
    public String getName() {
        return name;
    }

    /**
     * Получить попытки сдачи.
     *
     * @return попытки
     */
    public List<Attempt> getAttempts() {
        return Collections.unmodifiableList(attempts);
    }

    /**
     * Добавить результат контроля
     * (если существует, заменяется новым).+
     *
     * @param newAttempt результат
     */
    public void addAttempt(Attempt newAttempt, int currentSemester) {
        if (newAttempt.getSemester() < 1 ||
                newAttempt.getSemester() > currentSemester) {
            throw new IllegalArgumentException(
                    "Некорректный номер семестра"
            );
        }

        for (int i = 0; i < attempts.size(); i++) {
            if (attempts.get(i).getSemester() == newAttempt.getSemester()) {
                attempts.set(i, newAttempt);
                return;
            }
        }

        attempts.add(newAttempt);
    }
}