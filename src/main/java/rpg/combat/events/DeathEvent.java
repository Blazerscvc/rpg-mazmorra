package rpg.combat.events;

import rpg.entities.Combatant;

public record DeathEvent(double time, Combatant attacker, Combatant killed) implements CombatEvent {
}
