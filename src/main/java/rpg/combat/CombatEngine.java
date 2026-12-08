package rpg.combat;

import rpg.combat.events.*;
import rpg.entities.Combatant;
import rpg.items.TypeWeapon;
import rpg.items.Weapon;

import java.util.Comparator;
import java.util.ArrayList;

public class CombatEngine {
    private CombatState state = CombatState.READY; //Se define por predeterminado Enum READY
    private ArrayList<Combatant> allies; //Array de Team ALLY
    private ArrayList<Combatant> enemies; // Array de Team ENEMY
    private static final int TICK_DURATION = 10;
    private double currentTime = 0;
    private CombatListener combatListener;
    private static final double TIME_LIMIT = 60000;

    public CombatEngine(ArrayList<Combatant> allies, ArrayList<Combatant> enemies) {
        this.allies = allies;
        this.enemies = enemies;
    }

    public void startCombat() { //PASO 1 al iniciar un combate
        initCombat();
        while(getState() == CombatState.RUNNING) { advanceTick(); }
    }

    public CombatState getState() {
        return state;
    }

    public void initCombat() { //Valida si hay algun combate listo, Reset time/Attack times/CombatState, Ordena segun arma (getFormationPriority) - Modifica State a RUNNING
        if(state != CombatState.READY) {
            throw new IllegalStateException("El combate solo puede iniciarse en estado READY.");
        } else if (!combatantsTeamAlive(allies) || !combatantsTeamAlive(enemies)) {
            throw new IllegalStateException("Ambos equipos deben tener al menos un combatiente vivo.");
        }
        try {
            currentTime = 0;
            allies.sort(Comparator.comparingInt(character -> getFormationPriority(character)));
            enemies.sort(Comparator.comparingInt(character -> getFormationPriority(character)));

            resetTeamAttackTimes(allies);
            resetTeamAttackTimes(enemies);

            setTeamCombatState(allies, true);
            setTeamCombatState(enemies, true);

            state = CombatState.RUNNING;
            notifyCombatStarted(currentTime, allies, enemies);
        } catch (RuntimeException e) {
            finishCombat();
            throw e;
        }
    }

    public void advanceTick() {
        if(getState() != CombatState.RUNNING) {
            throw new IllegalStateException("No hay ningun combate en ejecucion.");
        }
        try {
            processTick(currentTime);
            if(!combatantsTeamAlive(allies) || !combatantsTeamAlive(enemies) || currentTime >= TIME_LIMIT) {
                finishCombat();
                announceWinner();
            } else {
                currentTime += TICK_DURATION;
            }
        } catch (RuntimeException e) {
            finishCombat();
            throw e;
        }
    }

    private void finishCombat() {
        setTeamCombatState(allies, false);
        setTeamCombatState(enemies, false);

        state = CombatState.FINISHED;
    }

    private void processTick(double time) { //HERE FIGTH MADRAZOS PVP ESTA WEA
        processTeamAttacks(time, enemies, allies);
        processTeamAttacks(time, allies, enemies);
    }

    private boolean combatantsTeamAlive(ArrayList<Combatant> team) {
        for (Combatant character : team) {
            if (character.isAlive()){
                return  true;
            }
        }
        return false;
    }

    private Combatant findLivingTarget(ArrayList<Combatant> team) {
        for (Combatant character : team) {
            if (character.isAlive()) {
                return  character;
            }
        }
        return null;
    }

    private void setTeamCombatState(ArrayList<Combatant> team, boolean inCombat) {
        for(Combatant character : team) {
            character.setInCombat(inCombat);
        }
    }

    public void setCombatListener(CombatListener combatListener) {
        this.combatListener = combatListener;
    }

    private int getFormationPriority(Combatant character) {
        if (character.getEquippedWeapon().getType() == TypeWeapon.PHYSICAL) {
            return 0;
        } else if (character.getEquippedWeapon().getType() == TypeWeapon.RANGED) {
            return 1;
        } else if (character.getEquippedWeapon().getType() == TypeWeapon.STAFF) {
            return 2;
        }
        throw new IllegalStateException("Tipo de arma no reconocida.");
    }

    private void resetTeamAttackTimes(ArrayList<Combatant> team) {
        for (Combatant character : team) {
            character.resetAttackTime();
        }
    }

    private void processTeamAttacks(double time, ArrayList<Combatant> attackers, ArrayList<Combatant> targets) {
        for (Combatant combatant : attackers) {
            if(combatant.isAlive() && combatant.canAttack(time)) {
                Combatant target = findLivingTarget(targets); //Locate Target
                if(target == null) { //if NO VALID TARGET
                    continue;
                }
                boolean wasWeaponBroken = combatant.getEquippedWeapon().isBroken();
                double attack = combatant.attack(target); //Attack Target
                combatant.scheduleNextAttack();
                notifyAttack(time, combatant, target, attack);
                if (wasWeaponBroken != combatant.getEquippedWeapon().isBroken()) {
                    notifyBrokenWeapon(time, combatant, combatant.getEquippedWeapon());
                }
                if (!target.isAlive()) {
                    notifyDeath(time, combatant, target);
                }
            }
        }
    }

    private void notifyCombat(CombatEvent combatEvent) {
        if(combatListener != null) {
            combatListener.onEvent(combatEvent);
        }
    }

    private void notifyCombatStarted(double time, ArrayList<Combatant> allies, ArrayList<Combatant> enemies) {
        CombatStartedEvent combatStartedEvent = new CombatStartedEvent(time, allies, enemies);
        notifyCombat(combatStartedEvent);
    }

    private void notifyAttack(double time, Combatant attacker, Combatant target, double damage) {
        AttackEvent attackEvent = new AttackEvent(time, attacker, target, damage);
        notifyCombat(attackEvent);
    }

    private void notifyBrokenWeapon(double time, Combatant weaponOwner, Weapon weapon) {
        WeaponBrokenEvent weaponBrokenEvent = new WeaponBrokenEvent(time, weaponOwner, weapon);
        notifyCombat(weaponBrokenEvent);
    }

    private void notifyDeath(double time, Combatant atacker, Combatant killed) {
        DeathEvent deathEvent = new DeathEvent(time, atacker, killed);
        notifyCombat(deathEvent);
    }

    private void announceWinner() {
        if (combatantsTeamAlive(enemies) && !combatantsTeamAlive(allies)){
            CombatFinishedEvent combatFinishedEvent = new CombatFinishedEvent(currentTime, CombatResult.ENEMY_VICTORY);
            notifyCombat(combatFinishedEvent);
        } else if (combatantsTeamAlive(allies) && !combatantsTeamAlive(enemies)) {
            CombatFinishedEvent combatFinishedEvent = new CombatFinishedEvent(currentTime, CombatResult.ALLY_VICTORY);
            notifyCombat(combatFinishedEvent);
            
        } else if (combatantsTeamAlive(enemies) && combatantsTeamAlive(allies) && currentTime >= TIME_LIMIT) {
            CombatFinishedEvent combatFinishedEvent = new CombatFinishedEvent(currentTime, CombatResult.DRAW);
            notifyCombat(combatFinishedEvent);
        } else {
            throw new IllegalStateException("Insuficiente parametros para definir un ganador");
        }
    }
}
