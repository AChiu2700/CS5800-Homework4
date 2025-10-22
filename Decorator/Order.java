package Decorator;
import java.util.*;

public class Order {
    private final List<MenuItem> items = new ArrayList<>();
    
    public void addItem(MenuItem item) {
        items.add(item);
    }

    public double calculateTotal(LoyaltyLevel level) {
        double total = 0.0;
        for (MenuItem item : items) {
            total += item.getPrice();
        }
        return total;
    }

    public double calculateTotalWithDiscount(LoyaltyLevel level) {
        double total = calculateTotal(level);
        return level.applyDiscount(total);
    }

    public List<MenuItem> getItems() {
        return items;
    }
}
