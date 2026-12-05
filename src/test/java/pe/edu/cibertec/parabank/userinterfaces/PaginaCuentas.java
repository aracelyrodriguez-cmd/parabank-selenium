package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaCuentas {

    public static final Target ENLACE_ABRIR_CUENTA = Target.the("enlace Open New Account")
            .located(By.linkText("Open New Account"));

    public static final Target TIPO_CUENTA = Target.the("selector tipo de cuenta")
            .located(By.id("type"));

    public static final Target CUENTA_ORIGEN_APERTURA = Target.the("cuenta origen al abrir")
            .located(By.id("fromAccountId"));

    public static final Target BOTON_ABRIR_CUENTA = Target.the("botón Open New Account")
            .located(By.cssSelector("input[value='Open New Account']"));

    public static final Target TITULO_RESULTADO_CUENTA = Target.the("panel resultado de cuenta")
            .located(By.id("rightPanel"));

    public static final Target NUEVA_CUENTA_ID = Target.the("número de nueva cuenta")
            .located(By.id("newAccountId"));

    public static final Target ENLACE_TRANSFERIR = Target.the("enlace Transfer Funds")
            .located(By.linkText("Transfer Funds"));

    public static final Target MONTO_TRANSFERENCIA = Target.the("campo monto a transferir")
            .located(By.id("amount"));

    public static final Target CUENTA_ORIGEN_TRANSFERENCIA = Target.the("cuenta origen transferencia")
            .located(By.id("fromAccountId"));

    public static final Target CUENTA_DESTINO_TRANSFERENCIA = Target.the("cuenta destino transferencia")
            .located(By.id("toAccountId"));

    public static final Target BOTON_TRANSFERIR = Target.the("botón Transfer")
            .located(By.cssSelector("input[value='Transfer']"));

    public static final Target MENSAJE_CONFIRMACION_TRANSFERENCIA = Target.the("mensaje confirmación transferencia")
            .locatedBy("(//div[@id='showResult']/p)[1]");

    public static final Target ENLACE_RESUMEN_CUENTAS = Target.the("enlace Accounts Overview")
            .located(By.linkText("Accounts Overview"));

    public static Target saldoDeCuenta(String numeroCuenta) {
        return Target.the("saldo de la cuenta " + numeroCuenta)
                .located(By.xpath("//table[@id='accountTable']//tr[td/a[normalize-space()='" + numeroCuenta + "']]/td[2]"));
    }

    private PaginaCuentas() {
    }
}