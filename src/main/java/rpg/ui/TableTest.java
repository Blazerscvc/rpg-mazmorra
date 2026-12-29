package rpg.ui;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;
import rpg.combat.CombatEngine;
import rpg.combat.CombatState;
import rpg.entities.Combatant;

import rpg.setup.Scenario;
import rpg.setup.ScenarioFactory;

import java.util.ArrayList;

public class TableTest extends Application {
    // Constantes para controlar la velocidad de la simulación en un solo lugar
    private static final int FRAME_DURATION_MS = 200;
    private static final int TICKS_PER_FRAME = 50;

    private Timeline timeline;
    private CombatSummary combatSummary;

    @Override
    public void start(Stage primaryStage) throws Exception {

        Scenario scenario = ScenarioFactory.createDefault();
        ArrayList<Combatant> allies = scenario.allies();
        ArrayList<Combatant> enemies = scenario.enemies();

        VBox alliesBox = new VBox(10);
        VBox enemiesBox = new VBox(10);
        alliesBox.getStyleClass().add("ally-bar");
        enemiesBox.getStyleClass().add("enemy-bar");

        Button startCombat = new Button("Iniciar Combate");
        Button resultsButton = new Button("Ver resultados");
        resultsButton.setDisable(true);
        Label upperMainText = new Label("RPG Mazmorra - Combate");

        CombatEngine engine = new CombatEngine(allies, enemies);

        Label banner = new Label();
        VBox bottomBox = new VBox(8, banner, startCombat, resultsButton);


        CombatViewListener combatViewListener = new CombatViewListener(alliesBox, enemiesBox, callback -> {
            String resultText = switch (callback.combatResult()) {
                case ALLY_VICTORY -> "Victoria de los aliados!";
                case ENEMY_VICTORY -> "Derrota, Ganaron los enemigos";
                case DRAW -> "Empate";
            };

            double seconds = callback.time() / 1000.0;
            banner.setText(String.format("%s (Duración: %.1f s)", resultText, seconds));
            combatSummary = CombatSummary.from(callback, allies, enemies);
            resultsButton.setDisable(false);
        });

        BorderPane root = new BorderPane();
        root.setPadding(new Insets(20));
        root.setTop(upperMainText);
        root.setBottom(bottomBox);
        root.setLeft(alliesBox);
        root.setRight(enemiesBox);

        engine.setCombatListener(combatViewListener);
        engine.initCombat();


        startCombat.setOnAction(event -> {
            startCombat.setDisable(true);

            KeyFrame frame = new KeyFrame(Duration.millis(FRAME_DURATION_MS), e -> {
                for (int i = 0; i < TICKS_PER_FRAME && engine.getState() == CombatState.RUNNING; i++) {
                    engine.advanceTick();
                }

                if (engine.getState() == CombatState.FINISHED) {
                    timeline.stop();
                }
            });

            timeline = new Timeline(frame);
            timeline.setCycleCount(Animation.INDEFINITE);
            timeline.play();
        });

        Scene scene = new Scene(root, 800, 600);
        scene.getStylesheets().add(getClass().getResource("/styles.css").toExternalForm());
        resultsButton.setOnAction(event -> {
            ResultsView resultsView = new ResultsView(combatSummary, () -> scene.setRoot(root));
            scene.setRoot(resultsView);
        });
        primaryStage.setTitle("RPG Mazmorra");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}