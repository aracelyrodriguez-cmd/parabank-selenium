@pagos
Feature: Pago de servicios mediante Bill Pay en ParaBank

  Background:
    Given que Ana es un cliente registrado en ParaBank

  @smoke @regresion
  Scenario Outline: Pago exitoso de servicios desde la cuenta principal
    When realiza el pago de servicio con los siguientes datos:
      | campo         | valor         |
      | payeeName     | <beneficiario>|
      | address       | Av. Arequipa 500|
      | city          | Lima          |
      | state         | Lima          |
      | zipCode       | 15046         |
      | phoneNumber   | 999888777     |
      | accountNumber | CUENTA_ACTIVA |
      | verifyAccount | CUENTA_ACTIVA |
      | amount        | <monto>       |
    Then deberia ver el titulo de pago "Bill Payment Complete"
    And deberia ver el mensaje de pago para "<beneficiario>" por el monto "<monto>" desde su cuenta principal

    Examples:
      | beneficiario | monto  |
      | Luz del Sur  | 120.50 |
      | Sedapal      | 45     |

  @validaciones @regresion
  Scenario: Cuentas que no coinciden al pagar un servicio
    When realiza el pago de servicio con los siguientes datos:
      | campo         | valor         |
      | payeeName     | Luz del Sur   |
      | address       | Av. Arequipa 500|
      | city          | Lima          |
      | state         | Lima          |
      | zipCode       | 15046         |
      | phoneNumber   | 999888777     |
      | accountNumber | 11111         |
      | verifyAccount | 22222         |
      | amount        | 30.00         |
    Then deberia ver el error de cuentas en Bill Pay "The account numbers do not match."