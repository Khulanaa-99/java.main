package lekts4;

public class order {
    private food food;
    private int count;

    public order(food food, int count) {
        this.food = food;
        this.count = count;
    }

    public long getTotal() {
        return food.getPrice() * count;
    }

    public void showOrder() {
        System.out.println("Hool: " + food.getName());
        System.out.println("Too shirheg: " + count);
        System.out.println("Niit une: " + getTotal() + " tugrug");
    }
}
