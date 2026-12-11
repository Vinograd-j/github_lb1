package lab5;

interface Renderer {
    void render(String element);
}

class WindowsRenderer implements Renderer {
    public void render(String element) {
        System.out.println("Windows: " + element);
    }
}

class LinuxRenderer implements Renderer {
    public void render(String element) {
        System.out.println("Linux: " + element);
    }
}

abstract class UIElement {

    protected final Renderer renderer;

    protected UIElement(Renderer renderer) {
        this.renderer = renderer;
    }

    public abstract void draw();
}

class Button extends UIElement {

    public Button(Renderer renderer) {
        super(renderer);
    }

    public void draw() {
        renderer.render("Button");
    }
}

class Window extends UIElement {

    public Window(Renderer renderer) {
        super(renderer);
    }

    public void draw() {
        renderer.render("Window");
    }
}

public class RenderingBridge {

    public static void main(String[] args) {
        UIElement button = new Button(new WindowsRenderer());
        UIElement window = new Window(new LinuxRenderer());

        button.draw();
        window.draw();
    }

}