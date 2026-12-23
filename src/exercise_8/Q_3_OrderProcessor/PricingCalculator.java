package exercise_8.Q_3_OrderProcessor;


class PricingCalculator {
    public double calculateTotal(double price, int quantity) {
        if (price <= 0 || quantity <= 0) {
            throw new IllegalArgumentException(
                    "Price and quantity must be positive."
            );
        }
        double total = price * quantity;
        if (total > 100.0) {
            total = total * 0.9;
        }
        return total;
    }
}

