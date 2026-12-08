# Desgaste al atacar

**Estado:** Implementado y verificado en combates con fragmentación de ambos equipos.

`Combatant.attack()` obtiene el daño del arma, aplica `target.doDamage(totalDamage)` y después llama a `equippedWeapon.reduceDurability(1)`. Si aplicar daño lanza una excepción, no se ejecuta esa reducción. Weapon limita durabilidad a cero; un desgaste finito conserva durabilidad infinita. El ataque que agota la durabilidad utiliza el daño previo; el siguiente utiliza el 10 %. El motor compara isBroken() antes y después para emitir WeaponBrokenEvent en la transición. El desgaste ocurre incluso con daño cero.

## Notas relacionadas

- [[Durabilidad y reparación]]
- [[Fragmentación de armas]]
- [[Sistema de armas]]
- [[Sistema de eventos del combate]]
- [[Pruebas de combate]]
