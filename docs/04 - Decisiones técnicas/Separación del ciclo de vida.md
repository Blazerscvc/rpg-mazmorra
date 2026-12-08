# Separación del ciclo de vida

**Estado:** Adoptada e implementada.

Se separaron inicio, avance, limpieza y anuncio del resultado para permitir control externo y conservar la ejecución completa en consola. Se prefirió reutilizar finishCombat() para limpiar sin anunciar un ganador ante fallos. Las precondiciones quedan fuera del try. Los eventos se emiten tras RUNNING y FINISHED respectivamente; el reloj aumenta solo si continúa.

Ver [[Ciclo de vida del combate]], [[Try y catch]] y [[Decisiones técnicas]].
