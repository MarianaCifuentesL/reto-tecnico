package co.com.movii.questions;

import co.com.movii.ui.PromocionesPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class ResultadoBusquedaQuestion implements Question<Boolean> {

    private final String textoEsperado;

    public ResultadoBusquedaQuestion(String textoEsperado) {
        this.textoEsperado = textoEsperado;
    }

    @Override
    public Boolean answeredBy(Actor actor) {

        PromocionesPage.RESULTADOS_BUSQUEDA
                .resolveAllFor(actor)
                .forEach(resultado ->
                        System.out.println("RESULTADO: " + resultado.getText()));

        return PromocionesPage.RESULTADOS_BUSQUEDA
                .resolveAllFor(actor)
                .stream()
                .anyMatch(resultado ->
                        resultado.getText()
                                .toLowerCase()
                                .contains(textoEsperado.toLowerCase())
                );
    }

    public static ResultadoBusquedaQuestion contieneTexto(String texto) {
        return new ResultadoBusquedaQuestion(texto);
    }
}