Feature: Búsqueda de promociones

  Background:
    Given que el usuario se encuentra en la página de promociones

  @smoke @regresion
  Scenario Outline: Buscar una promoción existente

    When busca la promoción "<promocion>"
    Then deben mostrarse promociones relacionadas con "<promocion>"

    Examples:
      | promocion |
      | McDonald  |
#      | McD |