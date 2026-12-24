# Reloj de simulación

**Estado:** Reloj por instancia y avance independiente implementados; ejecución completa probada en consola.

`CombatEngine` almacena `private double currentTime = 0` y la constante `private static final int TICK_DURATION = 10`. `initCombat()` reinicia el reloj. `advanceTick()` procesa `processTick(currentTime)` y después verifica finalización por equipos o TIME_LIMIT = 60000. Solo incrementa 10 ms si continúa; la marca final coincide con el tick decisivo. El tick de 60 000 ms se procesa y una victoria tiene prioridad sobre empate. Los instantes son simulados: no hay espera real entre llamadas.

`processTick(double tiempo)` sigue siendo privado; `advanceTick()` es público y exige RUNNING. `startCombat()` llama a initCombat() y repite advanceTick() mientras RUNNING. La vista JavaFX (`TableTest`) usa un `Timeline` de 200 ms que solicita hasta 50 `advanceTick()` por paso; así la interfaz avanza el reloj simulado sin calcular reglas de combate. La escala vive en constantes de `TableTest`. Con 10 ms, el primer tick que alcanza un instante programado llega con menos de 10 ms de retraso ideal por discretización (sin considerar errores de punto flotante o límites de frecuencia).

Antes se usaba una variable local y pasos de 100 ms. Una prueba histórica registra el primer ataque de Archer a 560 ms y el último ataque a 8890 ms.

**Fuente:** `rpg/combat/CombatEngine.java`.

## Notas relacionadas

- [[Sistema de combate]]
- [[Programación de ataques]]
- [[Ciclo de vida del combate]]
- [[Variables locales y de instancia]]
- [[Arquitectura del RPG]]
- [[Resultados y límite de combate]]
- [[Pruebas de combate]]
