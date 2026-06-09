package co.com.movii.stepDefinitions;

import co.com.movii.questions.ResultadoBusquedaQuestion;
import co.com.movii.tasks.BuscarPromocionTask;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class BusquedaStepDefinitions {

    @When("busca la promoción {string}")
    public void buscaLaPromocion(String promocion) {

        theActorInTheSpotlight().attemptsTo(
                BuscarPromocionTask.conTexto(promocion)
        );
    }

    @Then("deben mostrarse promociones relacionadas con {string}")
    public void validarBusqueda(String promocion) {

        theActorInTheSpotlight().should(
                seeThat(ResultadoBusquedaQuestion.contieneTexto(promocion))
        );
    }
}
