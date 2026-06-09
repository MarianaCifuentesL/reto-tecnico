package co.com.movii.stepDefinitions;

import co.com.movii.questions.CategoriaActivaQuestion;
import co.com.movii.questions.ListaCompletaPromocionesQuestion;
import co.com.movii.questions.PromocionesPorCategoriaQuestion;
import co.com.movii.questions.ResultadoCategoriaQuestion;
import co.com.movii.tasks.AbrirNavegadorTask;
import co.com.movii.tasks.SeleccionarCategoriaTask;
import co.com.movii.tasks.ValidarCategoriaSeleccionadaTask;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.questions.WebElementQuestion;
import net.serenitybdd.screenplay.targets.Target;

import static co.com.movii.ui.PromocionesPage.LOGO;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class CategoriasStepDefinitions {



    @When("selecciona la categoría {string}")
    public void seleccionaLaCategoria(String categoria) {

        theActorInTheSpotlight().attemptsTo(
                SeleccionarCategoriaTask.conNombre(categoria)
        );
    }

    @Then("deben mostrarse promociones correspondientes a {string}")
    public void debenMostrarsePromocionesCorrespondientes(String categoria) {

        theActorInTheSpotlight().should(
                seeThat(CategoriaActivaQuestion.es(categoria)),
                seeThat(PromocionesPorCategoriaQuestion.esValido())
        );
    }

    @Then("deben visualizarse nuevamente todas las promociones")
    public void debenVisualizarseNuevamenteTodasLasPromociones() {

        theActorInTheSpotlight().should(
                seeThat(ListaCompletaPromocionesQuestion.visible())
        );
    }


}
