# Vista de combate JavaFX

**Estado:** Implementada y conectada a `CombatEngine` (24/12/2026); verificada manualmente con un escenario provisional 1 vs. 1. Pendientes: iconos por tipo de arma, escenario 3 vs. 3 con fuente única, vista de resultados y reinicio.

`rpg.ui` es la capa de presentación JavaFX 25 del combate. No contiene reglas de combate: solicita avances al motor y representa el estado que el motor notifica mediante eventos. El motor no importa JavaFX.

## Componentes

| Clase | Responsabilidad actual |
|---|---|
| `TableTest` | Construye el escenario provisional y la escena; crea el motor y el listener; registra el listener y llama a `initCombat()`; el botón Iniciar arranca el `Timeline`. |
| `CombatViewListener` | Implementa `CombatListener`. Crea las tarjetas al recibir `CombatStartedEvent`, actualiza su salud en `AttackEvent` y `DeathEvent`, ignora `WeaponBrokenEvent` y avisa al terminar mediante un callback. |
| `CombatantCard` | `VBox` con nombre, HP numérico y barra de vida. Refleja el estado del `Combatant` referenciado; al morir atenúa la tarjeta y la marca. |
| `styles.css` | Estilos mínimos: acento azul para `ally-bar` y rojo para `enemy-bar`. El resto de estilos visuales está pendiente. |

## Arranque y construcción de la escena

1. `TableTest.start()` crea un escenario provisional 1 vs. 1: Warrior (200 HP, resistencia 100, velocidad 2, Sword) como aliado y Bandit (150 HP, resistencia 50, velocidad 1,5, Blade) como enemigo. Las armas son `Weapon` físicas con daño 25 y 30; los combatientes cumplen sus requisitos de fuerza.
2. Crea las listas `allies` y `enemies`, y las cajas vacías `alliesBox` y `enemiesBox` con clases `ally-bar` y `enemy-bar`. Las cajas pertenecen a la vista; no salen de las listas del modelo.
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
| `WeaponBrokenEvent` | Se ignora mientras la tarjeta no muestre estado del arma. No es un error. |
| `CombatFinishedEvent` | Ejecuta el callback `Consumer<CombatFinishedEvent>`. |

- El mapa usa la identidad de los objetos `Combatant` como clave, porque no sobrescriben `equals()` ni `hashCode()`. El mapa se llena al empezar y se consulta con las referencias que traen los eventos.
- `validCard()` lanza `IllegalStateException` si se busca una tarjeta inexistente.
- `CombatantCard.updateHealth()` calcula el progreso como salud/máxima, actualiza la barra y el texto `%.1f / %.1f HP`. Si el combatiente está vivo, restaura su nombre y la opacidad 1.0; si no, pone la tarjeta completa a opacidad 0.5 y añade el sufijo `(Caido)` al nombre. La marca textual evita depender solo del color.
- La tarjeta conserva una referencia al `Combatant`; los valores de salud se leen de ese objeto cuando cambia el evento. Es seguro porque el consumo es inmediato.

## Límites actuales

- Escenario provisional 1 vs. 1 definido dentro de `TableTest`; el escenario 3 vs. 3 y su fuente única no existen todavía.
- `CombatantCard` no muestra icono por `TypeWeapon`, nombre del arma ni estado de rotura.
- No hay botones **Ver resultados** ni **Reiniciar**, ni informe `CombatSummary`. Tras terminar, el botón Iniciar permanece deshabilitado hasta cerrar la aplicación.
- No hay registro completo durante el combate en el MVP; solo el banner de resultado.
- Las pruebas manuales cubren únicamente el caso 1 vs. 1 con victoria aliada. Ver [[Casos pendientes]].

Detalle de alcance y decisiones: [[Interfaz del MVP]]. Deuda y decisiones abiertas: [[Pendientes técnicos de la interfaz]].

**Fuente:** `rpg/ui/TableTest.java`, `rpg/ui/CombatViewListener.java`, `rpg/ui/CombatantCard.java`, `src/main/resources/styles.css`.

## Relacionado

- [[Sistema de eventos del combate]]
- [[Reloj de simulación]]
- [[Arquitectura del RPG]]
- [[Interfaz del MVP]]
- [[Conceptos de Java]]
