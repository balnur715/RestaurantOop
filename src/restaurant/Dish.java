package restaurant;

public class Dish {
    private String name;
    private double price;
    private int portions;
    private static int createdCount;

    public Dish() {
        this("Unnamed dish", 1.0, 0);
    }

    public Dish(String name, double price, int portions) {
        this.setName(name);
        this.setPrice(price);
        this.setPortions(portions);
        createdCount++;
    }

    public String getName() { return this.name; }
    public void setName(String name) {
        this.name = name == null || name.isBlank() ? "Unnamed dish" : name.trim();
    }

    public double getPrice() { return this.price; }
    public void setPrice(double price) {
        this.price = Double.isFinite(price) && price > 0 ? price : 1.0;
    }

    public int getPortions() { return this.portions; }
    public void setPortions(int portions) {
        this.portions = Math.max(0, portions);
    }

    public double priceFor(int quantity) {
        return quantity > 0 ? this.price * quantity : 0;
    }

    public boolean prepare(int quantity) {
        if (quantity <= 0 || quantity > this.portions) {
            return false;
        }
        this.portions -= quantity;
        return true;
    }

    public static int getCreatedCount() { return createdCount; }
}
