package lekts4;

public class food {
    private String name;
    private long price;
    private int quantity;

    public food(String name, long price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public long getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void sell(int count) {
        if (count > 0 && count <= quantity) {
            quantity -= count;
            System.out.println("Zahialga amjilttai!");
        } else {
            System.out.println("Hoolnii uldegdel hureltsehgui!");
        }
    }
}