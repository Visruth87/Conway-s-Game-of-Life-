@echo off
echo ========================================
echo      Conway's Game of Life - JavaFX
echo ========================================
echo.

REM Check Java installation
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Java is not installed or not in PATH
    echo Please install Java 11 or higher and try again.
    echo.
    pause
    exit /b 1
)

echo Found Java installation.
echo.

REM Create build directory
if not exist "build" mkdir build
if not exist "build\main" mkdir build\main

echo Compiling Conway's Game of Life...
echo.

REM Compile with JavaFX
javac --module-path "C:\Users\2225255\javafx\javafx-sdk-17.0.2\lib" --add-modules javafx.controls,javafx.fxml,javafx.swing -d build\main src\main\java\com\example\gameoflife\GameOfLife.java src\main\java\com\example\gameoflife\SimpleGameOfLifeApp.java

if %errorlevel% neq 0 (
    echo Compilation failed!
    echo.
    echo This usually means JavaFX is not installed.
    echo Please run: install-javafx.bat
    echo.
    pause
    exit /b 1
)

echo Compilation successful!
echo.
echo ========================================
echo           GAME INSTRUCTIONS
echo ========================================
echo.
echo CONTROLS:
echo - Click and drag to draw live cells
echo - Press Play button to start simulation
echo - Use Speed slider to control animation speed
echo - Use Cell Size slider to zoom in/out
echo - Try preset patterns from the dropdown menu
echo.
echo PATTERNS AVAILABLE:
echo - Glider: Classic moving pattern
echo - Pulsar: Oscillating pattern
echo - Lightweight Spaceship: Fast moving pattern
echo - And many more classic patterns!
echo.
echo CONWAY'S RULES:
echo 1. Live cell with 2-3 neighbors survives
echo 2. Dead cell with exactly 3 neighbors becomes alive
echo 3. All other cells die or remain dead
echo.
echo Starting Conway's Game of Life...
echo.

java --module-path "C:\Users\2225255\javafx\javafx-sdk-17.0.2\lib" --add-modules javafx.controls,javafx.fxml,javafx.swing -cp build\main com.example.gameoflife.SimpleGameOfLifeApp

echo.
echo ========================================
echo    Game of Life session ended.
echo    Thanks for exploring cellular automata!
echo ========================================
pause
