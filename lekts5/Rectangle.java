package lekts5;

public class Rectangle {

    private double width;
    private double height;

    public Rectangle(double width, double height) {

        if (width <= 0) {
            System.out.println("Urgun buruu baina. 1.0 bolgov.");
            this.width = 1.0;
        } else {
            this.width = width;
        }

        if (height <= 0) {
            System.out.println("Undur buruu baina. 1.0 bolgov.");
            this.height = 1.0;
        } else {
            this.height = height;
        }
    }

    public double area() {
        return width * height;
    }

    public double perimeter() {
        return 2 * (width + height);
    }

    public boolean isSquare() {
        return width == height;
    }

    public void printInfo() {
        System.out.println("Urgun: " + width);
        System.out.println("Undur: " + height);
        System.out.println("Talbai: " + area());
        System.out.println("Perimetr: " + perimeter());
        System.out.println("Kvadrat esehi: " + isSquare());
    }
}
