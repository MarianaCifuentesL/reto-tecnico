package co.com.movii.stepDefinitions;

import co.com.movii.tasks.AbrirNavegadorTask;
import co.com.movii.tasks.CerrarModalTask;
import co.com.movii.tasks.SeleccionarPersonaTask;
import co.com.movii.tasks.SeleccionarPromocionesTask;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.questions.WebElementQuestion;

import static co.com.movii.ui.HomePersonasPage.LNK_PROMOCIONES;
import static co.com.movii.ui.PromocionesPage.LOGO;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class CommonStepDefinitions {

    @Given("que el usuario ingresa al sitio web de MOVii")
    public void queElUsuarioIngresaAlSitioWebDeMovii() {

        theActorInTheSpotlight().wasAbleTo(
                AbrirNavegadorTask.abrirNavegador()
        );
    }

    @When("selecciona la opción Persona")
    public void seleccionaLaOpcionPersona() {

        OnStage.theActorInTheSpotlight()
                .attemptsTo(
                        SeleccionarPersonaTask.opcion()
                );
    }

    @And("el usuario cierra el modal de tarifas")
    public void elUsuarioCierraElModalDeTarifas() {

        theActorInTheSpotlight().attemptsTo(
                CerrarModalTask.cerrar()
        );

    }
    @Then("el modal ya no debe visualizarse")
    public void elModalYaNoDebeVisualizarse() {

        theActorInTheSpotlight().should(
                seeThat(WebElementQuestion.the(LNK_PROMOCIONES),
                        WebElementStateMatchers.isVisible())
        );

    }

    @Given("que el usuario se encuentra en la página de promociones")
    public void queElUsuarioSeEncuentraEnLaPaginaDePromociones() {

        theActorInTheSpotlight().wasAbleTo(
                AbrirNavegadorTask.abrirNavegador()
        );

        theActorInTheSpotlight().attemptsTo(
                SeleccionarPersonaTask.opcion(),
                CerrarModalTask.cerrar(),
                SeleccionarPromocionesTask.opcion()
        );

        theActorInTheSpotlight().should(
                seeThat(
                        WebElementQuestion.the(LOGO),
                        WebElementStateMatchers.isVisible()
                )
        );
    }
}

