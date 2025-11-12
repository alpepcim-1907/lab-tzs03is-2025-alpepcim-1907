package pl.edu.wit.service;

import pl.edu.wit.model.Course;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class CourseService {
    private final Map<String, Course> courses = new HashMap<>();

    public Optional<Course> findByCode(String code) {
        return Optional.ofNullable(courses.get(code));
    }
}
