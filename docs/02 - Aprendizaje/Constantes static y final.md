# Constantes static y final

**Estado:** Concepto aplicado.

`private static final int TICK_DURATION = 10` declara una constante de clase de 10 ms. static indica que se comparte entre instancias; final impide reasignar el valor. El reloj `currentTime` no usa static ni final porque cada motor tiene su propio tiempo mutable. TIME_LIMIT (double, 60000) limita el tiempo simulado. Las constantes suelen nombrarse en UPPER_SNAKE_CASE; 60_000 y 60000 son el mismo literal entero.

## Notas relacionadas

- [[Variables locales y de instancia]]
- [[Reloj de simulación]]
- [[Conceptos de Java]]
