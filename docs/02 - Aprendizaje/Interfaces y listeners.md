# Interfaces y listeners

Una interface define un contrato. CombatEvent exige time(); CombatListener exige onEvent(CombatEvent). Una clase o record usa implements para cumplirlo. El motor usa el tipo interfaz sin conocer la implementación concreta.

Un listener recibe notificaciones. Actualmente hay un receptor opcional y síncrono: ConsoleCombatListener en consola y CombatViewListener en JavaFX. CombatListener tiene un solo método abstracto, por lo que admite lambdas y referencias a métodos aunque no lleve @FunctionalInterface. CombatViewListener, además, recibe un callback `Consumer<CombatFinishedEvent>` para el evento final.

Relacionado: [[Sistema de eventos del combate]], [[Vista de combate JavaFX]], [[Callbacks y Consumer]], [[Polimorfismo y Override]], [[Referencias a métodos y pruebas]], [[Conceptos de Java]].
