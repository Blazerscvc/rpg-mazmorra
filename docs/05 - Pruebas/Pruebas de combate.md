# Pruebas de combate

**Estado:** Resultados históricos y diez pruebas de integración temporal superadas; sin suite persistente.

## Combate 3 vs. 3
Warrior, Archer y Mage contra Bandit, Hunter y Sorcerer. Victoria aliada; último ataque registrado a 8900 ms.

## Formaciones
Magos delante: 15 100 ms, victoria aliada, un superviviente aliado. Guerreros delante: 8 900 ms, victoria aliada, dos supervivientes. Mismos personajes y estadísticas según la nota histórica.

## Estado y equipamiento
Se observó READY antes del combate, RUNNING durante la ejecución y FINISHED al finalizar; un segundo inicio lanzó IllegalStateException. Warrior conservó Iron Sword al intentar equipar Long Bow con inCombat activo; fuera de combate pudo cambiarlo. Se corrigió la recursión accidental de isInCombat().

## Ejecución refactorizada (24/11/2026)
Escenario 3 vs. 3 con resolución de 10 ms: primer ataque de Archer a 560 ms, último ataque a 8890 ms, victoria aliada y código de salida 0. El registro de IntelliJ confirma la ejecución de startCombat() hasta su fin normal. No muestra valores de durabilidad ni prueba por separado el avance externo o la reutilización de combatientes.

## Pruebas de eventos (07-08/12/2026)

- DeathEvent apareció a 3890, 4710, 6120 y 8890 ms en el escenario previo, sin duplicados.
- Iron Sword con durabilidad reducida se fragmentó a 840 ms; Warrior pasó de 11,43 a 1,14 de daño contra Bandit. Victoria enemiga, último ataque a 14 550 ms, salida 0. Cinco tipos de eventos observados.
- Con daño cero: seis participantes sin derrotas, una fragmentación de Long Bow a 55 560 ms y una de Crossbow a 58 830 ms. Empate a 60 000 ms, mensaje de detención sin anunciar ganador, salida 0.

## Batería temporal (08/12/2026)

El autor ejecutó Main temporal en IntelliJ con combatientes nuevos por caso, listener events::add y comprobaciones programáticas con AssertionError. Resultado reportado: **10 superadas, 0 fallidas; exit code 0**.

| Caso | Resultado comprobado |
|---|---|
| 1. Victoria aliada | ALLY_VICTORY, 1000 ms |
| 2. Victoria enemiga | ENEMY_VICTORY, 1000 ms |
| 3. Daño cero | DRAW, 60 000 ms |
| 4. Aliados vacíos | IllegalStateException; READY |
| 5. Enemigos vacíos | IllegalStateException; READY |
| 6. Ambos vacíos | IllegalStateException; READY |
| 7. Sin listener | FINISHED; aliado vivo y enemigo derrotado |
| 8. Arma especial | Victoria aliada a 10 000 ms, durabilidad infinita y sin evento de fragmentación del arma especial |
| 9. Ticks manuales | RUNNING inicial, victoria aliada a 1000 ms, máximo 6001 ticks |
| 10. Victoria en el límite | ALLY_VICTORY, 60 000 ms |

En los casos que usaron checkResult se comprobaron FINISHED, primer evento de inicio, último evento de finalización, resultado, tiempo esperado, un solo evento final y ningún evento posterior al tiempo esperado. No se comprobaron todos los componentes de cada evento.

El autor decidió no guardar la clase temporal. Main volvió al escenario 3 vs. 3 (armas de daño cero según la revisión local). No existe suite persistente ni JUnit. Esta revisión no volvió a ejecutar las pruebas.

## Pendientes

Consultar [[Casos pendientes]] y [[Pendientes técnicos del combate]].

**Fuente:** registros compartidos por el autor, batería temporal y código local revisado el 08/12/2026.

## Notas relacionadas

- [[Sistema de combate]]
- [[Formaciones automáticas]]
- [[Máquina de estados del combate]]
- [[Bloqueo de equipamiento]]
- [[Validaciones de armas]]

- [[Casos pendientes]]
- [[Sistema de eventos del combate]]
- [[Resultados y límite de combate]]
