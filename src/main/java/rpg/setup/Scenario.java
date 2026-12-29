package rpg.setup;

import rpg.entities.Combatant;

import java.util.ArrayList;

public record Scenario(ArrayList<Combatant> allies, ArrayList<Combatant> enemies) {
    public Scenario {
        if (allies == null || allies.isEmpty() || enemies == null || enemies.isEmpty()) {
            throw new IllegalArgumentException("Formato no valido para ArrayList");
        }
    }
}
