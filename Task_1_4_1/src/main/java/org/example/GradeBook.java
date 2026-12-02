package org.example;

import java.util.ArrayList;
import java.util.List;

/**
 * Электронная зачётная книжка студента.
 */
public class GradeBook {
    private final List<Discipline> disciplines = new ArrayList<>();
    private final EducationType educationType;
    private int currentSemester;
    private final int totalDiplomaMarks;

    private Mark qualificationWorkMark;

    /**
     * Конструктор.
     *
     * @param educationType тип обучения
     * @param currentSemester текущий семестр
     * @param totalDiplomaMarks общее количество оценок за обучение
     */
    public GradeBook(EducationType educationType, int currentSemester,
                     int totalDiplomaMarks) {
        if (currentSemester < 1 || currentSemester > 8) {
            throw new IllegalArgumentException("Некорректный номер семестра");
        }
        if (educationType == null) {
            throw new IllegalArgumentException("Не указана форма обучения");
        }

        if (totalDiplomaMarks <= 0) {
            throw new IllegalArgumentException(
                    "Количество итоговых оценок должно быть положительным"
            );
        }
        this.educationType = educationType;
        this.currentSemester = currentSemester;
        this.totalDiplomaMarks = totalDiplomaMarks;
    }

    /**
     * Устанавливает оценку за квалификационную работу
     * (диплом).
     *
     * @param mark оценка
     */
    public void setQualificationWorkMark(Mark mark) {
        this.qualificationWorkMark = mark;
    }

    /**
     * Добавить дисциплину.
     *
     * @param discipline дисциплина
     */
    public void addDiscipline(Discipline discipline) {
        if (discipline == null) {
            throw new IllegalArgumentException("Дисциплина не может быть null");
        }
        disciplines.add(discipline);
    }

    /**
     * Перейти к следующему семестру.
     *
     * @throws IllegalStateException если обучение уже завершено
     */
    public void nextSemester() {
        if (currentSemester < 8) {
            currentSemester++;
        } else {
            throw new IllegalStateException("Обучение уже завершено");
        }
    }

    /**
     * Получить текущий семестр.
     *
     * @return номер семестра
     */
    public int getCurrentSemester() {
        return currentSemester;
    }

    /**
     * Получить средний балл за все время обучения.
     *
     * @return средний балл
     */
    public double getAllAverageMark() {
        int summa = 0;
        int count = 0;
        for (Discipline discipline : disciplines) {
            for (Attempt attempt : discipline.getAttempts()) {
                ControlType attemptControlType = attempt.getControlType();
                if (attemptControlType == ControlType.EXAM ||
                        attemptControlType == ControlType.DIF_CREDIT) {
                    summa += attempt.getMark().getValue();
                    count++;
                }
            }
        }

        if (count == 0) {
            return 0;
        }

        return (double) summa / count;
    }

    /**
     * Определяет возможность перевода с платной
     * на бюджетную форму обучения.
     *
     * @return true если возможность есть
     */
    public boolean possibilityBudget() {
        if (educationType == EducationType.BUDGET) {
            return false;
        }

        for (Discipline discipline : disciplines) {
            for (Attempt attempt : discipline.getAttempts()) {
                int attemptSem = attempt.getSemester();
                if (attemptSem >= currentSemester - 2
                        && attemptSem < currentSemester) {
                    ControlType attemptControlType = attempt.getControlType();

                    if (attemptControlType == ControlType.CREDIT
                            && !attempt.isCreditPassed()) {
                        return false;
                    }

                    if (attemptControlType == ControlType.EXAM
                            && (attempt.getMark() == Mark.SATISFACTORY
                            || attempt.getMark() == Mark.UNSATISFACTORY)) {
                        return false;
                    }

                    if (attemptControlType == ControlType.DIF_CREDIT
                            && attempt.getMark() == Mark.UNSATISFACTORY) {
                        return false;
                    }
                }
            }
        }

        return true;
    }

    /**
     * Определяет возможность
     * получения красного диплома.
     *
     * @return true если возможность есть
     */
    public boolean possibilityRedDiploma() {
        if (qualificationWorkMark != null
                && qualificationWorkMark != Mark.EXCELLENT) {
            return false;
        }

        for (Discipline discipline : disciplines) {
            Attempt lastAttempt = null;

            for (Attempt attempt : discipline.getAttempts()) {
                if (lastAttempt == null
                        || attempt.getSemester() > lastAttempt.getSemester()) {
                    lastAttempt = attempt;
                }
            }

            if (lastAttempt == null) {
                continue;
            }

            ControlType type = lastAttempt.getControlType();

            if (type == ControlType.CREDIT
                    && !lastAttempt.isCreditPassed()) {
                return false;
            }

            if ((type == ControlType.EXAM
                    || type == ControlType.DIF_CREDIT)
                    && (lastAttempt.getMark() == Mark.SATISFACTORY
                    || lastAttempt.getMark() == Mark.UNSATISFACTORY)) {
                return false;
            }
        }

        int[] marksInfo = getDiplomaMarksInfo();

        int marksCount = marksInfo[0];
        int excellentCount = marksInfo[1];

        if (marksCount > totalDiplomaMarks) {
            throw new IllegalStateException(
                    "Количество оценок, добавленных в зачетку,"
                    + " превышает необходимое итоговое количество оценок"
            );
        }

        int remainingMarks = totalDiplomaMarks - marksCount;
        int requiredExcellent = (int) Math.ceil(totalDiplomaMarks * 0.75);

        return excellentCount + remainingMarks >= requiredExcellent;
    }

    /**
     * Определяет возможность получения
     * повышенной стипендии в текущем семестре.
     *
     * @return true если возможность есть
     */
    public boolean possibilityHighScholarship() {
        if (educationType != EducationType.BUDGET
                || currentSemester == 1) {
            return false;
        }

        for (Discipline discipline : disciplines) {
            for (Attempt attempt : discipline.getAttempts()) {
                int attemptSem = attempt.getSemester();
                if (attemptSem == currentSemester - 1) {
                    ControlType attemptControlType = attempt.getControlType();

                    if (attempt.isRetake()) {
                        return false;
                    }

                    if (attemptControlType == ControlType.CREDIT
                            && !attempt.isCreditPassed()) {
                        return false;
                    }

                    if ((attemptControlType == ControlType.EXAM
                            || attemptControlType == ControlType.DIF_CREDIT)
                            && attempt.getMark() != Mark.EXCELLENT) {
                        return false;
                    }
                }
            }
        }

        return true;
    }

    private int[] getDiplomaMarksInfo() {
        int marksCount = 0;
        int excellentCount = 0;

        for (Discipline discipline : disciplines) {
            for (Attempt attempt : discipline.getAttempts()) {
                ControlType type = attempt.getControlType();

                if (type == ControlType.EXAM
                        || type == ControlType.DIF_CREDIT) {
                    marksCount++;

                    if (attempt.getMark() == Mark.EXCELLENT) {
                        excellentCount++;
                    }
                }
            }
        }

        return new int[]{marksCount, excellentCount};
    }
}