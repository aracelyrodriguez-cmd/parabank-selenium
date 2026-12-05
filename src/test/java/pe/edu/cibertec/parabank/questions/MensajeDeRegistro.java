package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro;

public class MensajeDeRegistro {

    public static Question<String> texto() {
        return actor -> Text.of(PaginaRegistro.MENSAJE_EXITO_REGISTRO).answeredBy(actor).trim();
    }

    private MensajeDeRegistro() {
    }
}