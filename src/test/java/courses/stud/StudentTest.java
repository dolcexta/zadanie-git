package courses.stud;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StudentTest {

    // Заглушка: возвращает true только для оценок 2–5
    private static class StubGradeValidator implements GradeValidationService {
        @Override
        public boolean isValid(int grade) {
            return grade >= 2 && grade <= 5;
        }
    }

    @Test
    public void testAddValidGrade() {
        Student student = new Student("Иван", new StubGradeValidator());
        student.addGrade(5);
        assertEquals(1, student.getGrades().size());
        assertTrue(student.getGrades().contains(5));
    }

    @Test
    public void testAddInvalidGradeThrowsException() {
        Student student = new Student("Мария", new StubGradeValidator());
        assertThrows(IllegalArgumentException.class, () -> {
            student.addGrade(1); // недопустимая оценка
        });
        assertEquals(0, student.getGrades().size()); // список остался пустым
    }

    @Test
    public void testMultipleValidGrades() {
        Student student = new Student("Петр", new StubGradeValidator());
        student.addGrade(3);
        student.addGrade(4);
        student.addGrade(5);
        assertEquals(3, student.getGrades().size());
    }
}
