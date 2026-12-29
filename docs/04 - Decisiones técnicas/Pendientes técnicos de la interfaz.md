# Pendientes técnicos de la interfaz

**Estado (29/12/2026):** vista de combate conectada al motor, escenario 3 vs. 3 con fuente única, iconos/nombre de arma e informe `CombatSummary` con vista de resultados implementados; deuda técnica y decisiones abiertas que no bloquean el avance inmediato del MVP.

## Decisiones de diseño abiertas

- [x] **Fuente única del escenario (29/12/2026):** `rpg.setup.Scenario` (record con las dos `ArrayList<Combatant>` y validación de listas no nulas ni vacías) y `rpg.setup.ScenarioFactory.createDefault()` (estática, crea combatientes, armas y listas nuevas en cada llamada). Devuelve solo los equipos; el motor, el listener y la escena siguen en `TableTest`.
- [x] **Iconos por `TypeWeapon` (29/12/2026):** emoji + nombre del arma en un solo `Label` (`⚔️` `PHYSICAL`, `🏹` `RANGED`, `🔮` `STAFF`) con `switch` expression en `CombatantCard`. `Fists` y armas especiales usan el icono de su tipo y su nombre; no se distinguen por icono en el MVP.
- [x] **Vista de resultados (29/12/2026):** `CombatSummary` y `CombatantSummary` como records en `rpg.ui`, creados con `CombatSummary.from(...)` y `List.copyOf`; `ResultsView` extiende `BorderPane` con dos columnas (`VBox` dentro de `HBox`), filas con nombre, vida final/máxima, estado y arma; navegación con `scene.setRoot(...)`. Se conserva el nombre `CombatSummary`. Quedan detalles cosméticos (estilos, orden y textos finales) y la comprobación visual de la versión con columnas.
- [ ] **Formato decimal:** hoy `String.format` usa la configuración regional del sistema (en la prueba se vio coma). Decidir si se fija un `Locale` para que la interfaz sea consistente.
- [ ] **Nombre y organización de la vista:** `TableTest` es temporal y concentra escenario y presentación; decidir cuándo separar la clase de aplicación real de las vistas.

## Deuda técnica observada en el código actual

- [x] Escenario extraído de `TableTest` a `rpg.setup`; `TableTest` conserva cableado del motor y construcción de la escena.
- [x] Escenario por defecto 3 vs. 3 con armas `PHYSICAL`, `RANGED` y `STAFF` en ambos equipos y una `Weapon` propia por combatiente. Prueba visual reportada por el autor el 29/12/2026; falta comprobar formación con altas invertidas y ejecuciones repetidas.
- [x] `CombatantCard` muestra icono, nombre del arma y, al romperse, `Shard of ...`. El texto de caído sigue diciendo `(Caido)` sin tilde (cosmético pendiente). No hay indicador aparte del estado de rotura.
- [x] `WeaponBrokenEvent` tiene rama propia en `CombatViewListener` que valida la tarjeta y llama a `updateWeapon()`.
- [ ] Limpieza menor en `CombatantCard.updateWeapon()`: las ramas del `switch` expression asignan a `icono` además de devolver el texto (`case PHYSICAL -> icono = "⚔️";`), lo que funciona pero es redundante; simplificar a `case PHYSICAL -> "⚔️";`, usar el local `weapon` en lugar de repetir `combatant.getEquippedWeapon()` y revisar el import estático de `TypeWeapon` si no se usa.
- [ ] `CombatViewListener` no valida argumentos nulos en el constructor ni limpia el mapa. Se asume que cada combate reconstruido tendrá listener nuevo. Decidir si añadir validación temprana coherente con el estilo fail-fast del proyecto.
- [ ] `validCard()` lanza `IllegalStateException` si falta una tarjeta; revisar el mensaje y la cobertura de esa defensa cuando haya más eventos.
- [ ] El botón Iniciar solo se deshabilita; no hay reinicio, ni forma de volver a habilitarlo tras `FINISHED`. Llega con la reconstrucción del combate.
- [ ] `styles.css` solo define el acento de las barras de equipo; faltan estilos de tarjetas, distribución y estados. El caído ya usa marca textual además de opacidad.
- [x] Vista de resultados y `CombatSummary` implementados con snapshot de valores (sin referencias mutables a `Combatant` ni `Weapon`). En `ResultsView` la duración usa `summary.time() / 1000.0`; si el arma está rota `weaponName()` ya muestra `Shard of ...`, sin marca adicional.
- [ ] En `ResultsView`, el botón de vuelta comprueba `onBack != null` antes de ejecutar el callback; resto de validaciones de nulos del listener pendientes de decidir. `ResultsView` usa "Caído" con tilde mientras la tarjeta usa `(Caido)` sin tilde: unificar si se quiere.
- [ ] `ResultsView` no muestra `weaponBroken()` de forma explícita ni los estilos de `styles.css`; valorar columnas alineadas a la izquierda y formato final del informe.
- [ ] La escala está en constantes de `TableTest`; valorar si debe vivir en otra clase cuando existan ×2/×4 o más escenarios.
- [ ] Pruebas manuales: 1 vs. 1 con victoria aliada (24/12/2026) y 3 vs. 3 con iconos, nombre y rotura del arco (reportada el 29/12/2026); vista de resultados mínima y vuelta al combate probadas en ejecución. No hay suite persistente ni JUnit. Faltan comprobación visual de las columnas del informe, empate, victoria enemiga, caído aliado, reinicios repetidos y comprobaciones de duplicados.

## Prioridad

Seguir [[Roadmap del MVP]] y [[Interfaz del MVP]]: reinicio por reconstrucción y pruebas manuales completas (incluida la formación con altas invertidas, el informe con columnas y ejecuciones repetidas).

**Fuente:** `rpg/ui/`, `src/main/resources/styles.css` y revisiones del 24/12/2026 y 29/12/2026.

## Relacionado

- [[Vista de combate JavaFX]]
- [[Interfaz del MVP]]
- [[Pendientes técnicos del combate]]
- [[Casos pendientes]]
- [[Decisiones técnicas]]
