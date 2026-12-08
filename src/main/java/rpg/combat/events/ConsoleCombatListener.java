package rpg.combat.events;
import rpg.combat.CombatResult;
import  rpg.entities.Combatant;

public class ConsoleCombatListener implements CombatListener {
    @Override
    public void onEvent(CombatEvent event) {
        if (event instanceof AttackEvent attackEvent) {
            System.out.printf("[%.0f ms] %s ataca a %s: %.2f de daño.%n",
                    event.time(), attackEvent.attacker().getName(), attackEvent.target().getName(), attackEvent.damage());
        }

        else if (event instanceof CombatFinishedEvent combatFinishedEvent) {
            if (combatFinishedEvent.combatResult() == CombatResult.DRAW) {
                System.out.println("Se ha detenido la pelea.");
            } else {
                System.out.println("El ganador es el equipo: " + combatFinishedEvent.combatResult());
            }


        }

        else if (event instanceof DeathEvent deathEvent) {
            System.out.printf("[%.0f ms] %s ha asesinado a %s.%n",
                    event.time(),
                    deathEvent.attacker().getName(),
                    deathEvent.killed().getName());
        }

        else if (event instanceof WeaponBrokenEvent weaponBrokenEvent) {
            System.out.printf("[%.0f ms] %s ha roto su arma [%s] %n",
                    event.time(),
                    weaponBrokenEvent.weaponOwner().getName(),
                    weaponBrokenEvent.weapon().getName());
        }

        else if (event instanceof CombatStartedEvent startedEvent) {
            System.out.printf("[%.0f ms] ¡Comienza el combate!%n", event.time());

            System.out.println("\n=== ALIADOS ===");
            for (Combatant ally : startedEvent.allies()) {
                System.out.println(ally);
            }

            System.out.println("\n=== ENEMIGOS ===");
            for (Combatant enemy : startedEvent.enemies()) {
                System.out.println(enemy);
            }

            System.out.println("\n=== COMBATE ===");
        }
    }
}
