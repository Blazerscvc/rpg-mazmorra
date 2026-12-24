# Interfaz del MVP

**Estado:** Decidida el 16/12/2026; vista de combate implementada y verificada el 24/12/2026. Pendientes: iconos, resultados y reinicio.

La interfaz será un **visualizador funcional del motor**, no un juego completo todavía. `CombatEngine` conserva las reglas y el reloj simulado; `rpg.ui` representa el estado y solicita avances. El motor no depende de JavaFX.

## Vista de combate

- Dos equipos con tarjetas por combatiente.
- Cada tarjeta muestra: icono según `TypeWeapon`, nombre, barra de vida y HP numérico con un decimal (`55.3 / 88.0 HP`).
- Botón **Iniciar**.
- Banner fijo de resultado **abajo**.
- Al terminar: botones **Ver resultados** y **Reiniciar**.
- Sin registro completo durante el combate en el MVP. El informe final sustituye al log.

No existe todavía un sistema de clases de personaje. El icono representa el tipo de arma actual; maná y agilidad no intervienen aún.

## Reproducción proporcional

El `Timeline` avanza ticks de `CombatEngine`; la escala debe vivir en un único sitio para poder ajustarla y, más adelante, añadir ×2/×4.

Referencia acordada:

| Concepto | Valor |
|---|---|
| Tick simulado | 10 ms |
| Ticks por paso | 50 |
| Duración del paso | 200 ms |
| Combate máximo (60 s simulados) | ≈ 24 s reales |
| Combate típico (≈ 9 s simulados) | ≈ 3,6 s reales |

La duración es proporcional: un combate corto dura poco. Se acepta esperar hasta ≈ 24 s en un empate por daño cero. No se añade cancelar ni saltar al final en el MVP.

## Caídos

La tarjeta del combatiente caído **permanece en su sitio**, atenuada y marcada visualmente. No se retira para no romper la lectura de la formación. Se aplica a aliados y enemigos. La marca no debe depender solo del color.

Implementado (24/12/2026): toda la tarjeta baja a opacidad 0.5 y el nombre muestra el sufijo `(Caido)`; el caso vivo restaura ambos. Verificado visualmente con el caído enemigo en 1 vs. 1.

## Resultado y navegación

- Por defecto, al terminar, el usuario sigue en la vista de combate.
- La vista de resultados es **opcional**.
- **Ver resultados** y **Volver al combate** cambian de vista sin superponer ni abrir otra ventana.
- Volver al combate no reinicia nada; el motor sigue en `FINISHED`.
- El banner inferior muestra victoria aliada, victoria enemiga o empate.

## Informe final: `CombatSummary`

Idea: algo parecido a `CombatStartedEvent`, pero con el estado final. Se resuelve como un snapshot de la capa de interfaz, no como un evento nuevo del motor.

- Se construye cuando la interfaz recibe `CombatFinishedEvent`.
- Toma el resultado y el tiempo del evento.
- Recorre las listas de aliados y enemigos que la interfaz ya conoce y copia los valores finales.
- No guarda referencias a `Combatant` ni a `Weapon`; guarda datos, para que el informe sea seguro aunque se muestre después.

Contenido previsto:

| Dato | Origen |
|---|---|
| Resultado | `CombatFinishedEvent.combatResult()` |
| Tiempo simulado | `CombatFinishedEvent.time()` |
| Aliados y enemigos | Listas conservadas por la interfaz |
| Nombre | `Combatant.getName()` |
| Vida final / máxima | `getHealth()` / `getMaxHealth()` |
| Vivo | `isAlive()` |
| Arma | `getEquippedWeapon().getName()` |
| Arma rota | `isBroken()` |

La vista de resultados muestra el ganador, el tiempo y ambos equipos con su estado final. No incluye un historial de ataques en el MVP. Si más adelante se añade un log, habrá que capturar texto o datos en el momento del evento, no referencias mutables.

## Reinicio

Se adopta la opción A: **reconstruir objetos nuevos**.

- Se crean combatientes, armas, motor y tarjetas nuevos.
- No se añaden métodos de reset a `Combatant`, `Weapon` ni `CombatEngine`.
- La definición del escenario debe vivir en una **fuente única** reutilizable, fuera de la lógica de presentación. Nombre y ubicación pendientes de decidir.
- Solo se reinicia al terminar. El botón está en la vista de combate.
- Reiniciar limpia banner e informe, deja las barras al máximo y habilita **Iniciar**. No arranca automáticamente.
- Hay que evitar duplicar listeners, timelines o motores entre reinicios.

## Fuera de alcance del MVP

FXML, Scene Builder, FXGL, sprites, animaciones de ataque, menú, exploración, preparación, inventario, ×2/×4, cancelar combate e historial persistente.

## Implementación actual (24/12/2026)

- **Arranque (opción A):** `TableTest` construye un escenario provisional 1 vs. 1 (Warrior con Sword, Bandit con Blade), crea el `CombatEngine`, registra `CombatViewListener` y llama a `initCombat()` al abrir la ventana. Las tarjetas se ven ordenadas por formación antes de pulsar Iniciar. El motor queda `RUNNING` mientras espera; Iniciar solo deshabilita el botón y arranca el `Timeline`.
- **Listener:** `rpg.ui.CombatViewListener` guarda `Map<Combatant, CombatantCard>`, los dos `VBox` y un `Consumer<CombatFinishedEvent>`. En `CombatStartedEvent` crea una tarjeta por combatiente con `addCards()`; en `AttackEvent` y `DeathEvent` busca la tarjeta por la referencia del evento y llama a `updateHealth()`, lanzando `IllegalStateException` si falta. `WeaponBrokenEvent` se ignora mientras la tarjeta no muestre el arma. En `CombatFinishedEvent` ejecuta el callback.
- **Reproducción:** `Timeline` con `KeyFrame` de 200 ms que avanza hasta 50 `advanceTick()` mientras el estado sea `RUNNING`; al salir del bucle, si es `FINISHED`, detiene el `Timeline`. La escala vive en `FRAME_DURATION_MS = 200` y `TICKS_PER_FRAME = 50` en `TableTest`.
- **Banner:** el callback del listener solo muestra el texto con resultado y duración en segundos; el `Timeline` lo para el handler del paso, no el callback.
- **Tarjeta:** HP con formato `%.1f / %.1f HP` (coma decimal con la configuración regional en español); al morir, toda la tarjeta baja a opacidad 0.5 y el nombre pasa a `Nombre (Caido)`; al estar vivo se restaura el nombre y la opacidad a 1.0.
- **Provisional:** el escenario 1 vs. 1, los iconos por `TypeWeapon` y la fuente única del escenario siguen pendientes; `CombatSummary`, vista de resultados y reinicio no están implementados.

## Consecuencias y pendientes

- Extraer el escenario provisional de `TableTest` a una fuente única reutilizable (3 vs. 3).
- Definir iconos de `Fists` y armas especiales e integrarlos en la tarjeta.
- Construir `CombatSummary` y la vista de resultados con navegación `Ver resultados` / `Volver al combate`.
- Implementar reinicio por reconstrucción de objetos, tarjetas, listener, motor y `Timeline`.
- Añadir rama de `WeaponBrokenEvent` en la vista cuando la tarjeta muestre estado del arma.
- Probar empates, derrota enemiga, caído aliado, varios combates seguidos y ausencia de duplicados.

## Relacionado

- [[Arquitectura del RPG]]
- [[Sistema de eventos del combate]]
- [[Resultados y límite de combate]]
- [[Ciclo de vida del combate]]
- [[Roadmap del MVP]]
- [[Decisiones técnicas]]
- [[Inicio - RPG Mazmorra]]
