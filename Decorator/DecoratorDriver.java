package Decorator;

public class DecoratorDriver {
    private static String money (double v) {
        return String.format("$%.2f", v);
    }

    public static void main(String[] args){
        MenuItem burger = new Ketchup(new Cheese(new Lettuce((new Burger()))));
        MenuItem fries = new Ketchup(new Onions(new Fries()));
        MenuItem hotdog = new Mustard(new Ketchup(new Hotdog()));

        Order order1 = new Order();
        order1.addItem(burger);
        order1.addItem(fries);
        order1.addItem(hotdog);

        // choose loyalty level
        LoyaltyLevel status1 = LoyaltyLevel.GOLD;
        double subtotal1 = order1.calculateTotal(status1);
        double total1 = order1.calculateTotalWithDiscount(status1);

        System.out.println("Order 1:");
        for (MenuItem item : order1.getItems()) {
            System.out.println(" - " + item.getName() + ": " + money(item.getPrice()));
        }
        System.out.println("Subtotal: " + money(subtotal1));
        System.out.println("Loyalty Status: " + status1 + " (Discount: " + (int)(status1.getsDiscount() * 100) + "% )");
        System.out.println("Total after discount: " + money(total1));
    }
}
