# Map y búsqueda por referencia

**Estado:** Concepto aplicado en la vista de combate.

`Map<K, V>` asocia claves con valores. `HashMap` es una implementación; se declara el campo como `Map<Combatant, CombatantCard>` y se instancia con `new HashMap<>()`. `put(clave, valor)` inserta o reemplaza y `get(clave)` devuelve el valor asociado o `null` si no existe; no lanza excepción por ausencia.

`Combatant` no sobrescribe `equals()` ni `hashCode()`, así que hereda la identidad de `Object`: dos objetos con el mismo nombre son claves distintas y la búsqueda encuentra la tarjeta solo si se usa la misma referencia. Por eso el listener puede buscar con `ataque.target()` o `muerte.killed()`: son referencias a los mismos objetos que se guardaron al crear las tarjetas.

El patrón es:

- `CombatStartedEvent`: crear tarjeta, `cards.put(combatant, card)` y añadir la tarjeta a la `VBox`.
- `AttackEvent` y `DeathEvent`: `cards.get(combatant)` y actualizar la tarjeta.
- Si `get()` devuelve `null`, `validCard()` lanza `IllegalStateException` para detectar pronto una tarjeta ausente.

El mapa conserva referencias a los combatientes y a las tarjetas durante el combate. Al reconstruir el combate se crearán objetos y listener nuevos.

**Fuente:** `rpg/ui/CombatViewListener.java`, `rpg/entities/Combatant.java`.

## Notas relacionadas

- [[Vista de combate JavaFX]]
- [[Fail-fast y validaciones]]
- [[Sistema de eventos del combate]]
- [[Conceptos de Java]]
