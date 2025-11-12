package pl.edu.wit.model;

public enum PersonRole {
    STUDENT("Student"),
    TEACHER("Teacher");

    private final String value;

    PersonRole(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
