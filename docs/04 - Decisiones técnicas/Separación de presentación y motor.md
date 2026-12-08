# Separación de presentación y motor

**Estado:** Adoptada e implementada.

El motor debe producir datos de combate independientes de cómo se presentan. La consola y la futura interfaz JavaFX podrán consumirlos. Se eligieron CombatEvent, cinco records y CombatListener.onEvent(). notifyCombat() centraliza el envío a un único receptor opcional y síncrono. ConsoleCombatListener representa los eventos; el motor no imprime registros. JavaFX aún no existe. Revisar referencias mutables si se difiere el consumo.

Ver [[Sistema de eventos del combate]], [[Registro de combate]], [[Arquitectura del RPG]] y [[Decisiones técnicas]].
