package rpg.ui;

import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.VBox;
import rpg.entities.Combatant;
import rpg.items.Weapon;

import static rpg.items.TypeWeapon.*;

public class CombatantCard extends VBox {
    private final Combatant combatant;
    private final Label nameLabel;
    private final Label healthIndicator;
    private final ProgressBar healthBar;
    private final Label weaponLabel;

    public CombatantCard(Combatant combatant) {
        super(6);
        this.combatant = combatant;
        nameLabel =  new Label(combatant.getName());
        weaponLabel = new Label();
        healthIndicator = new Label();
        healthBar = new ProgressBar();
        super.getChildren().addAll(nameLabel, weaponLabel, healthIndicator, healthBar);
        updateHealth();
        updateWeapon();
    }

    public void updateHealth() {
        double progress = combatant.getHealth() / combatant.getMaxHealth();
        healthBar.setProgress(progress);

        healthIndicator.setText(String.format("%.1f / %.1f HP",
                combatant.getHealth(),
                combatant.getMaxHealth()));

        if(!combatant.isAlive()) {
            nameLabel.setText(combatant.getName()+ " (Caido)");
            super.setOpacity(0.5);
        } else {
            nameLabel.setText(combatant.getName());
            super.setOpacity(1.0);
        }
    }

    public void updateWeapon() {
        Weapon weapon = combatant.getEquippedWeapon();
        String icono = switch (weapon.getType()) {
            case PHYSICAL -> icono = "⚔️";
            case STAFF -> icono = "🔮";
            case RANGED -> icono = "🏹";
        };
        weaponLabel.setText(icono + " "+ combatant.getEquippedWeapon().getName());
    }
}
