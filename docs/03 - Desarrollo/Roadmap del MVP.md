# Roadmap del MVP

## Completado: primera etapa del motor

- [x] Entidades, armas, formaciones y combate automático.
- [x] Reloj de 10 ms, ciclo por ticks, reinicio de temporizadores y desgaste.
- [x] [[Sistema de eventos del combate]]: cinco eventos y consola desacoplada.
- [x] Refactorización de processTeamAttacks().
- [x] [[Resultados y límite de combate]]: victoria, empate, validación de equipos y tiempo final.
- [x] Diez pruebas temporales ejecutadas y superadas; Main de pruebas no conservado.

## Prioridad siguiente

- [ ] Configurar JavaFX en Maven.
- [ ] Primera vista: ambos equipos, nombres, barras de vida, inicio y registro.
- [ ] Conectar eventos y avance de ticks sin bloquear la interfaz.
- [ ] Mostrar victoria o empate.
- [ ] Preparación de equipo, exploración básica y recompensas.
- [ ] Verificar ciclo jugable completo.

Mejoras técnicas no bloqueantes y suite persistente aplazadas. No ampliar innecesariamente el motor.

Consultar [[Pruebas de combate]], [[Historial de desarrollo]], [[Pendientes técnicos del combate]] y [[Inicio - RPG Mazmorra]].
