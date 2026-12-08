# Casos pendientes

## Comprobaciones registradas

- [x] Victoria aliada y enemiga con tiempo exacto.
- [x] Empate por daño cero a los 60 000 ms.
- [x] Equipos vacíos: aliado, enemigo y ambos; READY conservado.
- [x] Ejecución sin listener.
- [x] Arma especial: durabilidad infinita, no fragmentación.
- [x] Avance independiente mediante advanceTick().
- [x] Victoria exactamente en el límite.
- [x] Fragmentación de ambos equipos sin notificaciones repetidas en escenarios observados.
- [x] Cinco tipos de eventos observados en consola; inicio y final comprobados programáticamente.

## Pruebas adicionales (no bloquean JavaFX)

- [ ] Reutilizar combatientes con nuevo motor.
- [ ] Equipos no vacíos con todos los integrantes previamente derrotados.
- [ ] Limpieza tras RuntimeException del motor o receptor; llamadas inválidas tras refactorización.
- [ ] Tipo de arma nulo y otros límites de constructor.
- [ ] Duelo idéntico y coincidencia de ataques con velocidades diferentes.
- [ ] Bloqueo y desbloqueo con ticks manuales y empate.
- [ ] Verificar programáticamente todos los componentes y orden de los eventos de ataque, derrota y fragmentación.
- [ ] Consumo diferido de referencias mutables si se introduce historial.
- [ ] Suite persistente si se decide; no se conservó el Main temporal.

Resultados: [[Pruebas de combate]]. Revisión: [[Pendientes técnicos del combate]]. Prioridad: [[Roadmap del MVP]].
