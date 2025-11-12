package pl.edu.wit.ui.menu.console;

public class ModuleMenu extends MenuGroup{
    public  ModuleMenu() {
        super("Moduły");

    }

    public ModuleMenu add(MenuGroup component) {
        super.add(component);
        return this;
    }
}
