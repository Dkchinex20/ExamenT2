package edu.pe.cibertec.saucedemo.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.playwright.abilities.BrowseTheWebWithPlaywright;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class VerificarSesion implements Task {
    private final String expectedTitle;

    public VerificarSesion(String expectedTitle) {
        this.expectedTitle = expectedTitle;
    }

    public static VerificarSesion conElTitulo(String title) {
        return instrumented(VerificarSesion.class, title);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        Page page = BrowseTheWebWithPlaywright.as(actor).getCurrentPage();

        PlaywrightAssertions.assertThat(page.locator(".title")).isVisible();
        PlaywrightAssertions.assertThat(page.locator(".title")).containsText(expectedTitle);
    }
}