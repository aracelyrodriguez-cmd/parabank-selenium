package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.interactions.EscribirSiHayValor;
import pe.edu.cibertec.parabank.models.Cliente;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;
import pe.edu.cibertec.parabank.utils.DatosDePrueba;

import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.BOTON_REGISTRAR;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.CAMPO_APELLIDO;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.CAMPO_CIUDAD;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.CAMPO_CLAVE;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.CAMPO_CODIGO_POSTAL;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.CAMPO_CONFIRMACION;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.CAMPO_DIRECCION;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.CAMPO_ESTADO;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.CAMPO_NOMBRE;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.CAMPO_SSN;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.CAMPO_TELEFONO;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.CAMPO_USUARIO;

public class RegistrarCliente {

    public static Performable conLosDatos(Cliente cliente) {
        return Task.where("{0} completa el formulario de registro", actor -> {
            String usuarioFinal = "ALEATORIO".equalsIgnoreCase(cliente.usuario())
                    ? DatosDePrueba.usuarioAleatorio()
                    : cliente.usuario();

            actor.remember(ClavesMemoria.USUARIO, usuarioFinal);
            System.out.println("Usuario generado en registro: " + usuarioFinal);

            actor.attemptsTo(
                    WaitUntil.the(CAMPO_NOMBRE, isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                    EscribirSiHayValor.en(CAMPO_NOMBRE, cliente.nombre()),
                    EscribirSiHayValor.en(CAMPO_APELLIDO, cliente.apellido()),
                    EscribirSiHayValor.en(CAMPO_DIRECCION, cliente.direccion()),
                    EscribirSiHayValor.en(CAMPO_CIUDAD, cliente.ciudad()),
                    EscribirSiHayValor.en(CAMPO_ESTADO, cliente.estado()),
                    EscribirSiHayValor.en(CAMPO_CODIGO_POSTAL, cliente.codigoPostal()),
                    EscribirSiHayValor.en(CAMPO_TELEFONO, cliente.telefono()),
                    EscribirSiHayValor.en(CAMPO_SSN, cliente.ssn()),
                    EscribirSiHayValor.en(CAMPO_USUARIO, usuarioFinal),
                    EscribirSiHayValor.en(CAMPO_CLAVE, cliente.clave()),
                    EscribirSiHayValor.en(CAMPO_CONFIRMACION, cliente.confirmacion()),
                    Click.on(BOTON_REGISTRAR)
            );
        });
    }

    private RegistrarCliente() {
    }
}