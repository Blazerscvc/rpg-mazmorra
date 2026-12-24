# Callbacks y Consumer

**Estado:** Concepto aplicado en la vista de combate.

`Consumer<T>` es una interfaz funcional de `java.util.function`: declara `accept(T)` con retorno `void`. Se puede crear con una lambda que recibe un valor y no devuelve nada. `CombatViewListener` guarda `Consumer<CombatFinishedEvent> onFinished`, que `TableTest` le pasa como lambda para actualizar el `banner`.

La lambda captura `banner` (referencia efectivamente final) y construye el texto de resultado y duración. El listener no conoce el `Label` ni decide el formato; solo llama a `onFinished.accept(evento)` cuando llega `CombatFinishedEvent`. Es un callback especializado dentro de un listener general:

- `CombatListener.onEvent()` recibe los cinco tipos de evento.
- `Consumer<CombatFinishedEvent>` recibe solo el evento final, cuando ya está identificado.

La llamada es síncrona: `accept()` termina antes de que `onEvent()` vuelva, y `onEvent()` termina antes de que `advanceTick()` continúe. Si el callback lanza una excepción, se propaga por la cadena del motor. Por eso el callback solo modifica el texto del banner y no intenta detener el `Timeline`; la parada corresponde al handler del `KeyFrame`.

**Fuente:** `rpg/ui/CombatViewListener.java`, `rpg/ui/TableTest.java`.

## Notas relacionadas

- [[Interfaces y listeners]]
- [[Referencias a métodos y pruebas]]
- [[Timeline y KeyFrame]]
- [[Vista de combate JavaFX]]
- [[Conceptos de Java]]
