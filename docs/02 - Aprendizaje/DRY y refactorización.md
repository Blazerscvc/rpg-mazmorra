# DRY y refactorización

DRY (Don't Repeat Yourself) evita duplicar conocimiento o lógica. Refactorizar modifica la estructura interna conservando el comportamiento previsto.

Antes processTick() tenía dos bucles casi iguales. Ahora processTeamAttacks(time, attackers, targets) concentra la lógica. processTick() lo invoca primero con enemigos contra aliados y luego al revés. Así añadir un evento requiere modificar un solo lugar, sin cambiar la prioridad de ataques.

Relacionado: [[Separación de responsabilidades]], [[Programación de ataques]], [[Ciclo de vida del combate]], [[Pruebas de combate]], [[Conceptos de Java]].
