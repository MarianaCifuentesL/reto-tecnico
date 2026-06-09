package co.com.movii.stepDefinitions;

import co.com.movii.questions.SuscripcionExitosaQuestion;
import co.com.movii.tasks.SuscribirseTask;
import co.com.movii.ui.PromocionesPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actions.Click;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class SuscripcionStepDefinicitions {

    @When("ingresa el correo {string}")
    public void ingresaElCorreo(String correo) {

        theActorInTheSpotlight().attemptsTo(
                SuscribirseTask.conCorreo(correo)
        );
    }

    @And("hace clic en suscribirse")
    public void haceClicEnSuscribirse() {

        theActorInTheSpotlight().attemptsTo(
                Click.on(PromocionesPage.BOTON_SUSCRIBIRSE)
        );
    }

    @Then("la suscripción debe realizarse exitosamente")
    public void laSuscripcionDebeRealizarseExitosamente() {

        theActorInTheSpotlight().should(
                seeThat(SuscripcionExitosaQuestion.fueExitosa())
        );
    }
}
