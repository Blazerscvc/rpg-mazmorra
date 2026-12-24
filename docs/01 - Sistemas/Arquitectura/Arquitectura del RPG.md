# Arquitectura del RPG

**Estado:** Arquitectura actual documentada; vista de combate JavaFX conectada al motor; pendientes iconos, resultados y reinicio.

Proyecto Java con Maven. Paquetes: `rpg.entities` (Entity, Combatant, Team); `rpg.items` (Weapon, SpecialWeapon, TypeWeapon); `rpg.combat` (CombatEngine, CombatState, CombatResult); `rpg.combat.events` (CombatEvent, cinco records, CombatListener, ConsoleCombatListener); `rpg.main` (Main, escenario de consola); `rpg.ui` (vista JavaFX: TableTest, CombatantCard, CombatViewListener). El motor coordina los objetos del modelo; Main construye los equipos y ejecuta el combate por consola; TableTest construye un escenario provisional y presenta el combate.

Decisión implementada: el motor conserva las reglas y el reloj simulado. `initCombat()` y `advanceTick()` permiten control externo; `startCombat()` conserva la ejecución por consola. `TableTest` registra `CombatViewListener` antes de `initCombat()`, que crea las tarjetas con `CombatStartedEvent`; el botón Iniciar arranca un `Timeline` que avanza 50 ticks cada 200 ms y el listener actualiza las tarjetas con los eventos. El motor no depende de JavaFX. También existe ConsoleCombatListener para Main. La interfaz construirá un `CombatSummary` final sin añadir un evento nuevo al motor. No existe historial persistente. SpecialWeapon.setName() conserva un mensaje propio; el desacoplamiento se refiere al motor. No se necesita una arquitectura compleja para el MVP.

Detalle de la capa visual: [[Vista de combate JavaFX]]. Deuda y decisiones abiertas: [[Pendientes técnicos de la interfaz]].

**Fuente:** `src/main/java/rpg; pom.xml`.

## Notas relacionadas

- [[Sistema de combate]]
- [[Sistema de armas]]
- [[Sistema de entidades]]
- [[Ciclo de vida del combate]]
- [[Sistema de eventos del combate]]
- [[Vista de combate JavaFX]]
- [[Pendientes técnicos de la interfaz]]
- [[Interfaz del MVP]]
- [[Conceptos de Java]]
- [[Inicio - RPG Mazmorra]]
