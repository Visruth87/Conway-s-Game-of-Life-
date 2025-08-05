# Conway's Game of Life - JavaFX Edition

A beautiful and interactive implementation of John Conway's famous Game of Life cellular automaton, built with JavaFX for a modern user experience.

## About Conway's Game of Life

The Game of Life is a cellular automaton devised by mathematician John Conway in 1970. It consists of a grid of cells that evolve through generations based on simple rules, often creating complex and fascinating patterns.

### The Rules
1. **Survival**: Live cells with 2 or 3 neighbors survive
2. **Birth**: Dead cells with exactly 3 neighbors become alive  
3. **Death**: All other cells die or remain dead

Despite these simple rules, the Game of Life can produce incredibly complex behaviors and is considered a universal computational system.

## Features

### Interactive Controls
- **Click and drag** to draw live cells on the grid
- **Play/Pause** button to control the simulation
- **Step forward** one generation at a time
- **Speed slider** to control animation speed
- **Cell size slider** to zoom in and out
- **Clear** button to reset the grid

### Pattern Library
Pre-loaded with famous Game of Life patterns:
- **Glider** - The classic moving pattern
- **Lightweight Spaceship** - Faster moving pattern
- **Pulsar** - Beautiful oscillating pattern
- **Gosper Glider Gun** - Infinite glider generator
- **Beacon**, **Toad**, **Blinker** - Classic oscillators
- **Block**, **Beehive**, **Loaf**, **Boat** - Still life patterns

### Visual Features
- Modern dark theme with customizable colors
- Smooth animations and responsive UI
- Real-time generation and population counters
- Grid toggle for better visibility
- Trail mode to visualize cell history

## Quick Start

### Prerequisites
- Windows 10/11
- Java 11 or higher

### Installation & Running

1. **Install JavaFX** (first time only):
   ```cmd
   install-javafx.bat
   ```

2. **Run the Game of Life**:
   ```cmd
   run-game-of-life.bat
   ```

That's it! The game will compile and launch automatically.

### Alternative Setup
If you prefer using an IDE:
1. Open the project in IntelliJ IDEA or Eclipse
2. Add JavaFX library to the project classpath
3. Run `SimpleGameOfLifeApp.main()`

## How to Play

1. **Draw Patterns**: Click and drag on the grid to create initial patterns
2. **Choose Presets**: Select famous patterns from the dropdown menu
3. **Start Simulation**: Click the "Play" button to begin evolution
4. **Experiment**: Try different patterns and see how they evolve
5. **Customize**: Adjust colors, speed, and cell size to your preference

### Interesting Patterns to Try
- Start with a **Glider** and watch it travel across the screen
- Place multiple **Gliders** and see them interact
- Try the **Gosper Glider Gun** for infinite pattern generation
- Experiment with random configurations using the "Random" button

## Building from Source

### Using Gradle
```cmd
# Clean and build
gradlew clean build

# Run the application
gradlew javafxRun
```

### Manual Compilation
```cmd
# Compile (after installing JavaFX)
javac --module-path "path/to/javafx/lib" --add-modules javafx.controls,javafx.fxml,javafx.swing -d build src/main/java/com/example/gameoflife/*.java

# Run
java --module-path "path/to/javafx/lib" --add-modules javafx.controls,javafx.fxml,javafx.swing -cp build com.example.gameoflife.SimpleGameOfLifeApp
```

## Project Structure

```
Conway-Game-of-Life/
├── src/main/java/com/example/gameoflife/
│   ├── GameOfLife.java              # Core game logic and rules
│   └── SimpleGameOfLifeApp.java     # JavaFX user interface
├── src/main/resources/
│   └── styles.css                   # UI styling and themes
├── gradle/wrapper/                  # Gradle wrapper files
├── .gitignore                       # Git ignore rules
├── build.gradle                     # Build configuration
├── settings.gradle                  # Gradle settings
├── gradlew.bat                      # Gradle wrapper script
├── install-javafx.bat              # JavaFX installation helper
├── run-game-of-life.bat            # Main launcher script
└── README.md                       # This file
```

## Technical Details

### Dependencies
- **Java 11+** with module system support
- **JavaFX 17.0.2** (controls, fxml, swing modules)
- **Gradle 8.5** for build management

### Architecture
- **GameOfLife.java**: Implements Conway's rules and grid management
- **SimpleGameOfLifeApp.java**: JavaFX application with full UI controls
- **Modular design**: Clean separation between game logic and presentation

### Performance
- Optimized for grids up to 100×75 cells (7,500 cells)
- Smooth animations at 60 FPS
- Efficient neighbor counting algorithms
- Memory-conscious grid management

## Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## Educational Value

This implementation is perfect for:
- **Learning cellular automata** concepts
- **Understanding emergent behavior** in simple systems
- **Exploring JavaFX** application development
- **Studying algorithm optimization** techniques
- **Discovering mathematical beauty** in computational systems

## License

This project is open source and available under the MIT License. Feel free to use, modify, and distribute.

## Acknowledgments

- **John Conway** - Creator of the Game of Life
- **JavaFX Community** - For excellent documentation and examples
- **Cellular Automata Researchers** - For discovering and cataloging patterns

---

*Experience the wonder of Conway's Game of Life - where simple rules create infinite complexity!* 