
package shop;

import java.util.HashMap;
import java.util.Map;

public class Cart {
    private final Map<String, Integer> items = new HashMap<>();
    private final Map<String, Double> prices = Map.of(
        "Pen", 2.0,
        "Notebook", 5.0,
        "Backpack", 40.0,
        "Headphones", 60.0
    );

    private String discountCode = "";

    public void addItem(String name, int quantity) {
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1");
        }
        if (!prices.containsKey(name)) {
            throw new IllegalArgumentException("Invalid product");
        }
        int newQuantity = items.getOrDefault(name, 0) + quantity;
        if (newQuantity > 10) {
            throw new IllegalArgumentException("Maximum quantity is 10");
        }
        items.put(name, newQuantity);
    }

    public void removeItem(String name) {
        if (!items.containsKey(name)) {
            throw new IllegalArgumentException("Item not found");
        }
        items.remove(name);
    }

    public int getQuantity(String name) {
        return items.getOrDefault(name, 0);
    }

    public double getSubtotal() {
        double subtotal = 0;
        for (String name : items.keySet()) {
            subtotal += prices.get(name) * items.get(name);
        }
        return subtotal;
    }

    public void applyDiscount(String code) {
        if (!code.equals("SAVE10") && !code.equals("SAVE20")) {
            throw new IllegalArgumentException("Invalid code");
        }
        if (code.equals("SAVE20") && getSubtotal() < 100) {
            throw new IllegalArgumentException("SAVE20 requires subtotal of at least $100");
        }
        discountCode = code;
    }

    public double getDiscountedSubtotal() {
        double subtotal = getSubtotal();
        if (discountCode.equals("SAVE10")) return subtotal * 0.90;
        if (discountCode.equals("SAVE20")) return subtotal * 0.80;
        return subtotal;
    }

    public double getShipping() {
    	if (items.isEmpty()) return 0;
    	return getDiscountedSubtotal() >= 50 ? 0 : 5;
	}

    public double getTotal() {
        return getDiscountedSubtotal() + getShipping();
    }
}
