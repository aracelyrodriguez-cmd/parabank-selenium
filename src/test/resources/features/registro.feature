@registro
Feature: Registro de nuevos clientes en ParaBank

  @smoke @regresion
  Scenario: Registro exitoso de un nuevo cliente
    Given que Ana está en la página principal de ParaBank
    And elige la opción de registrarse
    When completa el formulario de registro con los siguientes datos:
      | campo        | valor              |
      | nombre       | Ana                |
      | apellido     | Rodriguez          |
      | direccion    | Jr. Las Flores 210 |
      | ciudad       | Lima               |
      | estado       | Lima               |
      | codigoPostal | 15401              |
      | telefono     | 987654321          |
      | ssn          | 123-45-6789        |
      | usuario      | ALEATORIO          |
      | clave        | ClaveSegura123     |
      | confirmacion | ClaveSegura123     |
    Then ve el título "Welcome <usuario>"
    And ve el mensaje de registro "Your account was created successfully. You are now logged in."

  @validaciones @regresion
  Scenario Outline: Validaciones del formulario de registro
    Given que Ana está en la página principal de ParaBank
    And elige la opción de registrarse
    When completa el formulario de registro con los siguientes datos:
      | campo        | valor              |
      | nombre       | <nombre>           |
      | apellido     | Rodriguez          |
      | direccion    | Jr. Las Flores 210 |
      | ciudad       | Lima               |
      | estado       | Lima               |
      | codigoPostal | 15401              |
      | telefono     | 987654321          |
      | ssn          | <ssn>              |
      | usuario      | ALEATORIO          |
      | clave        | ClaveSegura123     |
      | confirmacion | <confirmacion>     |
    Then ve el mensaje de error de registro "<mensajeError>"

    Examples:
      | nombre | ssn         | confirmacion   | mensajeError                        |
      |        | 123-45-6789 | ClaveSegura123 | First name is required.             |
      | Ana    |             | ClaveSegura123 | Social Security Number is required. |
      | Ana    | 123-45-6789 | OtraClave999   | Passwords did not match.            |