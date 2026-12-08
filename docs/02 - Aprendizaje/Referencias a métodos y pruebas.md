# Referencias a métodos y pruebas

Concepto aplicado en el Main temporal, ejecutado con éxito pero no conservado.

`engine.setCombatListener(events::add)` adapta add de una lista al contrato onEvent(CombatEvent). Aunque add devuelve boolean, se descarta ese retorno para satisfacer void. Permite recopilar eventos y comprobar resultados sin imprimir cientos de líneas.

Main::testManualTicks adapta un método estático sin argumentos a Runnable. La batería usó check() y AssertionError, nuevos objetos por caso y contadores. No se utilizó JUnit ni se guardó una clase permanente.

Relacionado: [[Interfaces y listeners]], [[Sistema de eventos del combate]], [[Pruebas de combate]], [[Conceptos de Java]].
