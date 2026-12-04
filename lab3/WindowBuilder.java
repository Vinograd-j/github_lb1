package lab3;

class Color {
    int r, g, b;

    public Color(int r, int g, int b) {
        this.r = r;
        this.g = g;
        this.b = b;
    }

    @Override
    public String toString() {
        return "lab3.Color{" +
                "r=" + r +
                ", g=" + g +
                ", b=" + b +
                '}';
    }
}

class Window {

    private final int height;

    private final int width;

    private final boolean scalable;

    private final Color fillColor;

    public Window(Builder builder) {
        this.height = builder.height;
        this.width = builder.width;
        this.scalable = builder.scalable;
        this.fillColor = builder.fillColor;
    }

    @Override
    public String toString() {
        return "lab3.Window{" +
                "height=" + height +
                ", width=" + width +
                ", scalable=" + scalable +
                ", fillColor=" + fillColor.toString() +
                '}';
    }

    public static class Builder {

        private int height;

        private int width;

        private boolean scalable;

        private Color fillColor;

        public Builder height(int height) {
            this.height = height;
            return this;
        }

        public Builder width(int width) {
            this.width = width;
            return this;
        }

        public Builder scalable(boolean scalable) {
            this.scalable = scalable;
            return this;
        }

        public Builder fillColor(Color fillColor) {
            this.fillColor = fillColor;
            return this;
        }

        public Window build() {
            return new Window(this);
        }

    }

}

class BuilderMain {

    public static void main(String[] args) {
        Window window = new Window.Builder().height(600)
                                            .width(800)
                                            .fillColor(new Color(255, 255, 255))
                                            .scalable(false).build();

        System.out.println(window.toString());

        // lab3.Window{height=600, width=800, scalable=false, fillColor=lab3.Color{r=255, g=255, b=255}}
    }

}
