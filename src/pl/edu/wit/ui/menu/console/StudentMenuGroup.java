package pl.edu.wit.ui.menu.console;

import pl.edu.wit.service.StudentFacade;

public class StudentMenuGroup extends MenuGroup {

    public StudentMenuGroup(StudentFacade studentFacade) {
        super("Studenci");
        add(new MenuItem("Wyswietl wszystkich", printAllStudents(studentFacade)));
    }

    private static Runnable printAllStudents(StudentFacade studentService) {
        return () -> studentService.getAllStudents().forEach(System.out::println);
    }
}
