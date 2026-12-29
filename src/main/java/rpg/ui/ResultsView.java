package rpg.ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.util.List;

public class ResultsView extends BorderPane {

    public ResultsView(CombatSummary summary, Runnable onBack) {
        setPadding(new Insets(16));

        Label titulo = new Label("Resultados");
        Label resultado = new Label(switch (summary.result()) {
            case ALLY_VICTORY -> "Victoria de los aliados.";
            case ENEMY_VICTORY -> "Derrota, los enemigos han vencido.";
            case DRAW -> "Empate.";
        });


        Label duracion = new Label(String.format("Duración: %.1f s", summary.time() / 1000.0));

        HBox equipos = new HBox(24,
                teamColumn("Aliados", summary.allies()),
                teamColumn("Enemigos", summary.enemies())
        );
        equipos.setAlignment(Pos.CENTER);

        VBox contenido = new VBox(12, titulo, resultado, duracion, equipos);
        contenido.setAlignment(Pos.CENTER);

        Button back = new Button("Volver al combate");
        back.setOnAction(e -> {
            if (onBack != null) {
                onBack.run();
            }
        });

        BorderPane.setAlignment(back, Pos.CENTER);
        BorderPane.setMargin(back, new Insets(12, 0, 0, 0));

        setCenter(contenido);
        setBottom(back);
    }

    private VBox teamColumn(String title, List<CombatantSummary> team) {
        VBox columna = new VBox(4);
        columna.getChildren().add(new Label(title));

        for (CombatantSummary ficha : team) {
            String texto = String.format("%s — %.1f / %.1f HP — %s — %s",
                    ficha.name(),
                    ficha.health(),
                    ficha.maxHealth(),
                    ficha.alive() ? "Vivo" : "Caído",
                    ficha.weaponName());
            columna.getChildren().add(new Label(texto));
        }

        return columna;
    }
}
