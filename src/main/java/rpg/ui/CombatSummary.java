package rpg.ui;

import rpg.combat.CombatResult;
import rpg.combat.events.CombatFinishedEvent;
import rpg.entities.Combatant;

import java.util.ArrayList;
import java.util.List;

public record CombatSummary(CombatResult result, double time, List<CombatantSummary> allies, List<CombatantSummary> enemies) {
    public CombatSummary {
        allies = List.copyOf(allies);
        enemies = List.copyOf(enemies);
    }

    public static CombatSummary from(CombatFinishedEvent event, List<Combatant> allies, List<Combatant> enemies) {
        List<CombatantSummary> allyFichas = new ArrayList<>();
        for (Combatant c : allies) {
            allyFichas.add(convertir(c));
        }
        List<CombatantSummary> enemiesFichas = new ArrayList<>();
        for (Combatant c : enemies) {
            enemiesFichas.add(convertir(c));
        }
        return new CombatSummary(event.combatResult(), event.time(), allyFichas, enemiesFichas);

    }

    private static CombatantSummary convertir(Combatant c) {
        return new CombatantSummary(c.getName(), c.getHealth(), c.getMaxHealth(), c.isAlive(), c.getEquippedWeapon().getName(), c.getEquippedWeapon().isBroken());
    }
}
