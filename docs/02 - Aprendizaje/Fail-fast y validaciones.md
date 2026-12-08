# Fail-fast y validaciones

**Estado:** Concepto aplicado.

Detectar entradas inválidas cerca de su origen impide propagar estados incorrectos. Weapon valida su constructor y lanza IllegalArgumentException si un argumento obligatorio es incorrecto. validateType() ya rechaza null. CombatEngine usa IllegalStateException para llamadas fuera de estado o inicio con algún equipo sin supervivientes. La validación precede al try y conserva READY. El empate temporal es un resultado válido, no un error. No todas las operaciones necesitan lanzar excepciones: algunas reglas retornan sin modificar el objeto.

**Fuente:** `rpg/items/Weapon.java; rpg/combat/CombatEngine.java`.

## Notas relacionadas

- [[Validaciones de armas]]
- [[Máquina de estados del combate]]
- [[Conceptos de Java]]
