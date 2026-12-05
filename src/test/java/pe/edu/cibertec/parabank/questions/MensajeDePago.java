package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import pe.edu.cibertec.parabank.userinterfaces.PaginaPagos;

public class MensajeDePago {

    public static Question<String> texto() {
        return actor -> Text.of(PaginaPagos.MENSAJE_CONFIRMACION_PAGO).answeredBy(actor).trim();
    }

    private MensajeDePago() {
    }
}