package pl.edu.wit.ui.menu.console;

import java.util.Scanner;

public class ConsoleMenu {
    private final MenuGroup rooMenu;
    private final Scanner scanner;

    public ConsoleMenu(Scanner scanner, MenuGroup rooMenu) {
        this.rooMenu = rooMenu;
        this.scanner = scanner;
    }

    public void show() {
        MenuGroup currentMenu = rooMenu;
        while (true) {
            try {
                currentMenu.execute();
                System.out.println("0. Return / Exit");
                System.out.print("Option: ");
                int choice = Integer.parseInt(scanner.nextLine());
                if (choice == 0) {
                    if (currentMenu == rooMenu) break;
                    currentMenu = rooMenu;
                } else if (choice <= currentMenu.getComponents().size()) {
                    MenuComponent selected = currentMenu.getComponents().get(choice - 1);
                    if (selected instanceof MenuGroup selectedGroup) {
                        currentMenu = selectedGroup;
                    } else {
                        selected.execute();
                    }
                }
            } catch (Exception ex) {
                System.out.println("ERROR: " + ex.getMessage());
            }
        }
    }
}
