package co.com.movii.questions;

import co.com.movii.ui.PromocionesPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class CorreoInvalidoQuestion implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {
        return PromocionesPage.MENSAJE_VALIDACION
                .resolveFor(actor)
                .isPresent();
    }

    public static CorreoInvalidoQuestion esInvalido() {
        return new CorreoInvalidoQuestion();
    }
}