# Nodos y escena JavaFX

**Estado:** Concepto aplicado en la vista de combate.

Una aplicación JavaFX parte de una clase que extiende `Application` e implementa `start(Stage)`. `main()` llama a `launch(args)`; JavaFX crea el `Stage` principal y llama a `start()`. El `Stage` es la ventana; la `Scene` contiene el grafo de nodos y su raíz.

En la vista de combate:

- `BorderPane` es la raíz y coloca sus regiones con `setTop`, `setLeft`, `setRight` y `setBottom`.
- `VBox` apila hijos en vertical. Los `VBox` de equipos contienen las `CombatantCard`.
- `Label`, `Button` y `ProgressBar` son controles (nodos). `setText`, `setProgress` y `setDisable` cambian su estado.
- `getChildren()` devuelve la lista de hijos; `add` y `addAll` añaden nodos. Añadir una tarjeta a la caja la hace aparecer en la escena.
- `setOnAction` registra el handler que se ejecuta al pulsar un `Button`.
- `getStyleClass().add("ally-bar")` asocia clases CSS; `scene.getStylesheets().add(...)` carga la hoja en la escena.

La tarjeta no sustituye al modelo: guarda el `Combatant` y escribe en sus controles los valores que lee de él con `getName()`, `getHealth()`, etc. Los nodos se modifican desde el hilo de la aplicación JavaFX, que es donde se ejecutan los handlers de botones y los `KeyFrame` de un `Timeline`.

**Fuente:** `rpg/ui/TableTest.java`, `rpg/ui/CombatantCard.java`, `src/main/resources/styles.css`.

## Notas relacionadas

- [[Vista de combate JavaFX]]
- [[Timeline y KeyFrame]]
- [[Conceptos de Java]]
