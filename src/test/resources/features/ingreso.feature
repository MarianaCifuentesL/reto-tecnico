Feature: Navegación al módulo de promociones

  Como usuario de MOVii
  Quiero acceder a la sección de promociones
  Para consultar los beneficios y descuentos disponibles


  Background:
    Given que el usuario ingresa al sitio web de MOVii
    When selecciona la opción Persona
    And el usuario cierra el modal de tarifas
    Then el modal ya no debe visualizarse


  @smoke @regresion
  Scenario: Acceder correctamente al módulo de promociones

    When el usuario navega hacia la sección Promociones
    Then la página de promociones debe mostrarse correctamente