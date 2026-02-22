public class Order {

    private int id;
    private double price;

    public Order(int id, double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Order price cannot be negative");
        }
        this.id = id;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public double getPrice() {
        return price;
    }
}