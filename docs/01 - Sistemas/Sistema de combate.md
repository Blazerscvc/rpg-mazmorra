# Sistema de combate

**Estado:** Funcional en consola; diez pruebas de integración temporal superadas (08/12/2026); vista de combate JavaFX conectada al motor (24/12/2026).

`CombatEngine` coordina dos listas `ArrayList<Combatant>` y ejecuta ataques automáticamente hasta que un equipo no tiene combatientes vivos o se alcanzan 60 000 ms simulados. Ambos equipos deben comenzar con supervivientes.

## Mapa del sistema

- [[Máquina de estados del combate]]: READY, RUNNING y FINISHED.
- [[Ciclo de vida del combate]]: preparación, ejecución y limpieza.
- [[Reloj de simulación]]: instantes de 10 ms; reloj por instancia y avance independiente implementados.
- [[Programación de ataques]]: cadencia individual.
- [[Formaciones automáticas]] y [[Selección de objetivos]]: orden lógico y objetivos vivos.
- [[Bloqueo de equipamiento]]: impide cambiar armas durante la batalla.
- [[Registro de combate]]: presentación desacoplada mediante ConsoleCombatListener.
- [[Sistema de eventos del combate]]: cinco eventos y receptor opcional.
- [[Resultados y límite de combate]]: victorias y empate.
- [[Pruebas de combate]]: resultados registrados y casos pendientes.

## Prioridad

La separación del ciclo de vida está implementada y la ejecución completa se verificó en consola. El desacoplamiento y los casos principales ya están probados. La vista de combate JavaFX consume el estado mediante eventos y `advanceTick()` sin decidir reglas. Pendientes de interfaz: iconos, escenario 3 vs. 3, resultados y reinicio.

**Fuente:** `rpg/combat/CombatEngine.java`, `CombatState.java` y `rpg/entities/Combatant.java`.

## Relacionado

- [[Sistema de armas]]
- [[Sistema de entidades]]
- [[Arquitectura del RPG]]
- [[Inicio - RPG Mazmorra]]
