package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.models.Cliente;
import pe.edu.cibertec.parabank.questions.MensajeDeTransferencia;
import pe.edu.cibertec.parabank.questions.SaldoDeLaCuenta;
import pe.edu.cibertec.parabank.tasks.AbrirCuenta;
import pe.edu.cibertec.parabank.tasks.AbrirParaBank;
import pe.edu.cibertec.parabank.tasks.IrAlRegistro;
import pe.edu.cibertec.parabank.tasks.RegistrarCliente;
import pe.edu.cibertec.parabank.tasks.TransferirFondos;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;
import pe.edu.cibertec.parabank.utils.DatosDePrueba;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas.TITULO_RESULTADO_CUENTA;

public class CuentasStepDefinitions {

    @Given("que {actor} es un cliente registrado en ParaBank")
    public void queEsUnClienteRegistradoEnParaBank(Actor actor) {
        Cliente cliente = new Cliente(
                "Aracely",
                "Rodriguez",
                "Jr. Las Flores 210",
                "Lima",
                "Lima",
                "15401",
                "987654321",
                "123-45-6789",
                DatosDePrueba.usuarioAleatorio(),
                "ClaveSegura123",
                "ClaveSegura123"
        );

        actor.wasAbleTo(
                AbrirParaBank.enLaPaginaPrincipal(),
                IrAlRegistro.desdeLaPaginaPrincipal(),
                RegistrarCliente.conLosDatos(cliente)
        );
    }

    @When("abre una nueva cuenta de tipo {string}")
    public void abreUnaNuevaCuentaDeTipo(String tipoCuenta) {
        theActorInTheSpotlight().attemptsTo(AbrirCuenta.deTipo(tipoCuenta));
    }

    @Then("deberia ver el mensaje {string}")
    public void deberiaVerElMensaje(String mensajeEsperado) {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(TITULO_RESULTADO_CUENTA, isVisible()).forNoMoreThan(Duration.ofSeconds(20))
        );
        String textoActual = Text.of(TITULO_RESULTADO_CUENTA).answeredBy(theActorInTheSpotlight());
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(textoActual).contains(mensajeEsperado)
        );
    }

    @Then("deberia ver el titulo de transferencia {string}")
    public void deberiaVerElTituloDeTransferencia(String tituloEsperado) {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(TITULO_RESULTADO_CUENTA, isVisible()).forNoMoreThan(Duration.ofSeconds(20))
        );
        String textoActual = Text.of(TITULO_RESULTADO_CUENTA).answeredBy(theActorInTheSpotlight());
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(textoActual).contains(tituloEsperado)
        );
    }

    @When("transfiere {string} dolares de su cuenta principal a la nueva cuenta")
    public void transfiereDolaresDeSuCuentaPrincipalALaNuevaCuenta(String monto) {
        String nuevaCuenta = theActorInTheSpotlight().recall(ClavesMemoria.NUEVA_CUENTA);
        BigDecimal saldoInicial = SaldoDeLaCuenta.de(nuevaCuenta).answeredBy(theActorInTheSpotlight());
        theActorInTheSpotlight().remember(ClavesMemoria.SALDO_INICIAL, saldoInicial);

        theActorInTheSpotlight().attemptsTo(TransferirFondos.porMonto(monto));
    }

    @Then("deberia ver que se transfirieron {string} de su cuenta principal a la nueva cuenta")
    public void deberiaVerQueSeTransfirieronDeSuCuentaPrincipalALaNuevaCuenta(String montoFormateado) {
        String origen = theActorInTheSpotlight().recall(ClavesMemoria.CUENTA_PRINCIPAL);
        String destino = theActorInTheSpotlight().recall(ClavesMemoria.NUEVA_CUENTA);
        String esperado = montoFormateado + " has been transferred from account #" + origen + " to account #" + destino + ".";

        theActorInTheSpotlight().attemptsTo(
                Ensure.that(MensajeDeTransferencia.texto()).contains(esperado)
        );
    }

    @Then("el saldo de la nueva cuenta en el resumen de cuentas deberia aumentar en {string}")
    public void elSaldoDeLaNuevaCuentaEnElResumenDeCuentasDeberiaAumentarEn(String incrementoFormateado) {
        String destino = theActorInTheSpotlight().recall(ClavesMemoria.NUEVA_CUENTA);
        BigDecimal saldoInicial = theActorInTheSpotlight().recall(ClavesMemoria.SALDO_INICIAL);
        BigDecimal incremento = new BigDecimal(incrementoFormateado.replace("$", "").trim());
        BigDecimal saldoEsperado = saldoInicial.add(incremento).setScale(2, RoundingMode.HALF_UP);

        theActorInTheSpotlight().attemptsTo(
                Ensure.that(SaldoDeLaCuenta.de(destino)).isEqualTo(saldoEsperado)
        );
    }
}