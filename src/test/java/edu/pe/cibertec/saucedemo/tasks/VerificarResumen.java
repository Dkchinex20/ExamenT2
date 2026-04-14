package edu.pe.cibertec.saucedemo.tasks;

import edu.pe.cibertec.saucedemo.ui.CheckoutPage;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.playwright.Target;
import net.serenitybdd.screenplay.playwright.interactions.Click;

public class VerificarResumen {
    public static Performable ahora() {
        return Task.where("{0} finaliza la orden",
                Click.on(Target.the("botón finalizar").locatedBy(CheckoutPage.FINISH_BUTTON))
        );
    }
}