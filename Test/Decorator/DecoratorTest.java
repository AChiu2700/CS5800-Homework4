package Decorator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DecoratorTest {


    @Test
    void testBurgerBasePrice() {
        MenuItem burger = new Burger();
        assertEquals("Burger", burger.getName());
        assertEquals(5.0, burger.getPrice(), 0.001);
    }

    @Test
    void testOrderTotalWithoutDiscount() {
        Order order = new Order();
        order.addItem(new Burger());
        order.addItem(new Fries());
        double total = order.calculateTotal(LoyaltyLevel.NONE);
        assertEquals(7.5, total, 0.001);
    }

    @Test
    void testApplyRegularDiscount() {
        double price = 10.0;
        double discounted = LoyaltyLevel.REGULAR.applyDiscount(price);
        assertEquals(9.5, discounted, 0.001);
    }

    @Test
    void testOrderTotalWithGoldDiscount() {
        Order order = new Order();
        order.addItem(new Ketchup(new Burger()));  
        order.addItem(new Lettuce(new Fries()));   
        double subtotal = order.calculateTotal(LoyaltyLevel.GOLD); 
        double expected = LoyaltyLevel.GOLD.applyDiscount(subtotal); 
        assertEquals(expected, order.calculateTotalWithDiscount(LoyaltyLevel.GOLD), 0.001);
    }
}