
package steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.ParameterType;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.junit.jupiter.api.Assertions;

import java.util.List;
import java.util.Map;

public class CartSteps {

    private final CartWorld world;

    public CartSteps(CartWorld world) {
        this.world = world;
    }

    @ParameterType("Pen|Notebook|Backpack|Headphones")
    public String productName(String name) {
        return name;
    }

    @Given("the shopping cart is empty")
    public void the_shopping_cart_is_empty() {
        Assertions.assertNotNull(world.cart);
        Assertions.assertEquals(0, world.cart.getTotal(), 0.001);
    }

    @When("I add {int} {string} to the cart")
    public void i_add_to_the_cart(Integer quantity, String product) {
        world.cart.addItem(product, quantity);
    }

    @Then("the cart should contain {int} {string}")
    public void the_cart_should_contain(Integer quantity, String product) {
        Assertions.assertEquals(quantity, world.cart.getQuantity(product));
    }

    @When("I remove {string} from the cart")
    public void i_remove_from_the_cart(String product) {
        world.cart.removeItem(product);
    }

    @Then("the cart total should be {double}")
    public void the_cart_total_should_be(double expected) {
        Assertions.assertEquals(expected, world.cart.getTotal(), 0.001);
    }

    @Then("the cart subtotal should be {double}")
    public void the_cart_subtotal_should_be(double expected) {
        Assertions.assertEquals(expected, world.cart.getSubtotal(), 0.001);
    }

    @Then("the shipping cost should be {double}")
    public void the_shipping_cost_should_be(double expected) {
        Assertions.assertEquals(expected, world.cart.getShipping(), 0.001);
    }

    @When("I try to add {int} {string} to the cart")
    public void i_try_to_add_to_the_cart(Integer quantity, String product) {
        try {
            world.cart.addItem(product, quantity);
        } catch (IllegalArgumentException e) {
            world.errorMessage = e.getMessage();
        }
    }

    @When("I try to remove {string} from the cart")
    public void i_try_to_remove_from_the_cart(String product) {
        try {
            world.cart.removeItem(product);
        } catch (IllegalArgumentException e) {
            world.errorMessage = e.getMessage();
        }
    }

    @Then("the error message should be {string}")
    public void the_error_message_should_be(String expected) {
        Assertions.assertEquals(expected, world.errorMessage);
    }

    @When("I add {int} {productName} to cart")
    public void i_add_custom_product_to_cart(Integer quantity, String product) {
        world.cart.addItem(product, quantity);
    }

    @Then("cart contains {int} {productName}")
    public void cart_contains_custom_product(Integer quantity, String product) {
        Assertions.assertEquals(quantity, world.cart.getQuantity(product));
    }

    @Given("I add these products:")
    public void i_add_these_products(DataTable dataTable) {
        List<Map<String, String>> rows =
            dataTable.asMaps(String.class, String.class);

        for (Map<String, String> row : rows) {
            String product = row.get("Product");
            String quantityText = row.get("Quantity");

            if (product != null && !product.isBlank()
                    && quantityText != null && !quantityText.isBlank()
                    && !quantityText.equals("0")) {
                world.cart.addItem(product, Integer.parseInt(quantityText));
            }
        }
    }

    @When("I apply coupon {string}")
    public void i_apply_coupon(String code) {
        if (!code.equals("NONE")) {
            try {
                world.cart.applyDiscount(code);
            } catch (IllegalArgumentException e) {
                world.errorMessage = e.getMessage();
            }
        }
    }

    @Then("the discounted subtotal should be {double}")
    public void the_discounted_subtotal_should_be(double expected) {
        Assertions.assertEquals(
            expected, world.cart.getDiscountedSubtotal(), 0.001
        );
    }

    @Then("the coupon error should be {string}")
    public void the_coupon_error_should_be(String expected) {
        if (expected.equals("NONE")) {
            Assertions.assertNull(world.errorMessage);
        } else {
            Assertions.assertEquals(expected, world.errorMessage);
        }
    }
}
