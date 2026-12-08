package rpg.combat.events;

import rpg.entities.Combatant;

import java.util.ArrayList;

public record CombatStartedEvent(double time, ArrayList<Combatant> allies, ArrayList<Combatant> enemies) implements CombatEvent {
}
