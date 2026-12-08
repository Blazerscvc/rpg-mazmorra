package rpg.combat.events;

import rpg.combat.CombatResult;
import rpg.entities.Team;

public record CombatFinishedEvent(double time, CombatResult combatResult) implements CombatEvent{
}
