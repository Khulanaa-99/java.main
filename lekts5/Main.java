package lekts5;

public class Main {

    public static void main(String[] args) {

        Rectangle r1 = new Rectangle(5, 4);
        Rectangle r2 = new Rectangle(6, 6);
        Rectangle r3 = new Rectangle(-2, 3);

        System.out.println(" Rectangle 1 ");
        r1.printInfo();

        System.out.println(" Rectangle 2 ");
        r2.printInfo();

        System.out.println(" Rectangle 3 ");
        r3.printInfo();
    }
}
