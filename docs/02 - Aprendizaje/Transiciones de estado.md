# Transiciones de estado

Consultar un estado no equivale a detectar cuándo cambió. Si solo se consulta isBroken() tras cada ataque, la notificación se repetiría.

El autor guarda wasWeaponBroken antes de atacar y compara después.

| Antes | Después | != | Interpretación |
|---|---|---|---|
| false | false | false | Sigue intacta |
| false | true | true | Se fragmenta |
| true | true | false | Sigue rota |
| true | false | true | Se recuperaría |

La última transición no ocurre en attack() actualmente. Por eso != funciona. La expresión !wasWeaponBroken && isBroken() sería direccional si cambian las reglas.

Relacionado: [[Fragmentación de armas]], [[Sistema de eventos del combate]], [[Variables locales y de instancia]], [[Conceptos de Java]].
