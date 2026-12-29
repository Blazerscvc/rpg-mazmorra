package rpg.setup;

import rpg.entities.Combatant;
import rpg.entities.Team;
import rpg.items.TypeWeapon;
import rpg.items.Weapon;

import java.util.ArrayList;

public final class ScenarioFactory {

    private ScenarioFactory() {

    }

    public static Scenario createDefault() {
        // EQUIPO ALIADO
        Combatant warrior = new Combatant("Warrior", 150, 30, 25, 100, 1.2, 50, Team.ALLY);
        Combatant archer = new Combatant("Archer", 95, 50, 95, 40, 1.8, 20, Team.ALLY);
        Combatant mage = new Combatant("Mage", 75, 130, 40, 15, 1.0, 15, Team.ALLY);

        // EQUIPO ENEMIGO
        Combatant bandit = new Combatant("Bandit", 130, 20, 35, 70, 1.3, 40, Team.ENEMY);
        Combatant hunter = new Combatant("Hunter", 90, 40, 80, 35, 1.7, 15, Team.ENEMY);
        Combatant sorcerer = new Combatant("Sorcerer", 80, 120, 30, 15, 1.1, 10, Team.ENEMY);


        // ARMAS ALIADAS
        Weapon ironSword = new Weapon("Iron Sword", 5, 100, 60, TypeWeapon.PHYSICAL);
        Weapon longBow = new Weapon("Long Bow", 6, 3, 20, TypeWeapon.RANGED);
        Weapon magicStaff = new Weapon("Magic Staff", 5, 100, 10, TypeWeapon.STAFF);


        // ARMAS ENEMIGAS
        Weapon battleAxe = new Weapon("Battle Axe", 6, 100, 45, TypeWeapon.PHYSICAL);
        Weapon crossbow = new Weapon("Crossbow", 6, 100, 25, TypeWeapon.RANGED);
        Weapon cursedStaff = new Weapon("Cursed Staff", 5, 100, 10, TypeWeapon.STAFF);

        //EQUIPAMIENTO
        warrior.equipWeapon(ironSword);
        archer.equipWeapon(longBow);
        mage.equipWeapon(magicStaff);

        bandit.equipWeapon(battleAxe);
        hunter.equipWeapon(crossbow);
        sorcerer.equipWeapon(cursedStaff);

        ArrayList<Combatant> allies = new ArrayList<>();
        ArrayList<Combatant> enemies = new ArrayList<>();

        allies.add(warrior);
        enemies.add(bandit);
        allies.add(archer);
        enemies.add(hunter);
        allies.add(mage);
        enemies.add(sorcerer);

        return new Scenario(allies, enemies);
    }

}
