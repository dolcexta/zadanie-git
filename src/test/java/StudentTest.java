import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class StudentTest {

    @Test
    @DisplayName("Тест конструктора и геттера имени")
    void testConstructorAndGetName() {
        Student student = new Student("Ivan");
        assertEquals("Ivan", student.getName());
    }

    @Test
    @DisplayName("Тест сеттера имени")
    void testSetName() {
        Student student = new Student("Ivan");
        student.setName("Petr");
        assertEquals("Petr", student.getName());
    }

    @Test
    @DisplayName("Тест добавления валидных оценок")
    void testAddGradeValid() {
        Student student = new Student("Ivan");
        student.addGrade(2);
        student.addGrade(3);
        student.addGrade(4);
        student.addGrade(5);
        assertEquals(4, student.getGrades().size());
        assertTrue(student.getGrades().contains(2));
        assertTrue(student.getGrades().contains(5));
    }

    @Test
    @DisplayName("Тест добавления невалидных оценок (меньше 2)")
    void testAddGradeInvalidLow() {
        Student student = new Student("Ivan");
        assertThrows(IllegalArgumentException.class, () -> student.addGrade(1));
    }

    @Test
    @DisplayName("Тест добавления невалидных оценок (больше 5)")
    void testAddGradeInvalidHigh() {
        Student student = new Student("Ivan");
        assertThrows(IllegalArgumentException.class, () -> student.addGrade(6));
    }

    @Test
    @DisplayName("Тест инкапсуляции: изменение возвращенного списка не влияет на объект")
    void testGradesEncapsulation() {
        Student student = new Student("Ivan");
        student.addGrade(5);
        List<Integer> grades = student.getGrades();
        grades.add(3);
        grades.remove(0);
        grades.clear();
        assertEquals(1, student.getGrades().size());
        assertEquals(5, student.getGrades().get(0));
    }

    @Test
    @DisplayName("Тест инкапсуляции: каждый вызов getGrades возвращает новый объект")
    void testGradesReturnsNewInstance() {
        Student student = new Student("Ivan");
        List<Integer> grades1 = student.getGrades();
        List<Integer> grades2 = student.getGrades();
        assertNotSame(grades1, grades2);
    }

    @Test
    @DisplayName("Тест toString")
    void testToString() {
        Student student = new Student("Ivan");
        student.addGrade(5);
        String result = student.toString();
        assertTrue(result.contains("name=Ivan"));
        assertTrue(result.contains("marks=[5]"));
    }

    @Test
    @DisplayName("Тест equals: одинаковые объекты")
    void testEqualsSameContent() {
        Student s1 = new Student("Ivan");
        s1.addGrade(5);
        Student s2 = new Student("Ivan");
        s2.addGrade(5);
        assertEquals(s1, s2);
    }

    @Test
    @DisplayName("Тест equals: ссылка на тот же объект")
    void testEqualsSameReference() {
        Student s1 = new Student("Ivan");
        assertEquals(s1, s1);
    }

    @Test
    @DisplayName("Тест equals: null")
    void testEqualsNull() {
        Student s1 = new Student("Ivan");
        assertNotEquals(s1, null);
    }

    @Test
    @DisplayName("Тест equals: другой класс")
    void testEqualsDifferentClass() {
        Student s1 = new Student("Ivan");
        String str = "Ivan";
        assertNotEquals(s1, str);
    }

    @Test
    @DisplayName("Тест equals: разные имена")
    void testEqualsDifferentName() {
        Student s1 = new Student("Ivan");
        Student s2 = new Student("Petr");
        assertNotEquals(s1, s2);
    }

    @Test
    @DisplayName("Тест equals: разные оценки")
    void testEqualsDifferentGrades() {
        Student s1 = new Student("Ivan");
        s1.addGrade(5);
        Student s2 = new Student("Ivan");
        s2.addGrade(4);
        assertNotEquals(s1, s2);
    }

    @Test
    @DisplayName("Тест hashCode: равенство хешей для равных объектов")
    void testHashCodeConsistency() {
        Student s1 = new Student("Ivan");
        s1.addGrade(5);
        Student s2 = new Student("Ivan");
        s2.addGrade(5);
        assertEquals(s1.hashCode(), s2.hashCode());
    }
}
