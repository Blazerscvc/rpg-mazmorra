# Historial de desarrollo

## 2026-11-24
- Refactorización de [[Ciclo de vida del combate]] y [[Reloj de simulación]].
- Integración de [[Desgaste al atacar]] y [[Reinicio de temporizadores de ataque]].
- Ejecución 3 vs. 3: victoria aliada, último ataque a 8890 ms, salida 0.
- Reorganización de la documentación.

Siguiente en aquel momento: desacoplar los registros.

## 2026-12-07 a 2026-12-08

- Generalización del receptor de ataques a CombatListener y cinco records de evento.
- DeathEvent y WeaponBrokenEvent: detección de derrota y transición de arma rota, sin repeticiones.
- Refactorización de processTeamAttacks() manteniendo el orden anterior.
- CombatStartedEvent y toString() de Combatant para presentar equipos.
- Corrección de tiempo final y validación de supervivientes al inicio.
- CombatResult y empate a 60 000 ms; victoria prioritaria en el límite.
- Batería temporal: 10/10, salida 0. El autor restauró Main y no quiso conservar la clase temporal.
- Documentación revisada frente al código local; próximo hito: JavaFX.

Consultar [[Sistema de eventos del combate]], [[Resultados y límite de combate]], [[Pruebas de combate]], [[Roadmap del MVP]].

## 2026-12-16

- JavaFX 25 incorporado al `pom.xml`; prototipos `rpg.ui.TableTest`, `rpg.ui.CombatantCard` y `styles.css`.
- Decisiones de interfaz del MVP registradas en [[Interfaz del MVP]]: reproducción proporcional, iconos por tipo de arma, HP decimal, caídos atenuados, banner inferior, resultados opcionales y reinicio por reconstrucción.
- Informe final acordado como `CombatSummary`, construido por la interfaz al recibir `CombatFinishedEvent`; sin evento nuevo en el motor.
- Pendiente: fuente única del escenario, integración `Timeline`-`advanceTick()`, vista de resultados y pruebas manuales.

## 2026-12-24

- Vista de combate JavaFX conectada al motor real: `CombatViewListener` (paquete `rpg.ui`) crea las tarjetas en `CombatStartedEvent` usando `Map<Combatant, CombatantCard>` y las actualiza en `AttackEvent` y `DeathEvent`; `CombatFinishedEvent` avisa por callback `Consumer<CombatFinishedEvent>`.
- `TableTest` llama a `initCombat()` al abrir la vista (opción A), arranca un `Timeline` de 200 ms con hasta 50 `advanceTick()` por paso y lo detiene al quedar `FINISHED`; el banner inferior muestra resultado y duración.
- `CombatantCard`: HP con un decimal, tarjeta completa atenuada y marca textual `(Caido)`; el caso vivo restaura opacidad y nombre.
- Prueba visual con escenario provisional 1 vs. 1 (Sword/Blade): barras y HP bajan con el motor; Bandit cae, permanece marcado y el banner anuncia victoria aliada a 4,5 s; sin excepciones.
- Pendientes: iconos por tipo de arma, escenario 3 vs. 3 con fuente única, `CombatSummary`/vista de resultados y reinicio por reconstrucción. Ver [[Interfaz del MVP]] y [[Pruebas de combate]].
- Documentación ampliada: [[Vista de combate JavaFX]], [[Pendientes técnicos de la interfaz]], apuntes de JavaFX en [[Conceptos de Java]] y estado/hoja de ruta revisados.
