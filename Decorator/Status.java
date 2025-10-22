package Decorator;

enum LoyaltyLevel {
    NONE (0.00),
    REGULAR (0.05),
    SILVER (0.10),
    GOLD (0.15),
    PLATINUM (0.20);

    private final double discount;
    LoyaltyLevel(double discount) {
        this.discount = discount;
    }
    public double applyDiscount(double price) {
        return price * (1 - discount);
    }
    public double getsDiscount() {
        return discount;
    }
}
