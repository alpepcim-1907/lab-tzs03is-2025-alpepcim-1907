package pl.edu.wit.service;

import pl.edu.wit.model.Enrollment;

import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class EnrollmentService {
    private final Set<Enrollment> enrollments = new HashSet<>();

    public List<Enrollment> getAll() {
        return enrollments.stream()
                .sorted(Comparator.comparing(e -> e.getStudent().getName()))
                .toList();
    }
}
