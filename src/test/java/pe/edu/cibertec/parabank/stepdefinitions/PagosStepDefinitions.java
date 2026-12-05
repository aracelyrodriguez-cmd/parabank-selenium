package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.models.Beneficiario;
import pe.edu.cibertec.parabank.questions.MensajeDePago;
import pe.edu.cibertec.parabank.tasks.PagarServicio;
import pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas;
import pe.edu.cibertec.parabank.userinterfaces.PaginaPagos;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class PagosStepDefinitions {

    @When("realiza el pago de servicio con los siguientes datos:")
    public void realizaElPagoDeServicioConLosSiguientesDatos(Beneficiario beneficiario) {
        theActorInTheSpotlight().attemptsTo(PagarServicio.conLosDatos(beneficiario));
    }

    @Then("deberia ver el titulo de pago {string}")
    public void deberiaVerElTituloDePago(String tituloEsperado) {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(PaginaCuentas.TITULO_RESULTADO_CUENTA, isVisible())
                        .forNoMoreThan(Duration.ofSeconds(15))
        );
        String textoPanel = Text.of(PaginaCuentas.TITULO_RESULTADO_CUENTA)
                .answeredBy(theActorInTheSpotlight());
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(textoPanel).contains(tituloEsperado)
        );
    }

    @Then("deberia ver el mensaje de pago para {string} por el monto {string} desde su cuenta principal")
    public void deberiaVerElMensajeDePagoParaPorElMontoDesdeSuCuentaPrincipal(String beneficiario, String monto) {
        String cuentaPrincipal = theActorInTheSpotlight().recall(ClavesMemoria.CUENTA_PRINCIPAL);
        String montoFormateado = new BigDecimal(monto).setScale(2, RoundingMode.HALF_UP).toPlainString();
        String esperado = "Bill Payment to " + beneficiario + " in the amount of $" + montoFormateado
                + " from account " + cuentaPrincipal + " was successful.";

        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(PaginaPagos.MENSAJE_CONFIRMACION_PAGO, isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                Ensure.that(MensajeDePago.texto()).contains(esperado)
        );
    }

    @Then("deberia ver el error de cuentas en Bill Pay {string}")
    public void deberiaVerElErrorDeCuentasEnBillPay(String mensajeError) {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(PaginaPagos.mensajeErrorCuenta(mensajeError), isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                Ensure.that(PaginaPagos.mensajeErrorCuenta(mensajeError)).isDisplayed()
        );
    }
}