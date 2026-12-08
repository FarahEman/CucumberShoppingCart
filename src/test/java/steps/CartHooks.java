
package steps;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class CartHooks {

    private final CartWorld world;

    public CartHooks(CartWorld world) {
        this.world = world;
    }

    @Before
    public void setUp() {
        world.reset();
    }

    @After
    public void tearDown() {
        world.cart = null;
        world.errorMessage = null;
    }

    @AfterStep
    public void captureFailure(Scenario scenario) {
        if (scenario.isFailed()) {
            scenario.attach(
                "A step failed in scenario: " + scenario.getName(),
                "text/plain",
                "Failure details"
            );
        }
    }
}
