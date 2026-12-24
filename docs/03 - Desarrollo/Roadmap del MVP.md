# Roadmap del MVP

## Completado: primera etapa del motor

- [x] Entidades, armas, formaciones y combate automático.
- [x] Reloj de 10 ms, ciclo por ticks, reinicio de temporizadores y desgaste.
- [x] [[Sistema de eventos del combate]]: cinco eventos y consola desacoplada.
- [x] Refactorización de processTeamAttacks().
- [x] [[Resultados y límite de combate]]: victoria, empate, validación de equipos y tiempo final.
- [x] Diez pruebas temporales ejecutadas y superadas; Main de pruebas no conservado.

## Prioridad siguiente

- [x] Configurar JavaFX en Maven.
- [x] Primera vista (sin iconos): ambos equipos, nombres, barras de vida y HP numérico.
- [x] Conectar `Timeline` con `advanceTick()` y actualizar barras/HP con el motor real.
- [x] Marcar caídos sin retirarlos y mostrar banner inferior de resultado.
- [ ] Iconos por tipo de arma (incluye decidir `Fists` y armas especiales).
- [ ] Escenario 3 vs. 3 y fuente única del escenario (hoy provisional 1 vs. 1 en `TableTest`).
- [ ] Vista de resultados con `CombatSummary` y navegación opcional.
- [ ] Reiniciar mediante reconstrucción del escenario.
- [ ] Preparación de equipo, exploración básica y recompensas.
- [ ] Verificar ciclo jugable completo.

Vista de combate verificada el 24/12/2026 con escenario provisional 1 vs. 1. La escala de reproducción y el alcance visual están en [[Interfaz del MVP]]; el funcionamiento implementado en [[Vista de combate JavaFX]] y la deuda abierta en [[Pendientes técnicos de la interfaz]]. Mejoras técnicas no bloqueantes y suite persistente aplazadas. No ampliar innecesariamente el motor.

Consultar [[Pruebas de combate]], [[Historial de desarrollo]], [[Pendientes técnicos del combate]] y [[Inicio - RPG Mazmorra]].
