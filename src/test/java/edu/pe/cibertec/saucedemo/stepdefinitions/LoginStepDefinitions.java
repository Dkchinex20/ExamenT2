package edu.pe.cibertec.saucedemo.stepdefinitions;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import edu.pe.cibertec.saucedemo.questions.TheErrorMessage;
import edu.pe.cibertec.saucedemo.questions.ThePageTitle;
import edu.pe.cibertec.saucedemo.tasks.LoginAs;
import edu.pe.cibertec.saucedemo.tasks.OpenTheLoginPage;
import edu.pe.cibertec.saucedemo.tasks.VerificarSesion;
import edu.pe.cibertec.saucedemo.ui.CarritoPage;
import edu.pe.cibertec.saucedemo.ui.InventoryPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.playwright.abilities.BrowseTheWebWithPlaywright;
import net.serenitybdd.screenplay.playwright.interactions.Click;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.*;


public class LoginStepDefinitions {

    @Given("{word} is on the SauceDemo login page")
    public void openLoginPage(String actorName) {
        Actor actor = OnStage.theActorCalled(actorName);
        actor.whoCan(BrowseTheWebWithPlaywright.usingTheDefaultConfiguration());
        actor.attemptsTo(OpenTheLoginPage.page());
    }

    @When("she logs in with username {string} and password {string}")
    public void loginWith(String username, String password) {

        long start = System.currentTimeMillis();

        OnStage.theActorInTheSpotlight().attemptsTo(
                LoginAs.user(username).withPassword(password)
        );


        long duration = System.currentTimeMillis() - start;
        OnStage.theActorInTheSpotlight().remember("LAST_ACTION_DURATION", duration);
    }

    @Then("she should be redirect to the inventory page")
    public void shouldBeRedirectedToInventoryPage() {
        OnStage.theActorInTheSpotlight().should(
                seeThat(ThePageTitle.displayed(), equalTo("Products"))
        );
    }

    @Then("she should see the page title {string}")
    public void shouldSeeThePageTitle(String pageTitle) {
        OnStage.theActorInTheSpotlight().should(
                seeThat(ThePageTitle.displayed(), equalTo(pageTitle))
        );
    }

    @Then("she should see the error message {string}")
    public void shouldSeeTheErrorMessage(String errorMessage) {
        OnStage.theActorInTheSpotlight().should(
                seeThat(TheErrorMessage.displayed(), equalTo(errorMessage))
        );
    }

    @Then("she should remain on the login page")
    public void shouldRemainOnTheLoginPage() {
    }


    @And("the page load time should be greater than {int} milliseconds")
    public void verifyPageLoadTime(int expectedTime) {
        Long duration = OnStage.theActorInTheSpotlight().recall("LAST_ACTION_DURATION");
        org.junit.jupiter.api.Assertions.assertTrue(
                (duration != null ? duration : 0L) >= expectedTime,
                "El tiempo de carga fue menor al esperado"
        );
    }

    @And("she navigates to the cart page")
    public void navigateToCart() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Click.on(".shopping_cart_link")
        );
    }

    @And("she navigates back to the inventory page")
    public void navigateBackToInventory() {
        BrowseTheWebWithPlaywright.as(OnStage.theActorInTheSpotlight()).getCurrentPage().goBack();
    }

    @Then("she should still be logged in")
    public void verifyStillLoggedIn() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                VerificarSesion.conElTitulo("Products")
        );
    }
}