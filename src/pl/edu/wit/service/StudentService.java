package pl.edu.wit.service;

import pl.edu.wit.model.Student;

import java.util.*;

public class StudentService {

    private final List<Student> students = new ArrayList<>();

    public List<Student> getAll() {
        return Collections.unmodifiableList(students);
    }

    public Optional<Student> findById(int id) {
        return students.stream()
                .filter(student -> student.getId() == id)
                .findFirst();
    }

    public void sortByName() {
        students.sort(Comparator.naturalOrder());
    }

    public void sortByAverage() {
        students.sort(Comparator.comparingDouble(Student::getAverageGrade).reversed());
    }
}
