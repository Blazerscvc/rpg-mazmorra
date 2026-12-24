# Registro de combate

**Estado:** Desacoplado del motor; implementado mediante ConsoleCombatListener.

Main registra el receptor con setCombatListener(). En la vista JavaFX, `TableTest` registra `CombatViewListener`, que actualiza tarjetas y banner. ConsoleCombatListener.onEvent() distingue los cinco tipos mediante instanceof con pattern matching.

| Evento | Presentación |
|---|---|
| CombatStartedEvent | Tiempo inicial, equipos ordenados y resumen de participantes |
| AttackEvent | Tiempo, atacante, objetivo y daño efectivo |
| WeaponBrokenEvent | Tiempo, propietario y nombre del arma fragmentada |
| DeathEvent | Tiempo, atacante y derrotado |
| CombatFinishedEvent | Victoria o mensaje de detención por empate |

Combatant.toString() presenta nombre, HP actual/máximo con un decimal y arma. printf() emplea %.0f para tiempo, %.2f para daño, %s para texto y %n para salto de línea. El formato no cambia valores internos.

El daño efectivo es la diferencia de salud. El ataque se notifica antes de sus consecuencias. El evento final contiene el tiempo aunque la consola no lo imprime actualmente. No hay historial persistente; la vista JavaFX consume getters y eventos, no analiza texto ([[Vista de combate JavaFX]]).

**Fuente:** rpg/combat/events/ConsoleCombatListener.java, rpg/entities/Combatant.java.

## Relacionado

- [[Sistema de eventos del combate]]
- [[Vista de combate JavaFX]]
- [[Formato de texto y toString]]
- [[Precisión decimal]]
- [[Arquitectura del RPG]]
- [[Ciclo de vida del combate]]
