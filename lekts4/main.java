package lekts4;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        food food = new food("Burger", 15000, 10);

        System.out.println("=== HOOL HURGELTIIN SYSTEM ===");
        System.out.println("Hool: " + food.getName());
        System.out.println("Une: " + food.getPrice());
        System.out.println("Uldegdel: " + food.getQuantity());

        System.out.print("Heden shirheg zahialah ve? ");
        int count = sc.nextInt();

        if (count > 0 && count <= food.getQuantity()) {
            order order = new order(food, count);
            food.sell(count);

            System.out.println("\n=== ZAHIALGIIN MEDEELEL ===");
            order.showOrder();
        } else {
            System.out.println("Buruu too esvel uldegdel hureltsehgui!");
        }

        sc.close();
    }
}