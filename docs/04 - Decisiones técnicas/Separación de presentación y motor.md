# Separación de presentación y motor

**Estado:** Adoptada e implementada.

El motor debe producir datos de combate independientes de cómo se presentan. La consola y la interfaz JavaFX los consumen con la misma interfaz. Se eligieron CombatEvent, cinco records y CombatListener.onEvent(). notifyCombat() centraliza el envío a un único receptor opcional y síncrono. ConsoleCombatListener representa los eventos en consola; CombatViewListener actualiza las tarjetas JavaFX; el motor no imprime registros ni conoce JavaFX. Revisar referencias mutables si se difiere el consumo.

Ver [[Sistema de eventos del combate]], [[Registro de combate]], [[Arquitectura del RPG]] y [[Decisiones técnicas]].
