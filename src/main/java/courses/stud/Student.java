package courses.stud;

import lombok.*;

import java.util.*;

@ToString
@EqualsAndHashCode
public class Student {
    @Getter @Setter
    private String name;
    private List<Integer> grades = new ArrayList<>();
    private final GradeValidationService gradeValidator;

    // Конструктор с внедрением зависимости
    public Student(String name, GradeValidationService gradeValidator) {
        this.name = name;
        this.gradeValidator = gradeValidator;
    }

    public List<Integer> getGrades() {
        return new ArrayList<>(grades);
    }

    public void addGrade(int grade) {
        if (!gradeValidator.isValid(grade)) {
            throw new IllegalArgumentException(grade + " is wrong grade");
        }
        grades.add(grade);
    }

}
