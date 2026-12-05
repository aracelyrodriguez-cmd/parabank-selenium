package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.Transpose;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.models.Cliente;
import pe.edu.cibertec.parabank.questions.MensajeDeRegistro;
import pe.edu.cibertec.parabank.tasks.RegistrarCliente;
import pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro;

import java.time.Duration;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RegistroStepDefinitions {

    @When("completa el formulario de registro con los siguientes datos:")
    public void completaElFormularioDeRegistroConLosSiguientesDatos(@Transpose Cliente cliente) {
        theActorInTheSpotlight().attemptsTo(RegistrarCliente.conLosDatos(cliente));
    }

    @Then("ve el mensaje de registro {string}")
    public void veElMensajeDeRegistro(String mensajeEsperado) {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(PaginaRegistro.MENSAJE_EXITO_REGISTRO, isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                Ensure.that(MensajeDeRegistro.texto()).isEqualTo(mensajeEsperado)
        );
    }

    @Then("ve el mensaje de error de registro {string}")
    public void veElMensajeDeErrorDeRegistro(String mensajeError) {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(PaginaRegistro.mensajeError(mensajeError), isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                Ensure.that(PaginaRegistro.mensajeError(mensajeError)).isDisplayed()
        );
    }
}