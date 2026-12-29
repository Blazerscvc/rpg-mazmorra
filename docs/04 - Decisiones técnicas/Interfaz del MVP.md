# Interfaz del MVP

**Estado:** Decidida el 16/12/2026; vista de combate implementada y verificada el 24/12/2026. Escenario 3 vs. 3 con fuente única, iconos/nombre de arma e informe `CombatSummary` con vista de resultados implementados el 29/12/2026. Pendiente: reinicio.

La interfaz será un **visualizador funcional del motor**, no un juego completo todavía. `CombatEngine` conserva las reglas y el reloj simulado; `rpg.ui` representa el estado y solicita avances. El motor no depende de JavaFX.

## Vista de combate

- Dos equipos con tarjetas por combatiente.
- Cada tarjeta muestra: nombre, icono según `TypeWeapon` junto al nombre del arma equipada, barra de vida y HP numérico con un decimal (`55.3 / 88.0 HP`). Al romperse el arma, el nombre cambia a `Shard of ...`.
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

### Implementación (29/12/2026)

- `rpg.ui.CombatantSummary`: record con `name`, `health`, `maxHealth`, `alive`, `weaponName` y `weaponBroken`, copiados de los getters en el momento final.
- `rpg.ui.CombatSummary`: record con `result`, `time`, `allies` y `enemies` (`List<CombatantSummary>`); constructor compacto que aplica `List.copyOf` a ambas listas. Factoría estática `from(CombatFinishedEvent, List<Combatant>, List<Combatant>)` con un auxiliar `resumir(Combatant)`; no guarda referencias a `Combatant` ni a `Weapon`.
- `TableTest` construye el snapshot en el callback de finalización, lo guarda en un campo y habilita **Ver resultados** (deshabilitado hasta entonces).
- `rpg.ui.ResultsView` extiende `BorderPane`: título, resultado, duración en segundos (`time() / 1000.0`) y dos columnas (`VBox`) con una fila por ficha dentro de un `HBox`; botón **Volver al combate** que ejecuta el `Runnable` recibido.
- Navegación con `scene.setRoot(...)`: la hoja de estilos y el `root` de combate se conservan; volver no reinicia nada.
- La vista mínima (título, resultado, duración y botón) se probó en ejecución; la versión con columnas y la corrección de la duración quedaron compiladas (29/12/2026) pendientes de comprobación visual final.

## Reinicio

Se adopta la opción A: **reconstruir objetos nuevos**.

- Se crean combatientes, armas, motor y tarjetas nuevos.
- No se añaden métodos de reset a `Combatant`, `Weapon` ni `CombatEngine`.
- La definición del escenario vive en una **fuente única** reutilizable, fuera de la lógica de presentación: paquete `rpg.setup`, con `Scenario` (record con las dos listas) y `ScenarioFactory.createDefault()` (fábrica estática que crea combatientes y armas nuevos en cada llamada). Se eligió que la fuente devuelva solo los equipos; el motor, el listener y la escena siguen siendo responsabilidad de la vista.
- Solo se reinicia al terminar. El botón está en la vista de combate.
- Reiniciar limpia banner e informe, deja las barras al máximo y habilita **Iniciar**. No arranca automáticamente.
- Hay que evitar duplicar listeners, timelines o motores entre reinicios.

## Fuera de alcance del MVP

FXML, Scene Builder, FXGL, sprites, animaciones de ataque, menú, exploración, preparación, inventario, ×2/×4, cancelar combate e historial persistente.

## Decisiones de implementación aplicadas (24/12/2026)

- **Arranque (opción A):** `TableTest` registra el listener y llama a `initCombat()` en `start()`, antes de mostrar la ventana. Las tarjetas aparecen ordenadas por formación antes de pulsar Iniciar; el motor queda `RUNNING` mientras espera y el botón solo deshabilita y arranca el `Timeline`. Se descarta llamar a `initCombat()` dentro del botón.
- **Escala y parada:** 50 ticks por paso de 200 ms en `TableTest` (`FRAME_DURATION_MS = 200`, `TICKS_PER_FRAME = 50`). El bucle avanza solo mientras el estado es `RUNNING`; después del bucle, el handler detiene el `Timeline` si quedó `FINISHED`. El callback no para la animación.
- **Listener y tarjetas:** `CombatViewListener` usa `Map<Combatant, CombatantCard>` por referencia y un callback `Consumer<CombatFinishedEvent>` para el final; lanza `IllegalStateException` si falta una tarjeta. `WeaponBrokenEvent` actualiza el nombre del arma a `Shard of ...` en la tarjeta. La marca de caído es textual (`(Caido)`) y toda la tarjeta baja a opacidad 0.5; el caso vivo restaura nombre y opacidad.
- **Banner:** el callback formatea victoria, derrota o empate y la duración en segundos; el botón Iniciar queda deshabilitado al arrancar.
- **Escenario (29/12/2026):** extraído a `rpg.setup` (`Scenario` + `ScenarioFactory.createDefault()`) con 3 vs. 3 y un arma propia por combatiente; `TableTest` ya no construye combatientes ni armas.
- **Iconos y arma (29/12/2026):** icono emoji + nombre del arma en un solo `Label` de `CombatantCard` (`⚔️` `PHYSICAL`, `🏹` `RANGED`, `🔮` `STAFF`), mapeado con `switch` expression en la interfaz. Se descarta distinguir `Fists` ni `SpecialWeapon` en el MVP: muestran el icono de su tipo y su nombre. `WeaponBrokenEvent` deja de ignorarse y actualiza el texto a `Shard of ...`.
- **Informe y resultados (29/12/2026):** dos records en `rpg.ui` (`CombatSummary` y `CombatantSummary`), factoría `CombatSummary.from(...)`, listas inmutables con `List.copyOf`, snapshot construido en `TableTest` al recibir `CombatFinishedEvent`, botón **Ver resultados** deshabilitado hasta el final y vista `ResultsView` en clase propia; cambio de vista con `scene.setRoot(...)`. Falta el reinicio.

Detalle implementado y flujo: [[Vista de combate JavaFX]]. Deuda y decisiones abiertas: [[Pendientes técnicos de la interfaz]].

## Consecuencias y pendientes

El detalle de deuda y decisiones abiertas vive en [[Pendientes técnicos de la interfaz]]. Orden previsto: reinicio por reconstrucción y pruebas manuales completas (ver [[Casos pendientes]]).

## Relacionado

- [[Arquitectura del RPG]]
- [[Vista de combate JavaFX]]
- [[Pendientes técnicos de la interfaz]]
- [[Sistema de eventos del combate]]
- [[Resultados y límite de combate]]
- [[Ciclo de vida del combate]]
- [[Roadmap del MVP]]
- [[Decisiones técnicas]]
- [[Inicio - RPG Mazmorra]]
