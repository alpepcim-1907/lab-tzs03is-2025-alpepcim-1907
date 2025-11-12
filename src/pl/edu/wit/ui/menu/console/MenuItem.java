package pl.edu.wit.ui.menu.console;

public class MenuItem extends MenuComponent {
    private final Runnable action;

    public MenuItem(String name, Runnable action) {
        super(name);
        this.action = action;
    }

    @Override
    public void execute() {
        action.run();
    }

    @Override
    public void display(int indent) {
        System.out.println(" ".repeat(indent) + "-" + getName());
    }
}
