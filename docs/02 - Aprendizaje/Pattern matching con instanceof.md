# Pattern matching con instanceof

`if (event instanceof AttackEvent attackEvent)` comprueba el tipo concreto y declara una variable de ese tipo disponible en la rama verdadera. Evita un cast separado para acceder a sus componentes.

ConsoleCombatListener usa if / else if para distinguir los cinco eventos. No modifica las reglas del motor.

Relacionado: [[Registro de combate]], [[Interfaces y listeners]], [[Records en Java]], [[Conceptos de Java]].
