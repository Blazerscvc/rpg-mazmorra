# Separación de responsabilidades

**Estado:** Concepto aplicado.

El motor separa preparación, avance, limpieza y anuncio del resultado en initCombat(), advanceTick(), finishCombat() y announceWinner(). startCombat() coordina esos métodos. Las operaciones públicas comprueban sus precondiciones aunque el coordinador también controle el flujo. Combatant solicita el desgaste y Weapon controla sus límites. La presentación ya está desacoplada: el motor produce eventos y ConsoleCombatListener los representa. processTeamAttacks() reúne la lógica compartida.

## Notas relacionadas

- [[Ciclo de vida del combate]]
- [[Registro de combate]]
- [[Desgaste al atacar]]
- [[Encapsulación]]
- [[Sistema de eventos del combate]]
- [[DRY y refactorización]]
- [[Conceptos de Java]]
