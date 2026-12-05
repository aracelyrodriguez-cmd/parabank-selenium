package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.questions.SelectedValue;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AbrirCuenta {

    public static Performable deTipo(String tipoCuenta) {
        return Task.where("{0} abre una nueva cuenta de tipo " + tipoCuenta, actor -> {
            actor.attemptsTo(
                    WaitUntil.the(PaginaCuentas.ENLACE_ABRIR_CUENTA, isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                    Click.on(PaginaCuentas.ENLACE_ABRIR_CUENTA),
                    WaitUntil.the(PaginaCuentas.TIPO_CUENTA, isVisible()).forNoMoreThan(Duration.ofSeconds(15))
            );

            String cuentaPrincipal = SelectedValue.of(PaginaCuentas.CUENTA_ORIGEN_APERTURA).answeredBy(actor).trim();
            actor.remember(ClavesMemoria.CUENTA_PRINCIPAL, cuentaPrincipal);

            actor.attemptsTo(
                    SelectFromOptions.byVisibleText(tipoCuenta).from(PaginaCuentas.TIPO_CUENTA),
                    Click.on(PaginaCuentas.BOTON_ABRIR_CUENTA),
                    WaitUntil.the(PaginaCuentas.NUEVA_CUENTA_ID, isVisible()).forNoMoreThan(Duration.ofSeconds(20))
            );

            String nuevaCuenta = Text.of(PaginaCuentas.NUEVA_CUENTA_ID).answeredBy(actor).trim();
            actor.remember(ClavesMemoria.NUEVA_CUENTA, nuevaCuenta);
        });
    }

    private AbrirCuenta() {
    }
}