package co.com.movii.tasks;

import co.com.movii.interactions.ClickOn;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import static co.com.movii.ui.HomePage.BTN_PERSONA;
import static co.com.movii.ui.HomePersonasPage.BTN_PROMOCIONES;
import static net.serenitybdd.screenplay.Tasks.instrumented;

public class SeleccionarPromocionesTask implements Task {

    @Override
    public <T extends Actor> void performAs(T t) {
        t.attemptsTo(
                ClickOn.element(BTN_PROMOCIONES)
        );
    }

    public static SeleccionarPromocionesTask opcion() {
        return instrumented(SeleccionarPromocionesTask.class);
    }
}
