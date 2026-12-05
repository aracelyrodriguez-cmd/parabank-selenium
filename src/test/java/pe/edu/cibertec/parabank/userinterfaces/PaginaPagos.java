package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaPagos {

    public static final Target ENLACE_BILL_PAY = Target.the("enlace Bill Pay")
            .located(By.linkText("Bill Pay"));

    public static final Target CAMPO_BENEFICIARIO = Target.the("campo Payee Name")
            .located(By.name("payee.name"));
    public static final Target CAMPO_DIRECCION = Target.the("campo Address")
            .located(By.name("payee.address.street"));
    public static final Target CAMPO_CIUDAD = Target.the("campo City")
            .located(By.name("payee.address.city"));
    public static final Target CAMPO_ESTADO = Target.the("campo State")
            .located(By.name("payee.address.state"));
    public static final Target CAMPO_CODIGO_POSTAL = Target.the("campo Zip Code")
            .located(By.name("payee.address.zipCode"));
    public static final Target CAMPO_TELEFONO = Target.the("campo Phone")
            .located(By.name("payee.phoneNumber"));
    public static final Target CAMPO_CUENTA = Target.the("campo Account #")
            .located(By.name("payee.accountNumber"));
    public static final Target CAMPO_VERIFICAR_CUENTA = Target.the("campo Verify Account #")
            .located(By.name("verifyAccount"));
    public static final Target CAMPO_MONTO = Target.the("campo Amount")
            .located(By.name("amount"));
    public static final Target CUENTA_ORIGEN = Target.the("selector From account")
            .located(By.name("fromAccountId"));

    public static final Target BOTON_ENVIAR_PAGO = Target.the("botón Send Payment")
            .located(By.cssSelector("input[value='Send Payment']"));

    public static final Target MENSAJE_CONFIRMACION_PAGO = Target.the("mensaje de confirmación Bill Pay")
            .located(By.xpath("//div[@id='billpayResult']//p[1]"));

    public static Target mensajeErrorCuenta(String textoError) {
        return Target.the("error de cuentas " + textoError)
                .located(By.xpath("//span[normalize-space()='" + textoError + "']"));
    }

    private PaginaPagos() {
    }
}