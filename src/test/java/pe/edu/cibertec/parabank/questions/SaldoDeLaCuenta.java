package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas;

import java.math.BigDecimal;
import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class SaldoDeLaCuenta {

    public static Question<BigDecimal> de(String numeroCuenta) {
        return actor -> {
            actor.attemptsTo(
                    Click.on(PaginaCuentas.ENLACE_RESUMEN_CUENTAS),
                    WaitUntil.the(PaginaCuentas.saldoDeCuenta(numeroCuenta), isVisible()).forNoMoreThan(Duration.ofSeconds(15))
            );
            String limpio = Text.of(PaginaCuentas.saldoDeCuenta(numeroCuenta)).answeredBy(actor)
                    .replace("$", "").replace(",", "").trim();
            return new BigDecimal(limpio);
        };
    }

    private SaldoDeLaCuenta() {
    }
}