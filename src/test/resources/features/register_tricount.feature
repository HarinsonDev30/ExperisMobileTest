#language: en

Feature: Crear un nuevo Tricount
  As a usuario de la aplicación móvil
  I want crear un nuevo Tricount con participantes personalizados
  So that poder gestionar fácilmente los gastos compartidos

  Scenario: Creación exitosa de un Tricount a
    Given la aplicacion esta abierta a
    And el usuario selecciona Tricounts desde el menu inferior a
    And el usuario pulsa Adicionar un Tricount a
    When el usuario llena el formulario de registro con titulo "Test titulo", y participante principal "Puntos Colombia" y secundario "Yisus" y pulsa el boton crear tricount a
    Then el sistema muestra el nuevo Tricount a
    And muestra el titulo correctamente a
