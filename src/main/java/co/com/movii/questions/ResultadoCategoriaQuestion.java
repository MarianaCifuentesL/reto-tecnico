package co.com.movii.questions;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;

import java.util.List;

public class ResultadoCategoriaQuestion implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {

        List<WebElementFacade> cards =
                Target.the("cards promociones")
                        .located(By.cssSelector(".promotion-card"))
                        .resolveAllFor(actor);

        WebElementFacade mensajeVacio =
                Target.the("mensaje sin resultados")
                        .located(By.xpath("//*[contains(text(),'Próximamente') or contains(text(),'Explora otras categorías')]"))
                        .resolveFor(actor);

        boolean hayCards = !cards.isEmpty();
        boolean hayMensaje = mensajeVacio.isVisible();

        return hayCards || hayMensaje;
    }

    public static ResultadoCategoriaQuestion esValido() {
        return new ResultadoCategoriaQuestion();
    }
}