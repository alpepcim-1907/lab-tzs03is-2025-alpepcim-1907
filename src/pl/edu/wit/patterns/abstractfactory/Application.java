package pl.edu.wit.patterns.abstractfactory;


interface Button {
    void render();
}

interface Checkbox {
    void render();
}

// Windows
class WindowsButton implements Button {
    public void render() {
        System.out.println("Renderuję przycisk Windows");
    }
}

class WindowsCheckbox implements Checkbox {
    public void render() {
        System.out.println("Renderuję checkbox Windows");
    }
}

// Mac
class MacButton implements Button {
    public void render() {
        System.out.println("Renderuję przycisk Mac");
    }
}

class MacCheckbox implements Checkbox {
    public void render() {
        System.out.println("Renderuję checkbox Mac");
    }
}

// Abstrakcyjna fabryka
interface GUIFactory {
    Button createButton();
    Checkbox createCheckbox();
}

class WindowsFactory implements GUIFactory {
    public Button createButton() { return new WindowsButton(); }
    public Checkbox createCheckbox() { return new WindowsCheckbox(); }
}

class MacFactory implements GUIFactory {
    public Button createButton() { return new MacButton(); }
    public Checkbox createCheckbox() { return new MacCheckbox(); }
}

public class Application {
    private Button button;
    private Checkbox checkbox;

    public Application(GUIFactory factory) {
        button = factory.createButton();
        checkbox = factory.createCheckbox();
    }

    public void render() {
        button.render();
        checkbox.render();
    }

    public static void main(String[] args) {
        GUIFactory factory = new WindowsFactory(); // lub MacFactory()
        Application app = new Application(factory);
        app.render();
    }
}
