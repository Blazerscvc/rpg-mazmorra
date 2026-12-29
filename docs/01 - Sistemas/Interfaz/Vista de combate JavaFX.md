# Vista de combate JavaFX

**Estado:** Implementada y conectada a `CombatEngine` (24/12/2026). El escenario 3 vs. 3 vive en `rpg.setup.ScenarioFactory`, las tarjetas muestran icono y nombre del arma con actualización al romperse, y el informe `CombatSummary` con vista de resultados opcional está implementado (29/12/2026). Pendiente: reinicio.

`rpg.ui` es la capa de presentación JavaFX 25 del combate. No contiene reglas de combate: solicita avances al motor y representa el estado que el motor notifica mediante eventos. El motor no importa JavaFX.

## Componentes

| Clase | Responsabilidad actual |
|---|---|
| `TableTest` | Pide el escenario a `ScenarioFactory` y construye la escena; crea el motor y el listener; registra el listener y llama a `initCombat()`; el botón Iniciar arranca el `Timeline`; al terminar crea el `CombatSummary` y habilita **Ver resultados**; cambia el root de la escena a `ResultsView` y de vuelta. |
| `CombatViewListener` | Implementa `CombatListener`. Crea las tarjetas al recibir `CombatStartedEvent`, actualiza su salud en `AttackEvent` y `DeathEvent`, actualiza el arma en `WeaponBrokenEvent` y avisa al terminar mediante un callback. |
| `CombatantCard` | `VBox` con nombre, arma (icono por `TypeWeapon` y nombre), HP numérico y barra de vida. Refleja el estado del `Combatant` referenciado; al morir atenúa la tarjeta y la marca. |
| `CombatSummary` / `CombatantSummary` | Records en `rpg.ui` que forman el snapshot del combate: resultado, tiempo y dos listas inmutables de fichas con nombre, vida final/máxima, vivo, arma y rotura. `CombatSummary.from(...)` lo construye desde el evento y las listas de combatientes. |
| `ResultsView` | `BorderPane` propio con título, resultado, duración en segundos, dos columnas de fichas y botón **Volver al combate** que ejecuta un `Runnable`. |
| `styles.css` | Estilos mínimos: acento azul para `ally-bar` y rojo para `enemy-bar`. El resto de estilos visuales está pendiente. |

## Arranque y construcción de la escena

1. `TableTest.start()` llama a `ScenarioFactory.createDefault()` y obtiene un `Scenario` con las listas `allies` y `enemies` ya construidas (ver más abajo).
2. Crea las cajas vacías `alliesBox` y `enemiesBox` con clases `ally-bar` y `enemy-bar`. Las cajas pertenecen a la vista; no salen de las listas del modelo.
3. Crea `CombatEngine` con referencias a esas mismas listas y `CombatViewListener` con ambas cajas y un callback `Consumer<CombatFinishedEvent>` que actualizará el banner.
4. Llama a `engine.setCombatListener(combatViewListener)` y después a `engine.initCombat()` antes de mostrar la ventana (opción A). El motor ordena las listas por formación, reinicia tiempos de ataque, marca a los combatientes en combate, pasa a `RUNNING` y emite `CombatStartedEvent`.
5. El listener recibe el evento de forma síncrona y crea una `CombatantCard` por combatiente en las cajas correspondientes. Las tarjetas ya se ven, ordenadas por formación, antes de pulsar Iniciar.
6. La escena es un `BorderPane`: título arriba, equipos a izquierda y derecha, y abajo un `VBox` con el banner y el botón **Iniciar Combate**. Se carga `/styles.css` en la escena.

## Reproducción y banner

- Al pulsar **Iniciar Combate**, el botón se deshabilita creando el `Timeline`, con `KeyFrame` de `FRAME_DURATION_MS = 200` ms, `setCycleCount(Animation.INDEFINITE)` y `play()`.
- En cada paso se ejecuta un bucle de hasta `TICKS_PER_FRAME = 50` iteraciones que llama a `engine.advanceTick()` solo mientras el estado siga en `RUNNING`. La condición evita avanzar ticks después de que el combate haya terminado.
- Cada `advanceTick()` emite sus eventos de forma síncrona. El listener actualiza las tarjetas en ese mismo momento; no se guardan eventos para leerlos después.
- Después del bucle, si el estado es `FINISHED`, el handler del `KeyFrame` detiene el `Timeline`. El callback de finalización no decide ni para la animación.
- El callback de finalización solo cambia el texto del banner a partir de `CombatFinishedEvent.combatResult()` y `time()`: muestra victoria aliada, victoria enemiga o empate, con la duración simulada en segundos con un decimal. El formato usa la configuración regional del sistema (en español, coma decimal).
- La escala está en las dos constantes de `TableTest`; 50 ticks × 10 ms simulados por tick = 500 ms simulados cada 200 ms reales.

## Eventos y tarjetas

| Evento | Respuesta de `CombatViewListener` |
|---|---|
| `CombatStartedEvent` | Recorre las listas ya ordenadas y crea una tarjeta por combatiente; las guarda en `Map<Combatant, CombatantCard>` y las añade a la `VBox` que corresponde. |
| `AttackEvent` | Busca la tarjeta del objetivo y llama a `updateHealth()`. |
| `DeathEvent` | Busca la tarjeta del derrotado, valida que exista y llama a `updateHealth()`. |
| `WeaponBrokenEvent` | Busca la tarjeta de `weaponOwner()`, valida que exista y llama a `updateWeapon()`; el nombre pasa a `Shard of ...`. |
| `CombatFinishedEvent` | Ejecuta el callback `Consumer<CombatFinishedEvent>`: actualiza el banner, construye el `CombatSummary` y habilita **Ver resultados**. |

- El mapa usa la identidad de los objetos `Combatant` como clave, porque no sobrescriben `equals()` ni `hashCode()`. El mapa se llena al empezar y se consulta con las referencias que traen los eventos.
- `validCard()` lanza `IllegalStateException` si se busca una tarjeta inexistente.
- `CombatantCard.updateHealth()` calcula el progreso como salud/máxima, actualiza la barra y el texto `%.1f / %.1f HP`. Si el combatiente está vivo, restaura su nombre y la opacidad 1.0; si no, pone la tarjeta completa a opacidad 0.5 y añade el sufijo `(Caido)` al nombre. La marca textual evita depender solo del color.
- `CombatantCard.updateWeapon()` compone en un solo `Label` el icono y `getEquippedWeapon().getName()`. Se llama en el constructor y desde `WeaponBrokenEvent`. El icono se elige con una `switch` expression sobre `TypeWeapon`: `PHYSICAL` → `⚔️`, `RANGED` → `🏹`, `STAFF` → `🔮`. No depende de la salud, así que la marca de caído no lo pisa.
- La tarjeta conserva una referencia al `Combatant`; los valores de salud se leen de ese objeto cuando cambia el evento. Es seguro porque el consumo es inmediato.

## Iconos y nombre del arma (29/12/2026)

- Se muestra icono y nombre en un único `Label` dentro de la tarjeta, colocado entre el nombre y el HP.
- La representación es texto/emoji, sin recursos externos; el mapeo tipo → icono vive en `CombatantCard`, no en `TypeWeapon`.
- `Fists` (tipo `PHYSICAL`) muestra el icono físico y el nombre `Fists`; las armas especiales muestran el icono de su tipo y su propio nombre. No se distingue por icono.
- El estado de rotura se refleja en el texto gracias a `Weapon.getName()` (`Shard of ...`); no hay icono ni indicador aparte de rotura.
- Verificado por el autor en ejecución: se ven icono y nombre del arma, y al romperse el `Long Bow` aparece `Shard of Long Bow`.

## Límites actuales

- Prueba visual del escenario 3 vs. 3 reportada por el autor (icono, nombre y rotura del arco); falta probar el orden de formación con las altas invertidas en la fábrica y varias ejecuciones seguidas.
- **Ver resultados** y **Volver al combate** implementados con `scene.setRoot(...)`; la vista mínima de resultados se probó en ejecución y la versión con columnas quedó compilada pendiente de comprobación visual final.
- No hay botón **Reiniciar**; tras terminar, Iniciar permanece deshabilitado hasta cerrar la aplicación.
- No hay registro completo durante el combate en el MVP; solo el banner de resultado y el informe final.
- `Fists` y armas especiales no tienen icono propio. El texto de caído sigue siendo `(Caido)` sin tilde en la tarjeta (`ResultsView` usa "Caído").
- Ver [[Casos pendientes]].

Detalle de alcance y decisiones: [[Interfaz del MVP]]. Deuda y decisiones abiertas: [[Pendientes técnicos de la interfaz]].

## Fuente única del escenario (29/12/2026)

- Paquete `rpg.setup`, independiente de JavaFX y del motor.
- `Scenario` es un `record Scenario(ArrayList<Combatant> allies, ArrayList<Combatant> enemies)` con constructor compacto que rechaza listas `null` o vacías con `IllegalArgumentException`. Los campos son finales, pero las listas siguen siendo mutables porque `CombatEngine` las ordena en el sitio.
- `ScenarioFactory` es `final`, con constructor `private` y método estático `createDefault()` que crea en cada llamada 6 `Combatant` y 6 `Weapon` nuevos (una por combatiente), los equipa y devuelve el `Scenario`.
- Escenario por defecto: aliados Warrior (Iron Sword, `PHYSICAL`), Archer (Long Bow, `RANGED`) y Mage (Magic Staff, `STAFF`); enemigos Bandit (Battle Axe, `PHYSICAL`), Hunter (Crossbow, `RANGED`) y Sorcerer (Cursed Staff, `STAFF`). Daño de armas 5–6 y durabilidad 100.
- Se eligió la opción A: la fuente devuelve solo los equipos; `TableTest` sigue creando el motor, el listener y la escena. Así la fuente sirve también para consola, resultados y reinicio.

## Informe y vista de resultados (29/12/2026)

- Al recibir `CombatFinishedEvent`, el callback de `TableTest` construye `CombatSummary.from(evento, allies, enemies)`, lo guarda en el campo `combatSummary` y habilita el botón **Ver resultados**, que empieza deshabilitado.
- `CombatSummary` es un record con `result`, `time`, `allies` y `enemies`; su constructor compacto aplica `List.copyOf`. `from(...)` recorre ambos equipos con un bucle y crea un `CombatantSummary` por combatiente mediante `resumir(Combatant)`; no guarda referencias a `Combatant` ni a `Weapon`.
- `CombatantSummary` guarda nombre, vida final/máxima, vivo, nombre del arma (que ya es `Shard of ...` si está rota) y `weaponBroken`.
- **Ver resultados** crea `new ResultsView(combatSummary, () -> scene.setRoot(root))` y hace `scene.setRoot(resultsView)`; el botón de vuelta ejecuta el callback. La hoja de estilos pertenece al `Scene`, así que se conserva; el `root` de combate no se reconstruye y vuelve intacto.
- `ResultsView` extiende `BorderPane`: en el centro un `VBox` con título, resultado, duración (`summary.time() / 1000.0`) y un `HBox` con las dos columnas (`teamColumn`), y abajo el botón **Volver al combate**.
- Pendiente de comprobación visual: columnas con las 6 fichas, duración en segundos, rotura del arco en la fila y abrir/cerrar resultados varias veces.

**Fuente:** `rpg/ui/TableTest.java`, `rpg/ui/CombatViewListener.java`, `rpg/ui/CombatantCard.java`, `rpg/ui/CombatSummary.java`, `rpg/ui/CombatantSummary.java`, `rpg/ui/ResultsView.java`, `rpg/setup/Scenario.java`, `rpg/setup/ScenarioFactory.java`, `src/main/resources/styles.css`.

## Relacionado

- [[Sistema de eventos del combate]]
- [[Reloj de simulación]]
- [[Arquitectura del RPG]]
- [[Interfaz del MVP]]
- [[Conceptos de Java]]
