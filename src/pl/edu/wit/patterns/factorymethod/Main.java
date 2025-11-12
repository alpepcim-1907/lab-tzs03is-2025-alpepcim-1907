package pl.edu.wit.patterns.factorymethod;


abstract class Course {
    public abstract void start();
}

class OnlineCourse extends Course {
    public void start() {
        System.out.println("Uruchomiono kurs online");
    }
}

class OnsiteCourse extends Course {
    public void start() {
        System.out.println("Rozpoczęto kurs stacjonarny");
    }
}

abstract class CourseFactory {
    public abstract Course createCourse();
}

class OnlineCourseFactory extends CourseFactory {
    public Course createCourse() {
        return new OnlineCourse();
    }
}

public class Main {
    public static void main(String[] args) {
        CourseFactory factory = new OnlineCourseFactory();
        Course course = factory.createCourse();
        course.start();
    }
}
