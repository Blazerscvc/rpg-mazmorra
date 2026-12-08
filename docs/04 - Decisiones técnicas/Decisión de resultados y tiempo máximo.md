# Decisión de resultados y tiempo máximo

**Estado:** Adoptada e implementada el 08/12/2026.

Cada equipo debe empezar con supervivientes. Una batalla con ambos equipos vivos a 60 segundos simulados termina en empate, sin excepción. No se prohíbe daño cero ni se desempata por salud. Una victoria en el tick límite prevalece.

CombatResult es independiente de Team porque resultado y bando son conceptos distintos. La doble derrota sigue siendo inválida en el combate secuencial; revisar si se adoptan acciones simultáneas. El tiempo final es el instante procesado, no el tick siguiente.

Ver [[Resultados y límite de combate]], [[Reloj de simulación]], [[Decisiones técnicas]], [[Pruebas de combate]].
