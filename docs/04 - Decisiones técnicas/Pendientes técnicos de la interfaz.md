# Pendientes técnicos de la interfaz

**Estado (24/12/2026):** vista de combate conectada al motor; deuda técnica y decisiones abiertas que no bloquean el avance inmediato del MVP. No son fallos observados en la prueba manual 1 vs. 1.

## Decisiones de diseño abiertas

- [ ] **Fuente única del escenario:** nombre, ubicación y API (fábrica, setup u otra) para construir combatientes, armas, listas y motor desde un solo sitio reutilizable por el reinicio y por el escenario 3 vs. 3. Hoy el escenario 1 vs. 1 está dentro de `TableTest`.
- [ ] **Iconos por `TypeWeapon`:** qué representación usar (texto, imagen, recurso) y cómo distinguir `Fists` y armas especiales cuando comparten un tipo del enum, por ejemplo `PHYSICAL` en `Fists`. El constructor de `Combatant` crea `Fists` como `Weapon` física.
- [ ] **Vista de resultados:** columnas, orden, textos y formato de tiempos/valores; decidir si se conserva el nombre `CombatSummary`.
- [ ] **Formato decimal:** hoy `String.format` usa la configuración regional del sistema (en la prueba se vio coma). Decidir si se fija un `Locale` para que la interfaz sea consistente.
- [ ] **Nombre y organización de la vista:** `TableTest` es temporal y concentra escenario y presentación; decidir cuándo separar la clase de aplicación real de las vistas.

## Deuda técnica observada en el código actual

- [ ] `TableTest` mezcla creación del escenario, cableado del motor y construcción de la escena. Extraer el escenario a la fuente única.
- [ ] El escenario provisional es 1 vs. 1. Pasar a 3 vs. 3 y comprobar formación, tarjetas en ambos equipos y tipos de arma distintos.
- [ ] `CombatantCard` no muestra icono, arma ni estado de rotura; el texto de caído dice `(Caido)` sin tilde. Cosméticos pendientes.
- [ ] `WeaponBrokenEvent` se ignora de forma intencionada. Cuando la tarjeta muestre el arma habrá que añadir su rama; no introducir un `else` que lance por eventos no contemplados sin revisar todos los tipos.
- [ ] `CombatViewListener` no valida argumentos nulos en el constructor ni limpia el mapa. Se asume que cada combate reconstruido tendrá listener nuevo. Decidir si añadir validación temprana coherente con el estilo fail-fast del proyecto.
- [ ] `validCard()` lanza `IllegalStateException` si falta una tarjeta; revisar el mensaje y la cobertura de esa defensa cuando haya más eventos.
- [ ] El botón Iniciar solo se deshabilita; no hay reinicio, ni forma de volver a habilitarlo tras `FINISHED`. Llega con la reconstrucción del combate.
- [ ] `styles.css` solo define el acento de las barras de equipo; faltan estilos de tarjetas, distribución y estados. El caído ya usa marca textual además de opacidad.
- [ ] No existe vista de resultados ni `CombatSummary`. Al implementarlos, copiar valores finales, no referencias mutables a `Combatant` o `Weapon`.
- [ ] La escala está en constantes de `TableTest`; valorar si debe vivir en otra clase cuando existan ×2/×4 o más escenarios.
- [ ] Pruebas manuales limitadas a 1 vs. 1 con victoria aliada; no hay suite persistente ni JUnit. Faltan empate, victoria enemiga, caído aliado, arma rota, reinicios repetidos y comprobaciones de duplicados.

## Prioridad

Seguir [[Roadmap del MVP]] y [[Interfaz del MVP]]: primero iconos y escenario 3 vs. 3 con fuente única; después `CombatSummary` y vista de resultados; por último reinicio por reconstrucción y pruebas manuales completas.

**Fuente:** `rpg/ui/`, `src/main/resources/styles.css` y revisión del 24/12/2026.

## Relacionado

- [[Vista de combate JavaFX]]
- [[Interfaz del MVP]]
- [[Pendientes técnicos del combate]]
- [[Casos pendientes]]
- [[Decisiones técnicas]]
