package co.com.movii.tasks;

import co.com.movii.ui.PromocionesPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.MoveMouse;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class SuscribirseTask implements Task {

    private final String correo;

    public SuscribirseTask(String correo) {
        this.correo = correo;
    }

    public static SuscribirseTask conCorreo(String correo) {
        return instrumented(SuscribirseTask.class, correo);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                Enter.theValue(correo)
                        .into(PromocionesPage.INPUT_CORREO),

                MoveMouse.to(PromocionesPage.BOTON_SUSCRIBIRSE),

                Click.on(PromocionesPage.BOTON_SUSCRIBIRSE)
        );

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}