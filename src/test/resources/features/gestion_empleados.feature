Feature: Flujo E2E de Gestión de Empleados en OrangeHRM
  Como administrador del sistema
  Quiero registrar un empleado con foto en el módulo PIM y buscarlo en el Directorio  Para validar que la integración de la información es correcta y persistente

  Scenario: Creacion y validacion cruzada de empleado
    Given que el "Admin" ha iniciado sesion en OrangeHRM con "Admin" y "admin123"
    When agrega un nuevo empleado llamado "Test" "Serenity" subiendo su fotografia de perfil
    And busca al empleado "Test Serenity" por nombre en el modulo de Directory
    Then debe confirmar que el registro del empleado es visible en los resultados del directorio
