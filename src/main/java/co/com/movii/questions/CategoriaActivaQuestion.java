package co.com.movii.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class CategoriaActivaQuestion implements Question<Boolean> {

    private final String categoria;

    public CategoriaActivaQuestion(String categoria) {
        this.categoria = categoria;
    }

    public static CategoriaActivaQuestion es(String categoria) {
        return new CategoriaActivaQuestion(categoria);
    }

    @Override
    public Boolean answeredBy(Actor actor) {

        Target categoriaActiva = Target.the("categoría activa")
                .locatedBy("//a[@data-hook='link' and normalize-space()='{0}' and @aria-current='page']");

        actor.attemptsTo(
                WaitUntil.the(categoriaActiva.of(categoria), isVisible())
                        .forNoMoreThan(5).seconds()
        );

        return categoriaActiva.of(categoria)
                .resolveFor(actor)
                .isVisible();
    }
}