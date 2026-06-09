package co.com.movii.questions;

import co.com.movii.ui.PromocionesPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class ListaCompletaPromocionesQuestion implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {

        return PromocionesPage.LISTA_PROMOCIONES
                .resolveAllFor(actor)
                .size() > 0;
    }

    public static ListaCompletaPromocionesQuestion visible() {
        return new ListaCompletaPromocionesQuestion();
    }
}
