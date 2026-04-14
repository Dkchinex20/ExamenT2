package edu.pe.cibertec.saucedemo.tasks;

import edu.pe.cibertec.saucedemo.ui.CheckoutPage;
import edu.pe.cibertec.saucedemo.ui.CarritoPage;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.playwright.Target;
import net.serenitybdd.screenplay.playwright.interactions.Click;
import net.serenitybdd.screenplay.playwright.interactions.Enter;

public class CompletarCheckout {
    public static Performable conDatos(String firstName, String lastName, String postalCode) {
        return Task.where("{0} completa la información de checkout",
                Click.on(Target.the("carrito").locatedBy(CarritoPage.CART_LINK)),
                Click.on(Target.the("botón checkout").locatedBy(CheckoutPage.CHECKOUT_BUTTON)),
                Enter.theValue(firstName).into(Target.the("nombre").locatedBy(CheckoutPage.FIRST_NAME_FIELD)),
                Enter.theValue(lastName).into(Target.the("apellido").locatedBy(CheckoutPage.LAST_NAME_FIELD)),
                Enter.theValue(postalCode).into(Target.the("código postal").locatedBy(CheckoutPage.POSTAL_CODE_FIELD)),
                Click.on(Target.the("botón continuar").locatedBy(CheckoutPage.CONTINUE_BUTTON))
        );
    }
}