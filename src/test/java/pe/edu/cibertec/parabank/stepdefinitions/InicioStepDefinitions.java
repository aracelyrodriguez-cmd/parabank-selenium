package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.parabank.questions.ElTitulo;
import pe.edu.cibertec.parabank.tasks.AbrirParaBank;
import pe.edu.cibertec.parabank.tasks.IrAlRegistro;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class InicioStepDefinitions {

    @Given("que {actor} está en la página principal de ParaBank")
    public void estaEnLaPaginaPrincipal(Actor actor) {
        actor.wasAbleTo(AbrirParaBank.enLaPaginaPrincipal());
    }

    @When("elige la opción de registrarse")
    public void eligeLaOpcionDeRegistrarse() {
        theActorInTheSpotlight().attemptsTo(IrAlRegistro.desdeLaPaginaPrincipal());
    }
    @Then("ve el título {string}")
    public void veElTitulo(String titulo) {
        String usuario = theActorInTheSpotlight().recall(ClavesMemoria.USUARIO);
        String tituloFinal = (usuario != null && !usuario.isBlank())
                ? titulo.replace("<usuario>", usuario)
                : titulo;

        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElTitulo.deLaPagina()).isEqualTo(tituloFinal)
        );
    }

}
