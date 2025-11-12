package pl.edu.wit;

import pl.edu.wit.service.CourseService;
import pl.edu.wit.service.StudentFacade;
import pl.edu.wit.service.StudentService;
import pl.edu.wit.ui.menu.console.ConsoleMenu;
import pl.edu.wit.ui.menu.console.ModuleMenu;
import pl.edu.wit.ui.menu.console.StudentMenuGroup;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        StudentService studentService = new StudentService();
        CourseService courseService = new CourseService();
        StudentFacade studentFacade = new StudentFacade(studentService, courseService);

        try (Scanner sc = new Scanner(System.in)) {
            ConsoleMenu menu = new ConsoleMenu(sc,
                    new ModuleMenu()
                            .add(new StudentMenuGroup(studentFacade))
            );
            menu.show();
        }
    }
}
