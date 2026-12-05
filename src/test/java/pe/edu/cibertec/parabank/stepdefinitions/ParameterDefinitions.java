package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.DataTableType;
import io.cucumber.java.ParameterType;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import pe.edu.cibertec.parabank.models.Beneficiario;
import pe.edu.cibertec.parabank.models.Cliente;

import java.util.Map;

public class ParameterDefinitions {

    @ParameterType(".*")
    public Actor actor(String nombre) {
        return OnStage.theActorCalled(nombre);
    }

    @DataTableType
    public Cliente convertirACliente(Map<String, String> datos) {
        return new Cliente(
                datos.getOrDefault("nombre", ""),
                datos.getOrDefault("apellido", ""),
                datos.getOrDefault("direccion", ""),
                datos.getOrDefault("ciudad", ""),
                datos.getOrDefault("estado", ""),
                datos.getOrDefault("codigoPostal", ""),
                datos.getOrDefault("telefono", ""),
                datos.getOrDefault("ssn", ""),
                datos.getOrDefault("usuario", ""),
                datos.getOrDefault("clave", ""),
                datos.getOrDefault("confirmacion", "")
        );
    }
        @DataTableType
        public Beneficiario convertirABeneficiario(Map<String, String> datos) {
            return new Beneficiario(
                    datos.getOrDefault("nombreBeneficiario", ""),
                    datos.getOrDefault("direccion", ""),
                    datos.getOrDefault("ciudad", ""),
                    datos.getOrDefault("estado", ""),
                    datos.getOrDefault("codigoPostal", ""),
                    datos.getOrDefault("telefono", ""),
                    datos.getOrDefault("cuenta", ""),
                    datos.getOrDefault("verificarCuenta", ""),
                    datos.getOrDefault("monto", "")
            );
        }
    }
