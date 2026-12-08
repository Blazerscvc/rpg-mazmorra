# Leyes de De Morgan

**Estado:** Concepto aplicado.

Negar una conjunción equivale a combinar las negaciones con OR: `!(A && B)` equivale a `!A || !B`. En advanceTick(), se finaliza cuando `!combatantsTeamAlive(allies) || !combatantsTeamAlive(enemies)`. Esto expresa que basta con que uno de los equipos no tenga supervivientes. La misma condición invalida la inicialización. El límite temporal se agrega con || al finalizar; cada victoria requiere un equipo vivo && el otro no, y DRAW requiere ambos vivos && tiempo límite.

## Notas relacionadas

- [[Máquina de estados del combate]]
- [[Ciclo de vida del combate]]
- [[Conceptos de Java]]
