public class Product {
    private int id;
    private String name;
    private double price;
    private String description;

    public Product(int id, String name, double price, String description) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return String.format("ID: %d | %-25s | $%-8.2f | %s", 
            id, name, price, description);
    }

    public String toDetailedString() {
        return String.format("Product ID: %d\nName: %s\nPrice: $%.2f\nDescription: %s", 
            id, name, price, description);
    }
}
