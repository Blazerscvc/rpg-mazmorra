# Pendientes técnicos del combate

**Estado (08/12/2026):** problemas principales resueltos; avanzar a JavaFX.

## Resueltos

- [x] Cinco eventos, consola desacoplada y receptor opcional.
- [x] Eliminar +10 ms del tiempo final.
- [x] Impedir inicio con algún equipo sin supervivientes.
- [x] CombatResult y excepción defensiva ante resultado inválido.
- [x] Límite de 60 000 ms; empate válido, victoria prioritaria.
- [x] Refactorizar ataques y comprobar ejecución por consola, sin listener y por ticks.

## Pendientes no bloqueantes

- [ ] Distinguir FINISHED normal de interrupción por excepción.
- [ ] Definir política de errores del listener; hoy RuntimeException se propaga y activa limpieza.
- [ ] Evitar que un fallo de limpieza oculte la excepción original.
- [ ] Encapsular setInCombat() y revisar listas compartidas con CombatStartedEvent.
- [ ] Validar integridad de equipos si es necesario: null, duplicados, pertenencia a Team y cambios externos.
- [ ] Evaluar cola temporal si paso fijo y máximo de un ataque por personaje por tick no bastan.
- [ ] Revisar prioridad enemigo-primero para ataques coincidentes.
- [ ] Considerar instantáneas para eventos diferidos: records con referencias mutables.
- [ ] Revisar != de fragmentación si en el futuro attack() permite recuperar armas rotas.
- [ ] Separar mensaje de SpecialWeapon.setName() si se necesita modelo totalmente desacoplado.
- [ ] Suite persistente de pruebas, si se decide; no conservar Main temporal.

No son fallos observados en las diez pruebas aprobadas. Ver [[Casos pendientes]], [[Pruebas de combate]], [[Sistema de eventos del combate]], [[Decisiones técnicas]], [[Roadmap del MVP]]. La deuda de la capa visual está en [[Pendientes técnicos de la interfaz]].
