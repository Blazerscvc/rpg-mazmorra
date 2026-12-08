# Records en Java

Un record genera constructor canónico, accesores con nombre de componente, equals(), hashCode() y toString(). Puede implementar interfaces.

Ejemplo actual:

```java
public record DeathEvent(double time, Combatant attacker, Combatant killed)
        implements CombatEvent {}
```

Se consulta time() o attacker(), no getAttacker(). Los componentes son finales pero un Combatant referenciado sigue siendo mutable. No implica inmutabilidad profunda ni copia defensiva de listas.

Relacionado: [[Sistema de eventos del combate]], [[Interfaces y listeners]], [[Encapsulación]], [[Conceptos de Java]].
