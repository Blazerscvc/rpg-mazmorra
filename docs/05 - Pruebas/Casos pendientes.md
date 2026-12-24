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

## Interfaz del MVP (24/12/2026)

- [x] Iniciar combate desde JavaFX y ver barras/HP actualizarse con el motor real (observado en 1 vs. 1).
- [ ] Comprobar reproducción proporcional y duración esperada (victoria aliada observada a 4,5 s simulados; falta medir y probar empate/derrota).
- [x] Verificar tarjetas caídas atenuadas y marcadas, sin desaparecer (observado con el enemigo; falta caído aliado).
- [ ] Verificar banner inferior de victoria, derrota y empate (observada victoria aliada).
- [ ] Abrir y cerrar la vista de resultados sin reiniciar el combate.
- [ ] Reiniciar tras terminar: objetos nuevos, barras al máximo, registro/banner limpios y botón Iniciar habilitado.
- [ ] Comprobar que no se duplican listeners, timelines ni motores tras varios reinicios.
- [ ] Revisar iconos por tipo de arma y armas especiales/Fists.
- [ ] Verificar que `WeaponBrokenEvent` no rompe la vista mientras se ignora.
- [ ] Probar escenario 3 vs. 3 y varias ejecuciones seguidas.
- [ ] Comprobar que pulsar Iniciar con el botón deshabilitado no crea un segundo `Timeline`.
- [ ] Verificar que el combate puede terminar en cualquier tick del paso sin excepciones al salir del bucle.
- [ ] Comprobar la defensa `IllegalStateException` cuando falta una tarjeta en el mapa.
- [ ] Revisar el formato decimal si se decide fijar un `Locale`.

Resultados: [[Pruebas de combate]]. Revisión: [[Pendientes técnicos del combate]], [[Pendientes técnicos de la interfaz]]. Prioridad: [[Roadmap del MVP]].
