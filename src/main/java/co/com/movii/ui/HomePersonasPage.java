package co.com.movii.ui;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.screenplay.targets.Target;

public class HomePersonasPage {

    public static final Target BTN_CERRAR_MODAL =
            Target.the("Botón cerrar modal")
                    .located(By.xpath("//span[@onClick='cerrarPopup()']"));

    public static final Target LNK_PROMOCIONES =
            Target.the("enlace promociones")
                    .located(By.xpath("//a[contains(text(),'PROMOCIONES')]"));

    public static final Target POPUP_OVERLAY =
            Target.the("overlay del popup")
                    .located(By.id("popup-close"));

    public static final Target BTN_PROMOCIONES =
            Target.the("opción promociones")
                    .located(By.xpath("//a[contains(@href,'beneficios.movii.com.co') and text()='PROMOCIONES']"));
}
