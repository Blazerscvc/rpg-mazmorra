package rpg.combat.events;

import rpg.entities.Combatant;
import rpg.items.Weapon;

public record WeaponBrokenEvent(double time, Combatant weaponOwner, Weapon weapon) implements CombatEvent {
}
