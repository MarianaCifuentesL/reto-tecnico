package co.com.movii.ui;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.screenplay.targets.Target;

public class HomePage {

    public static final Target BTN_PERSONA =
            Target.the("Botón Persona")
                    .located(By.xpath("//a[@id='enlace-personas']"));

}
