@cuentas
Feature: Apertura de cuentas y transferencia de fondos

  Background:
    Given que Ana es un cliente registrado en ParaBank

  @smoke @regresion
  Scenario: Abrir una cuenta de ahorros y transferirle fondos
    When abre una nueva cuenta de tipo "SAVINGS"
    Then deberia ver el mensaje "Account Opened!"
    When transfiere "50" dolares de su cuenta principal a la nueva cuenta
    Then deberia ver el titulo de transferencia "Transfer Complete!"
    And deberia ver que se transfirieron "$50.00" de su cuenta principal a la nueva cuenta
    And el saldo de la nueva cuenta en el resumen de cuentas deberia aumentar en "$50.00"