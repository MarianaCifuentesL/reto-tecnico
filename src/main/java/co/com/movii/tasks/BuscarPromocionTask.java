package co.com.movii.tasks;

import co.com.movii.ui.PromocionesPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.*;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.*;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class BuscarPromocionTask implements Task {

    private final String promocion;

    public BuscarPromocionTask(String promocion) {
        this.promocion = promocion;
    }

    public static BuscarPromocionTask conTexto(String promocion) {
        return instrumented(BuscarPromocionTask.class, promocion);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                MoveMouse.to(PromocionesPage.ICONO_BUSQUEDA),
                Click.on(PromocionesPage.ICONO_BUSQUEDA)
        );

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        actor.attemptsTo(
                Enter.theValue(promocion)
                        .into(PromocionesPage.INPUT_BUSQUEDA),

                Hit.the(Keys.ENTER)
                        .into(PromocionesPage.INPUT_BUSQUEDA)

        );
    }
}