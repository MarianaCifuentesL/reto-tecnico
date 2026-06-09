package co.com.movii.tasks;

import co.com.movii.interactions.ClickOn;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static co.com.movii.ui.HomePersonasPage.*;
import static net.serenitybdd.screenplay.Tasks.instrumented;

public class CerrarModalTask implements Task {

    @Override
    public <T extends Actor> void performAs(T t) {
        t.attemptsTo(

                WaitUntil.the(
                        POPUP_OVERLAY,
                        WebElementStateMatchers.isClickable()
                ).forNoMoreThan(10).seconds(),

                Click.on(POPUP_OVERLAY),

                WaitUntil.the(
                        BTN_CERRAR_MODAL,
                        WebElementStateMatchers.isClickable()
                ).forNoMoreThan(10).seconds(),

                Click.on(BTN_CERRAR_MODAL)
        );
    }

    public static CerrarModalTask cerrar() {
        return instrumented(CerrarModalTask.class);
    }
}
