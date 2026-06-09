package co.com.movii.questions;

import co.com.movii.ui.PromocionesPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class ValidacionCorreoQuestion implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {

        return PromocionesPage.MENSAJE_VALIDACION
                .resolveFor(actor)
                .isVisible();
    }

    public static ValidacionCorreoQuestion seVisualiza() {
        return new ValidacionCorreoQuestion();
    }
}