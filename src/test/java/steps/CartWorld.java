
package steps;

import shop.Cart;

public class CartWorld {
    public Cart cart;
    public String errorMessage;

    public CartWorld() {
        reset();
    }

    public void reset() {
        cart = new Cart();
        errorMessage = null;
    }
}
