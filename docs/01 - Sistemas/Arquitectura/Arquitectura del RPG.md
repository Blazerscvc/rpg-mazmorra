# Arquitectura del RPG

**Estado:** Arquitectura actual documentada; interfaz pendiente.

Proyecto Java con Maven. Paquetes: `rpg.entities` (Entity, Combatant, Team); `rpg.items` (Weapon, SpecialWeapon, TypeWeapon); `rpg.combat` (CombatEngine, CombatState, CombatResult); `rpg.combat.events` (CombatEvent, cinco records, CombatListener, ConsoleCombatListener); `rpg.main` (Main, escenario de prueba). El motor coordina los objetos del modelo; Main construye los equipos y ejecuta el combate.

Decisión implementada: el motor conserva las reglas y el reloj simulado. `initCombat()` y `advanceTick()` permiten control externo; `startCombat()` conserva la ejecución por consola. JavaFX será una representación y solicitará avances. El motor notifica eventos a un CombatListener opcional y síncrono; ConsoleCombatListener presenta los datos. Main registra el listener. No existe aún interfaz JavaFX ni historial persistente. SpecialWeapon.setName() conserva un mensaje propio; el desacoplamiento se refiere al motor. No se necesita una arquitectura compleja para el MVP.

**Fuente:** `src/main/java/rpg; pom.xml`.

## Notas relacionadas

- [[Sistema de combate]]
- [[Sistema de armas]]
- [[Sistema de entidades]]
- [[Ciclo de vida del combate]]
- [[Sistema de eventos del combate]]
- [[Conceptos de Java]]
- [[Inicio - RPG Mazmorra]]
