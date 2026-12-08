package rpg.combat.events;

import rpg.entities.Combatant;

public record AttackEvent (double time, Combatant attacker, Combatant target, double damage) implements CombatEvent {
}