# Historial de desarrollo

## 2026-11-24
- Refactorización de [[Ciclo de vida del combate]] y [[Reloj de simulación]].
- Integración de [[Desgaste al atacar]] y [[Reinicio de temporizadores de ataque]].
- Ejecución 3 vs. 3: victoria aliada, último ataque a 8890 ms, salida 0.
- Reorganización de documentación pública y privada.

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
