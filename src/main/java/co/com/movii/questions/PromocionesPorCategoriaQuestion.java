package co.com.movii.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;

public class PromocionesPorCategoriaQuestion implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {

        Target emptyState = Target.the("estado vacío")
                .locatedBy("[data-hook='empty-state-container']");

        Target cards = Target.the("promociones")
                .locatedBy("[data-hook='item-action']");

        boolean hayEmptyState = emptyState.resolveFor(actor).isVisible();
        boolean hayPromociones = cards.resolveAllFor(actor).size() > 0;

        return hayEmptyState || hayPromociones;
    }

    public static PromocionesPorCategoriaQuestion esValido() {
        return new PromocionesPorCategoriaQuestion();
    }
}