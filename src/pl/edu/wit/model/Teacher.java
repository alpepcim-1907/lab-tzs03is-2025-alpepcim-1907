package pl.edu.wit.model;

public class Teacher extends Person {

    private final String specialization;

    public Teacher(int id, String name, String specialization) {
        super(id, name);
        this.specialization = specialization;
    }

    public String getSpecialization() {
        return specialization;
    }

    @Override
    public PersonRole getRole() {
        return PersonRole.TEACHER;
    }
}
