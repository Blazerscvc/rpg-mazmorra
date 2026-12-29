# Records en Java

Un record genera constructor canónico, accesores con nombre de componente, equals(), hashCode() y toString(). Puede implementar interfaces.

Ejemplo actual:

```java
public record DeathEvent(double time, Combatant attacker, Combatant killed)
        implements CombatEvent {}
```

Se consulta time() o attacker(), no getAttacker(). Los componentes son finales pero un Combatant referenciado sigue siendo mutable. No implica inmutabilidad profunda ni copia defensiva de listas.

## Validador en un record

Un record admite un **constructor compacto** para validar:

```java
public record Scenario(ArrayList<Combatant> allies, ArrayList<Combatant> enemies) {
    public Scenario {
        if (allies == null || allies.isEmpty() || enemies == null || enemies.isEmpty()) {
            throw new IllegalArgumentException("...");
        }
    }
}
```

La cabecera es `public Scenario {` sin lista de parámetros; se validan los parámetros y no se escribe `this.allies = allies`, porque el compilador asigna los campos al final. Aun así, los campos son referencias finales a listas mutables: `CombatEngine` puede ordenarlas en el sitio. Ejemplo actual en `rpg.setup.Scenario`.

## Constructor compacto para copiar listas y métodos estáticos

Un record también puede llevar métodos estáticos (factorías) además de los generados. Ejemplo actual en `rpg.ui.CombatSummary`:

- Componentes: `result`, `time`, `allies`, `enemies` (`List<CombatantSummary>`).
- Constructor compacto `public CombatSummary { allies = List.copyOf(allies); enemies = List.copyOf(enemies); }`: guarda copias inmutables; la lista original puede cambiar sin afectar al informe. `List.copyOf` copia la lista (estructura), no los elementos, que se comparten porque `CombatantSummary` es inmutable.
- `public static CombatSummary from(...)`: factoría que recorre los `Combatant` y crea un `CombatantSummary` por cada uno con `resumir(Combatant)`; el constructor se encarga de las copias.
- En un record **no** se puede declarar un constructor sin parámetros suelto (`public CombatSummary() {}` no compila): o es el compacto/canónico o un alternativo que delegue con `this(...)`.
- Un `record` con constructor compacto y métodos estáticos sigue siendo un record.

Relacionado: [[Sistema de eventos del combate]], [[Interfaces y listeners]], [[Encapsulación]], [[Conceptos de Java]], [[Vista de combate JavaFX]].
