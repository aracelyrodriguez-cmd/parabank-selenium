package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas;

import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class MensajeDeTransferencia {

    public static Question<String> texto() {
        return actor -> {
            actor.attemptsTo(
                    WaitUntil.the(PaginaCuentas.MENSAJE_CONFIRMACION_TRANSFERENCIA, isVisible())
                            .forNoMoreThan(Duration.ofSeconds(15))
            );
            return Text.of(PaginaCuentas.MENSAJE_CONFIRMACION_TRANSFERENCIA).answeredBy(actor).trim();
        };
    }

    private MensajeDeTransferencia() {
    }
}