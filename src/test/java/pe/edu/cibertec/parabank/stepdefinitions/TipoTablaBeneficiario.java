package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.DataTableType;
import pe.edu.cibertec.parabank.models.Beneficiario;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TipoTablaBeneficiario {

    @DataTableType
    public Beneficiario convertirABeneficiario(DataTable tabla) {
        Map<String, String> datos = new HashMap<>();
        List<List<String>> filas = tabla.cells();

        for (List<String> fila : filas) {
            if (fila.size() >= 2) {
                String campo = fila.get(0) == null ? "" : fila.get(0).trim();
                String valor = fila.get(1) == null ? "" : fila.get(1).trim();

                if (!"campo".equalsIgnoreCase(campo) && !campo.isEmpty()) {
                    datos.put(campo, valor);
                }
            }
        }

        return new Beneficiario(
                datos.getOrDefault("payeeName", ""),
                datos.getOrDefault("address", ""),
                datos.getOrDefault("city", ""),
                datos.getOrDefault("state", ""),
                datos.getOrDefault("zipCode", ""),
                datos.getOrDefault("phoneNumber", ""),
                datos.getOrDefault("accountNumber", ""),
                datos.getOrDefault("verifyAccount", ""),
                datos.getOrDefault("amount", "")
        );
    }
}