package co.com.movii.questions;

import co.com.movii.ui.PromocionesPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class SuscripcionExitosaQuestion implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {

        return PromocionesPage.POPUP_CONFIRMACION
                .resolveFor(actor)
                .isVisible();
    }

    public static SuscripcionExitosaQuestion fueExitosa() {
        return new SuscripcionExitosaQuestion();
    }
}