package co.com.movii.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class AbrirNavegadorTask implements Task {

    @Override
    public <T extends Actor> void performAs(T t) {
        t.attemptsTo(
                Open.url("https://www.movii.com.co/")
        );
    }

    public static AbrirNavegadorTask abrirNavegador() {
        return instrumented(AbrirNavegadorTask.class);
    }
}
