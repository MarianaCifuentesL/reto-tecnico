package co.com.movii.stepDefinitions;

import co.com.movii.tasks.CerrarModalTask;
import co.com.movii.tasks.SeleccionarPromocionesTask;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.questions.WebElementQuestion;
import static co.com.movii.ui.HomePersonasPage.LNK_PROMOCIONES;
import static co.com.movii.ui.PromocionesPage.LOGO;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class NavegacionStepDefinition {



    @When("el usuario navega hacia la sección Promociones")
    public void navegaHaciaLaSeccionPromociones() {

        theActorInTheSpotlight().attemptsTo(
                SeleccionarPromocionesTask.opcion()
        );

    }

    @Then("la página de promociones debe mostrarse correctamente")
    public void laPaginaDePromocionesDebeMostrarseCorrectamente() {
        theActorInTheSpotlight().should(
                seeThat(WebElementQuestion.the(LOGO),
                        WebElementStateMatchers.isVisible())
        );
    }

}
