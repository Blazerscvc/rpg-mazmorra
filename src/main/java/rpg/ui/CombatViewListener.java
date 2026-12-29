package rpg.ui;

import javafx.scene.layout.VBox;
import rpg.combat.events.*;
import rpg.entities.Combatant;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

public class CombatViewListener implements CombatListener {
    private final Map<Combatant, CombatantCard> cards = new HashMap<>();
    private final VBox alliesBox;
    private final VBox enemiesBox;
    private final Consumer<CombatFinishedEvent> onFinished;


     public CombatViewListener(VBox alliesBox, VBox enemiesBox, Consumer<CombatFinishedEvent> onFinished) {
         this.alliesBox = alliesBox;
         this.enemiesBox = enemiesBox;
         this.onFinished = onFinished;
     }

     private void addCards(ArrayList<Combatant> team, VBox boxTeam) {
         for(Combatant c : team) {
             CombatantCard card = new CombatantCard(c);
             cards.put(c, card);
             boxTeam.getChildren().add(card);
         }
     }

     private void validCard(CombatantCard card) {
         if(card == null) {
             throw new IllegalStateException("no se ha encontrado el card solicitado");
         }
     }

    @Override
    public void onEvent(CombatEvent event) {
         if (event instanceof CombatStartedEvent empezado) {
             addCards(empezado.allies(), alliesBox);
             addCards(empezado.enemies(), enemiesBox);
         } else if (event instanceof AttackEvent ataque) {
             CombatantCard card = cards.get(ataque.target());
             validCard(card);
             card.updateHealth();
         } else if (event instanceof DeathEvent muerte) {
             CombatantCard card = cards.get(muerte.killed());
             validCard(card);
             card.updateHealth();
         } else if (event instanceof CombatFinishedEvent finalizado) {
             onFinished.accept(finalizado);
         } else if (event instanceof WeaponBrokenEvent rotura) {
             CombatantCard card = cards.get(rotura.weaponOwner());
             validCard(card);
             card.updateWeapon();
         }
    }
}
