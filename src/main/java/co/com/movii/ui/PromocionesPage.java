package co.com.movii.ui;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.screenplay.targets.Target;

public class PromocionesPage {

    public static final Target LOGO =
            Target.the("overlay del popup")
                    .located(By.id("bgMedia_comp-jks691z91"));


    public static final Target ESTADO_VACIO =
            Target.the("estado sin promociones")
                    .located(By.cssSelector("[data-hook='empty-state-container']"));

//    public static final Target CATEGORIA =
//            Target.the("categoria de promociones")
//                    .locatedBy("//button[contains(.,'{0}')]");

    public static final Target SECCION_CATEGORIAS =
            Target.the("sección de categorías")
                    .located(By.cssSelector(".blog-navigation-container-color"));

    public static final Target LISTA_PROMOCIONES =
            Target.the("lista de promociones")
                    .located(By.id("pro-gallery-margin-container-pro-blog"));


    public static final Target CATEGORIA =
            Target.the("categoría {0}")
                    .locatedBy("//a[@data-hook='link' and normalize-space()='{0}']");

    // PromocionesPage.java

//    public static final Target ICONO_BUSQUEDA =
//            Target.the("botón de búsqueda")
//                    .locatedBy("//div[@role='button' and @aria-label='Buscar']");

    // Localizador más simple y robusto, solo lo que identifica unívocamente al input
//    public static final Target INPUT_BUSQUEDA =
//            Target.the("input de búsqueda")
//                    .locatedBy("//input[contains(@class,'search-input__input')]");
    public static final Target RESULTADOS =
            Target.the("resultados de búsqueda")
                    .located(By.cssSelector("[data-hook='item-container']"));

    public static final Target EMPTY_STATE =
            Target.the("sin resultados")
                    .located(By.cssSelector("[data-hook='empty-state-container']"));

    public static final Target SEARCH_ACTIVE =
            Target.the("buscador activo")
                    .located(By.cssSelector("div.search-input.ON6A2O"));

    // PromocionesPage.java

    // Apuntar directamente al SVG path para evitar ambigüedad
    public static final Target ICONO_BUSQUEDA =
            Target.the("botón de búsqueda")
                    .locatedBy("//div[@data-hook='search-input']//div[@class='kD1Yyw search-input']//div[@role='button' and @aria-label='Buscar']");

    public static final Target CONTENEDOR_BUSQUEDA_ACTIVO =
            Target.the("contenedor de búsqueda activo")
                    .locatedBy("//div[@data-hook='search-input']//div[contains(@class,'ON6A2O')]");

    public static final Target INPUT_BUSQUEDA =
            Target.the("input de búsqueda")
                    .locatedBy("//div[@data-hook='search-input']//input[contains(@class,'search-input__input')]");


    public static final Target TITULOS_RESULTADOS =
            Target.the("titulos de resultados")
                    .locatedBy("//h2[@class='UbhFJ7 TkrDaM blog-text-color post-title blog-hover-container-element-color']");


    public static final Target LINK_RESULTADOS =
            Target.the("links de resultados")
                    .locatedBy("//a[contains(@href,'/post/')]");

    public static final Target RESULTADOS_BUSQUEDA =
            Target.the("resultados de búsqueda")
                    .locatedBy("//h2[@data-hook='post-title']");



//    ----------------------------------------------------------------

    public static final Target INPUT_CORREO =
            Target.the("campo de correo")
                    .locatedBy("//input[@type='email' and @name='email']");

    public static final Target BOTON_SUSCRIBIRSE =
            Target.the("botón suscribirse")
                    .locatedBy("//button[@aria-label='Suscribirme']");

    public static final Target MENSAJE_EXITO =
            Target.the("mensaje de suscripción exitosa")
                    .locatedBy("//span[contains(.,'¡Suscripción confirmada!')]");

    public static final Target MENSAJE_VALIDACION =
            Target.the("mensaje de validación")
                    .locatedBy("//input[@type='email' and @aria-invalid='true']");


    public static final Target POPUP_CONFIRMACION =
            Target.the("popup de confirmación")
                    .locatedBy("//div[@data-mesh-id='Containercomp-m83cs038inlineContent-gridContainer']");



}
