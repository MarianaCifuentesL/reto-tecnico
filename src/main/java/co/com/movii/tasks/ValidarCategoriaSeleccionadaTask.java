package co.com.movii.tasks;

import co.com.movii.ui.PromocionesPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.questions.WebElementQuestion;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class ValidarCategoriaSeleccionadaTask implements Task {

    private final String categoria;

    public ValidarCategoriaSeleccionadaTask(String categoria) {
        this.categoria = categoria;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        theActorInTheSpotlight().should(
                seeThat(
                        WebElementQuestion.the(
                                PromocionesPage.CATEGORIA.of(categoria)
                        ),
                        isVisible()
                )
        );
    }

    public static ValidarCategoriaSeleccionadaTask conNombre(String categoria) {
        return instrumented(
                ValidarCategoriaSeleccionadaTask.class,
                categoria
        );
    }
}
