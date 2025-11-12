package pl.edu.wit.model;

public class Course {
    private final String code;
    private final String title;
    private final Teacher teacher;
    private final int etcs;

    public Course(String code, String title, Teacher teacher, int etcs) {
        this.code = code;
        this.title = title;
        this.teacher = teacher;
        this.etcs = etcs;
    }

    public int getEtcs() {
        return etcs;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public Teacher getTeacher() {
        return teacher;
    }

    @Override
    public String toString() {
        return "Course{" +
                "code='" + code + '\'' +
                ", title='" + title + '\'' +
                ", teacher=" + teacher +
                ", etcs=" + etcs +
                '}';
    }
}
