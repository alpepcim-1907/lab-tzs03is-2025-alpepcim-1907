package pl.edu.wit.ui.menu.console;

public abstract class MenuComponent {
    private final String name;

    protected MenuComponent(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract void execute();

    public abstract void display(int indent);
}
