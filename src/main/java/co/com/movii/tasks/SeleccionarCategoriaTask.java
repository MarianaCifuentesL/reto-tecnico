package co.com.movii.tasks;

import co.com.movii.ui.PromocionesPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.waits.Wait;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class SeleccionarCategoriaTask implements Task {

    private final String categoria;

    public SeleccionarCategoriaTask(String categoria) {
        this.categoria = categoria;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                Scroll.to(PromocionesPage.SECCION_CATEGORIAS),
                Click.on(PromocionesPage.CATEGORIA.of(categoria))
        );

        // esperar render (simple y válido en Serenity)
//        WaitUntil.the(PromocionesPage.PAGE_READY, isVisible())
//                .forNoMoreThan(10).seconds();

        // scroll final SIEMPRE
        if (PromocionesPage.LISTA_PROMOCIONES.resolveAllFor(actor).size() > 0) {
            actor.attemptsTo(
                    Scroll.to(PromocionesPage.LISTA_PROMOCIONES)
            );
        } else {
            actor.attemptsTo(
                    Scroll.to(PromocionesPage.EMPTY_STATE)
            );
        }

    }

    public static SeleccionarCategoriaTask conNombre(String categoria) {
        return instrumented(
                SeleccionarCategoriaTask.class,
                categoria
        );
    }
}
