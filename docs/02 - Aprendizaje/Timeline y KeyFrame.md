# Timeline y KeyFrame

**Estado:** Concepto aplicado en la vista de combate.

`Timeline` es una animación de JavaFX que ejecuta `KeyFrame` en momentos definidos por un `Duration`. En la vista de combate el `KeyFrame` dura `Duration.millis(200)` y su handler avanza el motor; no anima propiedades visuales.

- `setCycleCount(Animation.INDEFINITE)` repite el ciclo hasta que se llame a `stop()`.
- `play()` inicia el `Timeline`; `stop()` detiene la ejecución y evita frames posteriores.
- El `Timeline` se guarda en el campo `timeline` de `TableTest` para poder detenerlo desde el handler.
- `FRAME_DURATION_MS = 200` y `TICKS_PER_FRAME = 50` son constantes de la escala: cada paso real de 200 ms solicita hasta 50 ticks de 10 ms simulados (500 ms simulados por paso). El motor no espera: su tiempo es simulado.

Dentro del handler del `KeyFrame`:

1. Un bucle llama a `engine.advanceTick()` mientras el estado sea `RUNNING` y no se superen 50 iteraciones. La condición por estado es imprescindible: después de `FINISHED`, `advanceTick()` lanza `IllegalStateException`.
2. Al salir del bucle, si el estado es `FINISHED`, se llama a `timeline.stop()`.

El callback de `CombatFinishedEvent` se ejecuta dentro de uno de los `advanceTick()` del bucle, cuando el handler aún no ha salido del bucle. Por eso el callback solo pinta el banner y la parada del `Timeline` se hace en el handler, después del bucle.

**Fuente:** `rpg/ui/TableTest.java`, `rpg/combat/CombatEngine.java`.

## Notas relacionadas

- [[Vista de combate JavaFX]]
- [[Reloj de simulación]]
- [[Constantes static y final]]
- [[Callbacks y Consumer]]
- [[Nodos y escena JavaFX]]
- [[Conceptos de Java]]
