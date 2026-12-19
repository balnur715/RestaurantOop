package restaurant;

public class RestaurantOrder {
    private String dishName;
    private double unitPrice;
    private int quantity;
    private boolean paid;

    public RestaurantOrder() {
        this("Water", 1.0, 1, false);
    }

    public RestaurantOrder(String dishName, double unitPrice, int quantity, boolean paid) {
        this.setDishName(dishName);
        this.setUnitPrice(unitPrice);
        this.setQuantity(quantity);
        this.setPaid(paid);
    }

    public String getDishName() { return this.dishName; }
    public void setDishName(String dishName) {
        this.dishName = dishName == null || dishName.isBlank() ? "Unnamed dish" : dishName.trim();
    }

    public double getUnitPrice() { return this.unitPrice; }
    public void setUnitPrice(double unitPrice) {
        this.unitPrice = Double.isFinite(unitPrice) && unitPrice > 0 ? unitPrice : 1.0;
    }

    public int getQuantity() { return this.quantity; }
    public void setQuantity(int quantity) {
        this.quantity = quantity > 0 ? quantity : 1;
    }

    public boolean isPaid() { return this.paid; }
    public void setPaid(boolean paid) { this.paid = paid; }

    public double total() {
        return this.unitPrice * this.quantity;
    }

    public boolean addItems(int count) {
        if (this.paid || count <= 0 || count > Integer.MAX_VALUE - this.quantity) {
            return false;
        }
        this.quantity += count;
        return true;
    }

    public boolean pay() {
        if (this.paid) {
            return false;
        }
        this.paid = true;
        return true;
    }
}
