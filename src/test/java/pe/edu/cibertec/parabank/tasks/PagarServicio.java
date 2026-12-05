package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.questions.SelectedValue;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.interactions.EscribirSiHayValor;
import pe.edu.cibertec.parabank.models.Beneficiario;
import pe.edu.cibertec.parabank.userinterfaces.PaginaPagos;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class PagarServicio {

    public static Performable conLosDatos(Beneficiario beneficiario) {
        return Task.where("{0} realiza el pago del servicio " + beneficiario.nombreBeneficiario(), actor -> {
            actor.attemptsTo(
                    WaitUntil.the(PaginaPagos.ENLACE_BILL_PAY, isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                    Click.on(PaginaPagos.ENLACE_BILL_PAY),
                    WaitUntil.the(PaginaPagos.CAMPO_BENEFICIARIO, isVisible()).forNoMoreThan(Duration.ofSeconds(15))
            );

            String cuentaPrincipal = SelectedValue.of(PaginaPagos.CUENTA_ORIGEN).answeredBy(actor).trim();
            actor.remember(ClavesMemoria.CUENTA_PRINCIPAL, cuentaPrincipal);

            String cuentaAEnviar = "CUENTA_ACTIVA".equalsIgnoreCase(beneficiario.cuenta())
                    ? cuentaPrincipal
                    : beneficiario.cuenta();

            String verificarAEnviar = "CUENTA_ACTIVA".equalsIgnoreCase(beneficiario.verificarCuenta())
                    ? cuentaPrincipal
                    : beneficiario.verificarCuenta();

            actor.attemptsTo(
                    EscribirSiHayValor.en(PaginaPagos.CAMPO_BENEFICIARIO, beneficiario.nombreBeneficiario()),
                    EscribirSiHayValor.en(PaginaPagos.CAMPO_DIRECCION, beneficiario.direccion()),
                    EscribirSiHayValor.en(PaginaPagos.CAMPO_CIUDAD, beneficiario.ciudad()),
                    EscribirSiHayValor.en(PaginaPagos.CAMPO_ESTADO, beneficiario.estado()),
                    EscribirSiHayValor.en(PaginaPagos.CAMPO_CODIGO_POSTAL, beneficiario.codigoPostal()),
                    EscribirSiHayValor.en(PaginaPagos.CAMPO_TELEFONO, beneficiario.telefono()),
                    EscribirSiHayValor.en(PaginaPagos.CAMPO_CUENTA, cuentaAEnviar),
                    EscribirSiHayValor.en(PaginaPagos.CAMPO_VERIFICAR_CUENTA, verificarAEnviar),
                    EscribirSiHayValor.en(PaginaPagos.CAMPO_MONTO, beneficiario.monto()),
                    SelectFromOptions.byVisibleText(cuentaPrincipal).from(PaginaPagos.CUENTA_ORIGEN),
                    Click.on(PaginaPagos.BOTON_ENVIAR_PAGO)
            );
        });
    }

    private PagarServicio() {
    }
}