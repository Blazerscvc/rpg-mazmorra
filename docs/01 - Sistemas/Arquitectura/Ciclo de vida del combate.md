# Ciclo de vida del combate

**Estado:** Refactorización implementada; combate completo verificado manualmente.

- `initCombat()` (público): exige READY y supervivientes en ambos equipos antes del try, reinicia reloj, ordena equipos, reinicia temporizadores individuales, bloquea equipamiento y establece RUNNING y emite CombatStartedEvent a tiempo 0.
- `advanceTick()` (público): exige RUNNING, procesa un tick y finaliza si algún equipo no tiene supervivientes o se alcanza TIME_LIMIT (60 000 ms). Solo incrementa el reloj si continúa.
- `finishCombat()` (privado): desbloquea equipamiento y establece FINISHED.
- `announceWinner()` (privado): emite CombatFinishedEvent con CombatResult (victoria o empate); lanza IllegalStateException ante resultado inválido.
- `startCombat()` (público): prepara y repite advanceTick() mientras RUNNING.

Las validaciones de estado quedan fuera de los bloques try. Los catch de RuntimeException en initCombat() y advanceTick() llaman a finishCombat() y relanzan la excepción original sin anunciar un ganador por el fallo. Esto supone que la limpieza puede completarse; si también falla, podría ocultar el error original. El motor conserva FINISHED para terminaciones normales e interrumpidas. Los eventos son síncronos; una RuntimeException del listener también activa la limpieza. La ejecución manual por ticks fue probada.

**Fuente:** `rpg/combat/CombatEngine.java`.

## Notas relacionadas

- [[Arquitectura del RPG]]
- [[Máquina de estados del combate]]
- [[Reloj de simulación]]
- [[Bloqueo de equipamiento]]
- [[Try y catch]]
- [[Separación de responsabilidades]]
- [[Pruebas de combate]]
- [[Sistema de eventos del combate]]
- [[Resultados y límite de combate]]
