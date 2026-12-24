# Formato de texto y toString

printf() interpreta %s como texto, %.0f como número sin decimales, %.1f y %.2f con uno o dos decimales, %n como salto de línea. Los argumentos se sustituyen en orden. String.format() devuelve una cadena sin imprimirla.

Combatant sobrescribe toString() para resumir nombre, salud actual/máxima y arma. println(combatant) usa esa representación. La vista JavaFX no analiza ese texto: usa getters como getHealth() y getName() para actualizar sus controles. El formato depende de la configuración regional y no modifica valores internos; por ejemplo, `%.1f` muestra coma decimal en español (`200,0 / 200,0 HP`).

Relacionado: [[Registro de combate]], [[Polimorfismo y Override]], [[Precisión decimal]], [[Vista de combate JavaFX]], [[Conceptos de Java]].
