package pl.edu.wit.ui.menu.console;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MenuGroup extends MenuComponent {

    private final List<MenuComponent> components = new ArrayList<>();

    protected MenuGroup(String name) {
        super(name);
    }

    void add(MenuComponent component) {
        components.add(component);
    }

    public List<MenuComponent> getComponents() {
        return Collections.unmodifiableList(components);
    }

    @Override
    public void execute() {
        System.out.println("\n==" + getName() + " ==");
        for ( int i = 0 ; i < components.size(); i++) {
            System.out.println((i + 1) + ". " + components.get(i).getName());
        }
    }

    @Override
    public void display(int indent) {
        System.out.println(" ".repeat(indent) + "[" + getName() + "]");
        components.forEach( c -> c.display(indent + 2));
    }
}
