package org.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class GradeBookTest {

    private GradeBook gradeBook;

    @BeforeEach
    void setUp() {
        gradeBook = new GradeBook(EducationType.BUDGET, 3, 4);
    }

    private Discipline createDiscipline(
            String name, int semester, ControlType type, Mark mark) {
        Discipline discipline = new Discipline(name);
        discipline.addAttempt(
                new Attempt(semester, type, mark, false), semester
        );
        return discipline;
    }

    @Test
    void testAverageMark() {
        gradeBook.addDiscipline(
                createDiscipline("Математика", 1, ControlType.EXAM, Mark.EXCELLENT)
        );
        gradeBook.addDiscipline(
                createDiscipline("Физика", 1, ControlType.EXAM, Mark.GOOD)
        );
        gradeBook.addDiscipline(
                createDiscipline("Информатика", 2, ControlType.DIF_CREDIT, Mark.EXCELLENT)
        );

        assertEquals(4.67, gradeBook.getAllAverageMark(), 0.01);
    }

    @Test
    void testCreditAverageMark() {
        Discipline discipline = new Discipline("История");
        discipline.addAttempt(
                new Attempt(1, ControlType.CREDIT, true, false), 1
        );
        gradeBook.addDiscipline(discipline);

        assertEquals(0, gradeBook.getAllAverageMark());
    }

    @Test
    void testPossibilityBudget() {
        gradeBook = new GradeBook(EducationType.PAID, 3, 4);

        gradeBook.addDiscipline(
                createDiscipline("Математика", 1, ControlType.EXAM, Mark.GOOD)
        );
        gradeBook.addDiscipline(
                createDiscipline("Физика", 2, ControlType.EXAM, Mark.EXCELLENT)
        );

        assertTrue(gradeBook.possibilityBudget());
    }

    @Test
    void testNotPossibilityBudget() {
        gradeBook = new GradeBook(EducationType.PAID, 3, 4);

        gradeBook.addDiscipline(
                createDiscipline("Математика", 2, ControlType.EXAM, Mark.SATISFACTORY)
        );

        assertFalse(gradeBook.possibilityBudget());
    }

    @Test
    void testBudgetStudent() {
        assertFalse(gradeBook.possibilityBudget());
    }

    @Test
    void testPossibilityRedDiplomaW() {
        gradeBook.addDiscipline(
                createDiscipline("Математика", 1, ControlType.EXAM, Mark.EXCELLENT)
        );
        gradeBook.addDiscipline(
                createDiscipline("Физика", 1, ControlType.EXAM, Mark.EXCELLENT)
        );
        gradeBook.addDiscipline(
                createDiscipline("Информатика", 2, ControlType.DIF_CREDIT, Mark.EXCELLENT)
        );

        assertTrue(gradeBook.possibilityRedDiploma());
    }

    @Test
    void testRedDiplomaWithSatisfactoryMark() {
        gradeBook.addDiscipline(
                createDiscipline("Математика", 1, ControlType.EXAM, Mark.SATISFACTORY)
        );

        assertFalse(gradeBook.possibilityRedDiploma());
    }

    @Test
    void testRedDiplomaEmptyAndNonExcellentQualificationWork() {
        assertTrue(gradeBook.possibilityRedDiploma());
        gradeBook.setQualificationWorkMark(Mark.GOOD);
        assertFalse(gradeBook.possibilityRedDiploma());
    }

    @Test
    void testRetakeDoesNotPreventRedDiploma() {
        Discipline discipline = new Discipline("Математика");

        discipline.addAttempt(
                new Attempt(1, ControlType.EXAM, Mark.EXCELLENT, true), 1
        );
        gradeBook.addDiscipline(discipline);

        assertTrue(gradeBook.possibilityRedDiploma());
    }

    @Test
    void testPossibilityHighScholarship() {
        gradeBook.addDiscipline(
                createDiscipline("Математика", 2, ControlType.EXAM, Mark.EXCELLENT)
        );
        gradeBook.addDiscipline(
                createDiscipline("Физика", 2, ControlType.DIF_CREDIT, Mark.EXCELLENT)
        );

        assertTrue(gradeBook.possibilityHighScholarship());
    }

    @Test
    void testHighScholarshipWithGoodMark() {
        gradeBook.addDiscipline(
                createDiscipline("Математика", 2, ControlType.EXAM, Mark.GOOD)
        );

        assertFalse(gradeBook.possibilityHighScholarship());
    }

    @Test
    void testHighScholarshipWithRetake() {
        Discipline discipline = new Discipline("Математика");
        discipline.addAttempt(
                new Attempt(2, ControlType.EXAM, Mark.EXCELLENT, true), 3
        );
        gradeBook.addDiscipline(discipline);

        assertFalse(gradeBook.possibilityHighScholarship());
    }

    @Test
    void testPaidStudentHighScholarship() {
        gradeBook = new GradeBook(EducationType.PAID, 3, 4);

        assertFalse(gradeBook.possibilityHighScholarship());
    }
}