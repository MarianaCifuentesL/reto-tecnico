package co.com.movii.tasks;

import co.com.movii.interactions.ClickOn;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import static co.com.movii.ui.HomePage.BTN_PERSONA;
import static net.serenitybdd.screenplay.Tasks.instrumented;

public class SeleccionarPersonaTask implements Task {

    @Override
    public <T extends Actor> void performAs(T t) {
        t.attemptsTo(
                ClickOn.element(BTN_PERSONA)
        );
    }

    public static SeleccionarPersonaTask opcion() {
        return instrumented(SeleccionarPersonaTask.class);
    }
}
