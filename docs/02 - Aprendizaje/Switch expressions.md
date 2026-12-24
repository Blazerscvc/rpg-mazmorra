# Switch expressions

**Estado:** Concepto aplicado en la vista de combate.

Una expresión `switch` devuelve un valor y puede asignarse directamente a una variable. En el callback de finalización se usa sobre `CombatResult`:

```text
String resultText = switch (callback.combatResult()) {
    case ALLY_VICTORY -> "Victoria de los aliados!";
    case ENEMY_VICTORY -> "Derrota, Ganaron los enemigos";
    case DRAW -> "Empate";
};
```

- La forma con flecha `->` no tiene caída implícita al siguiente caso ni necesita `break`.
- Al ser `CombatResult` un enum, el compilador exige cubrir todas sus constantes; no hace falta `default` si están todas.
- El resultado se combina después con `String.format` para añadir la duración.

Esto es distinto del `if` con pattern matching `instanceof` que el listener usa para distinguir eventos. `switch` sobre tipos con patrones es otra función del lenguaje; aquí solo se usa sobre un enum.

**Fuente:** `rpg/ui/TableTest.java`, `rpg/combat/CombatResult.java`.

## Notas relacionadas

- [[Enumeraciones]]
- [[Formato de texto y toString]]
- [[Pattern matching con instanceof]]
- [[Callbacks y Consumer]]
- [[Conceptos de Java]]
