# RPG Mazmorra

**RPG de mazmorras con combate automático por equipos, desarrollado en Java.**

RPG Mazmorra es un proyecto personal inspirado en juegos como *Time Walker: Dark World*, donde los personajes combaten automáticamente según sus estadísticas, equipamiento y formación.

El proyecto tiene como objetivo profundizar en programación orientada a objetos, estructuras de datos, arquitectura de software y desarrollo de videojuegos, mientras se construye progresivamente una primera versión jugable (MVP).

## Estado actual

El motor de combate automático ya es funcional y permite simular enfrentamientos entre equipos desde la consola. La vista de combate en JavaFX ya está conectada al motor: escenario 3 vs. 3, tarjetas con nombre, icono y nombre del arma, barra de vida y HP con un decimal, avance con un `Timeline` proporcional, caídos atenuados y marcados, banner de resultado y vista de resultados opcional (**Ver resultados** / **Volver al combate**). Pendiente del MVP visual: reinicio por reconstrucción.

## Demostración del combate

Cada combatiente actúa según su velocidad de ataque, mientras que la formación determina la prioridad de los objetivos.

Ejemplo de una simulación 3 vs. 3 (registro histórico abreviado):

```text
[560 ms] Archer ataca a Bandit: 8,57 de daño.
[590 ms] Hunter ataca a Warrior: 7,33 de daño.
[770 ms] Bandit ataca a Warrior: 10,00 de daño.
[840 ms] Warrior ataca a Bandit: 11,43 de daño.
[910 ms] Sorcerer ataca a Warrior: 8,67 de daño.
[1000 ms] Mage ataca a Bandit: 10,00 de daño.
...
[8890 ms] Archer ataca a Sorcerer: 10,91 de daño.
El ganador es el equipo aliado
```

Los tiempos corresponden a una simulación, no a tiempo real de espera.

## Funcionalidades implementadas

### Entidades y estadísticas

- Personajes con vida, resistencia, fuerza, agilidad, maná y velocidad de ataque.
- Cálculo de daño efectivo según la resistencia del objetivo.
- Organización de combatientes en equipos aliados y enemigos.

### Armas y equipamiento

- Armas físicas, a distancia y mágicas.
- Requisitos de fuerza para equipar armas.
- Durabilidad, reparación y desgaste durante los ataques.
- Fragmentación permanente y armas especiales con durabilidad infinita.
- Bloqueo de cambios de equipamiento durante el combate.

### Motor de combate automático

- Enfrentamientos por equipos con ataques programados individualmente.
- Simulación por intervalos de 10 ms y selección automática de objetivos.
- Resolución de victorias y empates, con un límite de 60 segundos simulados.
- Sistema de eventos independiente de la presentación, con registro de combate en consola.

### Interfaz JavaFX (vista de combate)

- Escenario 3 vs. 3 con fuente única en `rpg.setup`: `ScenarioFactory.createDefault()` crea combatientes y armas nuevos en cada llamada.
- Tarjetas por combatiente con nombre, icono por tipo de arma (`⚔️`, `🏹`, `🔮`) y nombre del arma, barra de vida y HP numérico con un decimal. Al romperse un arma, su nombre pasa a `Shard of ...`.
- Avance proporcional: `Timeline` de 200 ms que ejecuta 50 ticks de 10 ms del motor (escala en constantes de `TableTest`).
- `CombatViewListener` sincroniza las tarjetas con los eventos del motor mediante un `Map<Combatant, CombatantCard>`.
- Los caídos permanecen en su sitio, atenuados y marcados con texto.
- Banner inferior con victoria, derrota o empate y duración simulada.
- Informe final `CombatSummary` (snapshot inmutable con `CombatantSummary` por combatiente) y vista `ResultsView` opcional con resultado, duración en segundos y ambos equipos; navegación con **Ver resultados** / **Volver al combate** sin abrir otra ventana ni reiniciar el combate.
- Pendiente: botón **Reiniciar** por reconstrucción.

### Formaciones automáticas

Los equipos se organizan según el tipo de arma equipada.

| Posición | Tipo de arma | Prioridad |
| --- | --- | ---: |
| Primera línea | Física | 0 |
| Segunda línea | A distancia | 1 |
| Retaguardia | Bastón | 2 |

Cada atacante selecciona al primer combatiente vivo del equipo contrario siguiendo el orden de formación. De esta manera, los personajes de primera línea protegen a los de retaguardia.

## Cómo ejecutar el proyecto

### Requisitos

- Java JDK 25.
- Apache Maven.
- IntelliJ IDEA (opcional).

### Instalación y ejecución

1. Clonar el repositorio:

```bash
git clone https://github.com/Blazerscvc/rpg-mazmorra.git
cd rpg-mazmorra
```

2. Compilar el proyecto:

```bash
mvn compile
```

3. Ejecutar el combate por consola:

```bash
java -cp target/classes rpg.main.Main
```

4. Ejecutar la vista de combate JavaFX:

```bash
mvn javafx:run
```

El plugin `javafx-maven-plugin` está configurado en `pom.xml` con `rpg.ui.TableTest` como clase principal. La vista usa por defecto el escenario 3 vs. 3 de `ScenarioFactory`.

### Desde IntelliJ IDEA

Abrir el proyecto, cargar la configuración de Maven y ejecutar el método `main()` de la clase `rpg.main.Main` (consola) o `rpg.ui.TableTest` (interfaz JavaFX).

## Roadmap

### Fase 1 — Fundamentos del combate

- [x] Entidades y estadísticas.
- [x] Armas y equipamiento.
- [x] Formaciones automáticas.
- [x] Motor de combate automático y sistema de eventos.
- [x] Validación del funcionamiento del motor.

### Fase 2 — MVP jugable

- [ ] Interfaz gráfica inicial con JavaFX (en curso: vista de combate 3 vs. 3, iconos, informe y resultados funcionales; falta reinicio).
- [ ] Preparación del equipo antes del combate.
- [ ] Exploración sencilla de mazmorras.
- [ ] Progresión básica y recompensas.
- [ ] Ciclo jugable de preparación, combate y recompensa.

### Fase 3 — Expansiones futuras

- Habilidades y tiempos de reutilización.
- Inventario, botín y mejoras de equipo.
- Estrategias avanzadas de combate y formaciones personalizadas.
- Movimiento en escenarios 2D.
- Enemigos especiales y jefes.
- Guardado y carga de partidas.

## Tecnologías

| Tecnología | Uso |
| --- | --- |
| Java 25 | Lógica del juego |
| Maven | Compilación y gestión del proyecto |
| IntelliJ IDEA | Entorno de desarrollo |
| Git y GitHub | Control de versiones |
| JavaFX (vista de combate) | Interfaz gráfica |

## Documentación

La documentación técnica, las decisiones de diseño y los apuntes de aprendizaje se encuentran en la carpeta `docs`, organizada para su consulta en Obsidian.

[Índice de documentación](docs/Inicio%20-%20RPG%20Mazmorra.md) · [Roadmap](docs/03%20-%20Desarrollo/Roadmap%20del%20MVP.md) · [Pruebas](docs/05%20-%20Pruebas/Pruebas%20de%20combate.md) · [Vista de combate](docs/01%20-%20Sistemas/Interfaz/Vista%20de%20combate%20JavaFX.md) · [Interfaz del MVP](docs/04%20-%20Decisiones%20t%C3%A9cnicas/Interfaz%20del%20MVP.md)

## Licencia

Todos los derechos reservados. Véase el archivo [LICENSE](LICENSE).
