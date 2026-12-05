package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class TransferirFondos {

    public static Performable porMonto(String monto) {
        return Task.where("{0} transfiere " + monto + " dólares a su nueva cuenta", actor -> {
            String origen = actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);
            String destino = actor.recall(ClavesMemoria.NUEVA_CUENTA);

            actor.attemptsTo(
                    WaitUntil.the(PaginaCuentas.ENLACE_TRANSFERIR, isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                    Click.on(PaginaCuentas.ENLACE_TRANSFERIR),
                    WaitUntil.the(PaginaCuentas.MONTO_TRANSFERENCIA, isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                    Enter.theValue(monto).into(PaginaCuentas.MONTO_TRANSFERENCIA),
                    SelectFromOptions.byVisibleText(origen).from(PaginaCuentas.CUENTA_ORIGEN_TRANSFERENCIA),
                    SelectFromOptions.byVisibleText(destino).from(PaginaCuentas.CUENTA_DESTINO_TRANSFERENCIA),
                    Click.on(PaginaCuentas.BOTON_TRANSFERIR),
                    WaitUntil.the(PaginaCuentas.TITULO_RESULTADO_CUENTA, isVisible()).forNoMoreThan(Duration.ofSeconds(20))
            );
        });
    }

    private TransferirFondos() {
    }
}