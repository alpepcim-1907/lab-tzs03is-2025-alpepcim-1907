package pl.edu.wit.service;

import pl.edu.wit.model.Course;
import pl.edu.wit.model.Student;

import java.util.List;
import java.util.Optional;

public class StudentFacade {
    private final StudentService studentService;
    private final CourseService courseService;

    public StudentFacade(StudentService studentService, CourseService courseService) {
        this.studentService = studentService;
        this.courseService = courseService;
    }

    public List<Student> getAllStudents() {
        return studentService.getAll();
    }

    public Optional<Student> findStudentById(int id) {
        return studentService.findById(id);
    }

    public Optional<Course> findCourseByCode(String code) {
        return courseService.findByCode(code);
    }
}
