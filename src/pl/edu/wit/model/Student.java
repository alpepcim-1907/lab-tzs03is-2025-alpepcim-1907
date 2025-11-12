package pl.edu.wit.model;

import static pl.edu.wit.model.PersonRole.STUDENT;

public class Student extends Person implements Comparable<Student> {
    private double averageGrade;

    public Student(int id, String name) {
        super(id, name);
    }

    @Override
    public PersonRole getRole() {
        return STUDENT;
    }

    public double getAverageGrade() {
        return averageGrade;
    }

    public void setAverageGrade(double averageGrade) {
        this.averageGrade = averageGrade;
    }

    @Override
    public int compareTo(Student other) {
        return this.getName().compareToIgnoreCase(other.getName());
    }
}
