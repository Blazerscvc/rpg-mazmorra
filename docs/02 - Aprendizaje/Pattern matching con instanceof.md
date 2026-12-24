# Pattern matching con instanceof

`if (event instanceof AttackEvent attackEvent)` comprueba el tipo concreto y declara una variable de ese tipo disponible en la rama verdadera. Evita un cast separado para acceder a sus componentes.

ConsoleCombatListener y CombatViewListener usan if / else if para distinguir los eventos. CombatViewListener deja sin rama `WeaponBrokenEvent` porque todavía no actualiza el arma en la tarjeta. Ninguno modifica las reglas del motor.

Relacionado: [[Registro de combate]], [[Vista de combate JavaFX]], [[Interfaces y listeners]], [[Records en Java]], [[Conceptos de Java]].
