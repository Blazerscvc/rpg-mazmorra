# ⚔️ RPG Mazmorra — Centro de desarrollo

> RPG de mazmorras con combate automático, desarrollado en Java.

**Estado (08/12/2026):** primera etapa del motor funcional, diez pruebas superadas; MVP jugable en desarrollo.

**Objetivo:** preparación de personajes, combate automático, exploración básica e interfaz JavaFX. Escribir y comprender personalmente el código.

## Sistemas

- [[Sistema de combate]]
- [[Sistema de eventos del combate]]
- [[Resultados y límite de combate]]
- [[Sistema de armas]]
- [[Sistema de entidades]]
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
- [ ] Primera interfaz JavaFX.

## Avances

- [x] Entidades, estadísticas, mitigación y precisión decimal.
- [x] Armas, durabilidad, reparación, fragmentación, armas especiales y bloqueo.
- [x] Formaciones automáticas y objetivos vivos.
- [x] Estados, reloj por instancia de 10 ms, avance independiente y reinicio de temporizadores.
- [x] Desgaste automático después del daño.
- [x] Eventos de inicio, ataque, fragmentación, derrota y final.
- [x] Lógica compartida en processTeamAttacks().
- [x] CombatResult, empate a 60 segundos y prioridad de victoria en el límite.

## Pruebas y límites

[[Pruebas de combate]] conserva los resultados históricos y diez casos aprobados el 08/12/2026. El autor restauró Main y decidió no conservar la clase temporal. No existe suite persistente ni JUnit.

El Main actual usa seis armas de daño cero en un escenario 3 vs. 3 para demostrar el empate. Los registros provienen de ConsoleCombatListener. FINISHED no distingue fallos; referencias mutables, setter público y prioridad de ataques coincidentes siguen pendientes. Maná y agilidad no intervienen aún. Ver [[Pendientes técnicos del combate]].

## Después

Preparación, exploración y ciclo jugable; expansiones después del MVP.

## Repositorio y reglas

[GitHub — RPG Mazmorra](https://github.com/Blazerscvc/rpg-mazmorra)

Carpetas numeradas: sistemas, aprendizaje, desarrollo, decisiones y pruebas. Carpeta privada, configuración Obsidian y GEMINI.md excluidos de Git.

1. Priorizar un MVP jugable.
2. El estudiante escribe Java; la IA orienta y revisa.
3. El código es la fuente de verdad; distinguir pruebas y planes.
4. Mantener notas breves, conectadas y sin duplicación innecesaria.
5. Registrar cambios importantes con Git.
