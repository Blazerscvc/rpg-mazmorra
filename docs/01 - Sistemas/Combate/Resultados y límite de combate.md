# Resultados y límite de combate

**Estado:** Implementado y probado.

CombatResult es independiente de Team y CombatState. Team identifica bandos, CombatState fases y CombatResult resultados.

| Aliados vivos | Enemigos vivos | Tiempo | Resultado |
|---|---|---|---|
| Sí | No | Cualquiera | ALLY_VICTORY |
| No | Sí | Cualquiera | ENEMY_VICTORY |
| Sí | Sí | Menor a 60 000 ms | Continuar |
| Sí | Sí | Al menos 60 000 ms | DRAW |
| No | No | Cualquiera | Estado inválido; excepción |

initCombat() rechaza equipos sin supervivientes antes del try. combatantsTeamAlive() devuelve false también si la lista está vacía.

advanceTick() ejecuta primero el tick y comprueba después las condiciones de finalización. finishCombat() desbloquea los equipos; announceWinner() emite CombatFinishedEvent. No se incrementa el reloj al terminar. El tick de 60 000 ms es inclusivo: una victoria en ese instante prevalece sobre el empate.

DRAW es un desenlace normal por tiempo límite, no una excepción ni un equipo. No requiere daño cero: cualquier batalla que exceda la duración permitida con ambos equipos vivos empata. La doble derrota sigue siendo inválida bajo las reglas actuales.

**Fuente:** rpg/combat/CombatResult.java, CombatEngine.java, rpg/combat/events/CombatFinishedEvent.java.

## Relacionado

- [[Enumeraciones]]
- [[Leyes de De Morgan]]
- [[Ciclo de vida del combate]]
- [[Reloj de simulación]]
- [[Sistema de eventos del combate]]
- [[Pruebas de combate]]
