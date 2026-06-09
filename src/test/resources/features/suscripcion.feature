#lenguage: es

Feature: Suscripción a promociones

  Como usuario de MOVii
  Quiero suscribirme a las promociones
  Para recibir información sobre nuevos beneficios

  Background:
    Given que el usuario se encuentra en la página de promociones

  @smoke @regresion
  Scenario Outline: Suscribirse con un correo válido

    When ingresa el correo "<correo>"
    And hace clic en suscribirse
    Then la suscripción debe realizarse exitosamente

    Examples:
      | correo |
      | automation@test.com |

#  @regresion
#  Scenario Outline: Intentar suscribirse con un correo inválido
#
#    When ingresa el correo "<correo>"
#    And hace clic en suscribirse
#    Then debe visualizarse un mensaje de validación
#
#    Examples:
#      | correo |
#      | testmail.com |
#      | correo@ |
#      | @mail.com |