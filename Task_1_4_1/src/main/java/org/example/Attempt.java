package org.example;

/**
 * Попытка сдачи дисциплины.
 */
public class Attempt {
    private final int semester;
    private final ControlType controlType;
    private final Mark mark;
    private final boolean creditResult;
    private final boolean retake;

    /**
     * Конструктор для оценки.
     *
     * @param semester семестер
     * @param controlType тип контроля
     * @param mark оценка
     * @param retake пересдача
     */
    public Attempt(int semester, ControlType controlType,
                   Mark mark, boolean retake) {
        if (semester < 1 || semester > 8) {
            throw new IllegalArgumentException("Некорректный номер семестра");
        }

        if (controlType == ControlType.CREDIT) {
            throw new IllegalArgumentException(
                    "Для обычного зачёта нужно указать результат зачёта"
            );
        }

        if (mark == null) {
            throw new IllegalArgumentException(
                    "Для экзамена и дифференцированного зачёта нужна оценка"
            );
        }
        this.semester = semester;
        this.controlType = controlType;
        this.mark = mark;
        this.creditResult = false;
        this.retake = retake;
    }

    /**
     * Конструктор для зачета.
     *
     * @param semester семестер
     * @param controlType тип контроля
     * @param creditResult результат зачета
     * @param retake пересдача
     */
    public Attempt(int semester, ControlType controlType,
                   boolean creditResult, boolean retake) {
        if (semester < 1 || semester > 8) {
            throw new IllegalArgumentException("Некорректный номер семестра");
        }

        if (controlType != ControlType.CREDIT) {
            throw new IllegalArgumentException(
                    "Результат зачёта можно указать только для обычного зачёта"
            );
        }

        this.semester = semester;
        this.controlType = controlType;
        this.mark = null;
        this.creditResult = creditResult;
        this.retake = retake;
    }

    /**
     * Получить вид контроля.
     *
     * @return вид
     */
    public ControlType getControlType() {
        return controlType;
    }

    /**
     * Получить семестр.
     *
     * @return семестр
     */
    public int getSemester() {
        return semester;
    }

    /**
     * Получить оценку.
     *
     * @return оценка
     */
    public Mark getMark() {
        return mark;
    }

    /**
     * Получить результат зачета.
     *
     * @return результат
     */
    public boolean isCreditPassed() {
        return creditResult;
    }

    /**
     * Была ли пересдача.
     *
     * @return true если да
     */
    public boolean isRetake() {
        return retake;
    }
}