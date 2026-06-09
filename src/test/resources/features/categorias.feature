Feature: Filtrado de promociones por categoría

  Como usuario de MOVii
  Quiero filtrar promociones por categoría
  Para encontrar beneficios de manera más rápida

  Background:
    Given que el usuario se encuentra en la página de promociones

  @smoke @regresion
  Scenario Outline: Filtrar promociones por categoría

    When selecciona la categoría "<categoria>"
    Then deben mostrarse promociones correspondientes a "<categoria>"

    Examples:
      | categoria       |
      | Restaurantes    |
      | Entretenimiento |
#      | Supermercados   |
#      | Droguerías      |


  @regresion
  Scenario Outline: Regresar a todas las promociones

    When selecciona la categoría "<categoria>"
    And selecciona la categoría "Todas las entradas"
    Then deben visualizarse nuevamente todas las promociones

    Examples:
      | categoria       |
      | Restaurantes    |
      | Entretenimiento |
#      | Supermercados   |
#      | Droguerías      |