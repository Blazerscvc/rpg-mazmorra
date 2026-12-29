# ⚔️ RPG Mazmorra — Centro de desarrollo

> RPG de mazmorras con combate automático, desarrollado en Java.

**Estado (29/12/2026):** motor funcional; vista de combate JavaFX conectada al motor real (tarjetas con icono y nombre de arma, HP decimal, `Timeline`, caídos y banner), escenario 3 vs. 3 en `rpg.setup`, informe `CombatSummary` y vista de resultados opcional con navegación. Pendiente: reinicio.

**Objetivo:** preparación de personajes, combate automático, exploración básica e interfaz JavaFX. Escribir y comprender personalmente el código.

## Sistemas

- [[Sistema de combate]]
- [[Sistema de eventos del combate]]
- [[Resultados y límite de combate]]
- [[Sistema de armas]]
- [[Sistema de entidades]]
- [[Vista de combate JavaFX]]
- [[Pendientes técnicos de la interfaz]]
- [[Arquitectura del RPG]]
- [[Conceptos de Java]]
- [[Roadmap del MVP]]
- [[Historial de desarrollo]]
- [[Decisiones técnicas]]
- [[Pruebas de combate]]
- [[Casos pendientes]]

## Prioridad actual

- [x] Separar registros de consola del motor.
- [x] Resolver tiempo final, validación inicial y combate infinito.
- [x] Ejecutar batería temporal de pruebas (10/10).
- [ ] Primera interfaz JavaFX (vista de combate funcional con iconos y resultados; falta reinicio).

## Avances

- [x] Entidades, estadísticas, mitigación y precisión decimal.
- [x] Armas, durabilidad, reparación, fragmentación, armas especiales y bloqueo.
- [x] Formaciones automáticas y objetivos vivos.
- [x] Estados, reloj por instancia de 10 ms, avance independiente y reinicio de temporizadores.
- [x] Desgaste automático después del daño.
- [x] Eventos de inicio, ataque, fragmentación, derrota y final.
- [x] Lógica compartida en processTeamAttacks().
- [x] CombatResult, empate a 60 segundos y prioridad de victoria en el límite.
- [x] Vista de combate JavaFX conectada al motor: tarjetas reales, HP decimal, `Timeline` 50 ticks/200 ms, caídos atenuados y banner de resultado (24/12/2026).
- [x] Escenario 3 vs. 3 con fuente única `rpg.setup.ScenarioFactory`/`Scenario` (29/12/2026).
- [x] Icono por `TypeWeapon` y nombre del arma en `CombatantCard`, con actualización a `Shard of ...` al romperse (`WeaponBrokenEvent`) (29/12/2026).
- [x] `CombatSummary`/`CombatantSummary` como snapshot inmutable y `ResultsView` con navegación `Ver resultados` / `Volver al combate` mediante `scene.setRoot(...)` (29/12/2026).

## Interfaz (24/12/2026)

- [x] JavaFX 25 configurado en `pom.xml`; interfaz en `rpg.ui` (`TableTest`, `CombatantCard`, `CombatViewListener`) y `styles.css`.
- [x] `CombatViewListener` guarda `Map<Combatant, CombatantCard>` y un callback `Consumer<CombatFinishedEvent>`; crea tarjetas en `CombatStartedEvent`, actualiza en `AttackEvent`/`DeathEvent` y avisa al terminar.
- [x] `Timeline` de 200 ms que avanza hasta 50 `advanceTick()` mientras `RUNNING`; se detiene al quedar `FINISHED`. Escala en constantes de `TableTest`.
- [x] Caídos: tarjeta atenuada y marcada con texto `(Caido)`; ambos equipos.
- [x] Banner inferior de resultado con tiempo simulado; botón Iniciar deshabilitado en combate.
- [x] Prueba visual (24/12/2026): 1 vs. 1 con Sword/Blade; HP y barras bajan con el motor, Bandit cae marcado y el banner muestra victoria aliada a 4,5 s.
- [x] Iconos por `TypeWeapon` y nombre del arma; `Fists` y armas especiales usan el icono de su tipo (29/12/2026).
- [x] Escenario 3 vs. 3 y fuente única en `rpg.setup` (`Scenario`, `ScenarioFactory.createDefault()`), con un arma nueva por combatiente (29/12/2026).
- [x] Vista de resultados con `CombatSummary` y navegación `Ver resultados` / `Volver al combate` (29/12/2026); versión con columnas compilada, falta comprobación visual final.
- [ ] Reiniciar mediante reconstrucción desde la fuente única.
- [ ] Ver [[Interfaz del MVP]], [[Vista de combate JavaFX]] y [[Pendientes técnicos de la interfaz]].

## Pruebas y límites

[[Pruebas de combate]] conserva los resultados históricos y diez casos aprobados el 08/12/2026, más la verificación visual de la vista de combate del 24/12/2026. El autor restauró Main y decidió no conservar la clase temporal. No existe suite persistente ni JUnit.

El Main actual usa seis armas de daño cero en un escenario 3 vs. 3 para demostrar el empate. Los registros provienen de ConsoleCombatListener. FINISHED no distingue fallos; referencias mutables, setter público y prioridad de ataques coincidentes siguen pendientes. Maná y agilidad no intervienen aún. Ver [[Pendientes técnicos del combate]].

## Después

Preparación, exploración y ciclo jugable; expansiones después del MVP.

## Repositorio y reglas

[GitHub — RPG Mazmorra](https://github.com/Blazerscvc/rpg-mazmorra)

Carpetas numeradas: sistemas, aprendizaje, desarrollo, decisiones y pruebas.

1. Priorizar un MVP jugable.
2. El estudiante escribe Java; la IA orienta y revisa.
3. El código es la fuente de verdad; distinguir pruebas y planes.
4. Mantener notas breves, conectadas y sin duplicación innecesaria.
5. Registrar cambios importantes con Git.
