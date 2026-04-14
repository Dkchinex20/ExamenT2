package edu.pe.cibertec.saucedemo.stepdefinitions;

import edu.pe.cibertec.saucedemo.questions.TheCartBadge;
import edu.pe.cibertec.saucedemo.tasks.AgregarAlCarrito;
import edu.pe.cibertec.saucedemo.tasks.EliminarDelCarrito;
import edu.pe.cibertec.saucedemo.ui.CarritoPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import net.serenitybdd.screenplay.playwright.interactions.Click;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.playwright.questions.Text;
import net.serenitybdd.screenplay.playwright.Target;
import net.serenitybdd.screenplay.playwright.questions.Visibility;


import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.*;

public class CarritoStepDefinitions {

    @And("she adds the product {string} to the cart")
    public void addsProductToCart(String productName) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                AgregarAlCarrito.elProducto(productName)
        );
    }

    @Then("the cart icon should display {string}")
    public void cartIconShouldDisplay(String expectedCount) {
        OnStage.theActorInTheSpotlight().should(
                seeThat(TheCartBadge.value(), equalTo(expectedCount))
        );
    }

    @And("she removes the product {string} from the cart")
    public void removesProductFromCart(String productName) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                EliminarDelCarrito.elProducto(productName)
        );
    }

    @And("the cart should contain {string} and {string}")
    public void cartShouldContain(String p1, String p2) {
        OnStage.theActorInTheSpotlight().should(
                seeThat(Text.ofEach(Target.the("productos en carrito").locatedBy(CarritoPage.INVENTORY_ITEM_NAME)),
                        hasItems(p1, p2))
        );
    }

    @And("the cart should only contain {string}")
    public void cartShouldOnlyContain(String productName) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Click.on(Target.the("icono del carrito").locatedBy(CarritoPage.CART_LINK))
        );

        OnStage.theActorInTheSpotlight().should(
                seeThat("El producto " + productName + " es visible",
                        Visibility.of(Target.the("producto " + productName)
                                .locatedBy("text=" + productName)),
                        is(true))
        );
    }
}