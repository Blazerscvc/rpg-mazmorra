# Sistema de eventos del combate

**Estado:** Implementado; cinco eventos observados en consola y en la vista JavaFX.

El paquete rpg.combat.events define CombatEvent (double time()) y CombatListener (void onEvent(CombatEvent event)). Los cinco records implementan CombatEvent.

| Evento | Componentes | Emisión |
|---|---|---|
| CombatStartedEvent | double time, ArrayList<Combatant> allies, ArrayList<Combatant> enemies | Tras establecer RUNNING |
| AttackEvent | double time, Combatant attacker, Combatant target, double damage | Tras aplicar daño, desgaste y programar próximo ataque |
| WeaponBrokenEvent | double time, Combatant weaponOwner, Weapon weapon | Tras AttackEvent si cambia isBroken() |
| DeathEvent | double time, Combatant attacker, Combatant killed | Tras ataque y posible fragmentación si target ya no vive |
| CombatFinishedEvent | double time, CombatResult combatResult | Tras desbloquear equipos y establecer FINISHED |

## Flujo

Main registra ConsoleCombatListener mediante setCombatListener(). En JavaFX, `TableTest` registra `CombatViewListener` antes de `initCombat()`; el listener crea las tarjetas con `CombatStartedEvent`, actualiza salud y marca de caído con `AttackEvent` y `DeathEvent`, ignora `WeaponBrokenEvent` mientras la tarjeta no muestre el arma y llama a su callback con `CombatFinishedEvent`. CombatEngine crea los eventos y centraliza el envío en notifyCombat(). El receptor es único, opcional y síncrono; si no hay receptor, el motor continúa. No existe cola ni historial persistente.

Antes del ataque se guarda wasWeaponBroken; después se compara mediante !=. Como attack() solo desgasta y no se reparan armas rotas, solo se emite en la transición a rota. findLivingTarget() evita atacar nuevamente a un personaje derrotado.

Los componentes de un record son finales, pero los combatientes, armas y listas que referencia son mutables. No son instantáneas históricas. La vista los consume de forma síncrona e inmediata, por eso leer el estado del `Combatant` referenciado coincide con el instante del evento; no debe guardar eventos para leerlos después. Para consumo diferido habrá que decidir qué copiar.

**Fuente:** rpg/combat/events/ y CombatEngine.java.

## Relacionado

- [[Registro de combate]]
- [[Interfaces y listeners]]
- [[Records en Java]]
- [[Pattern matching con instanceof]]
- [[Transiciones de estado]]
- [[Resultados y límite de combate]]
- [[Pruebas de combate]]
- [[Separación de presentación y motor]]
