@echo off
setlocal enabledelayedexpansion

echo ========================================
echo    Automatic JavaFX Installation
echo ========================================
echo.

REM Check if running as administrator
net session >nul 2>&1
if %errorlevel% neq 0 (
    echo This script needs administrator privileges to install JavaFX.
    echo Please run as administrator or choose a user directory.
    echo.
    set "INSTALL_DIR=%USERPROFILE%\javafx"
    echo Installing to user directory: !INSTALL_DIR!
) else (
    set "INSTALL_DIR=C:\Program Files\Java\javafx-sdk-17.0.2"
    echo Installing to system directory: !INSTALL_DIR!
)

echo.
echo Checking Java installation...
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Java is not installed or not in PATH
    echo Please install Java 11 or higher first.
    pause
    exit /b 1
)

echo Java found. Proceeding with JavaFX installation...
echo.

REM Create installation directory
if not exist "!INSTALL_DIR!" (
    echo Creating directory: !INSTALL_DIR!
    mkdir "!INSTALL_DIR!" 2>nul
    if !errorlevel! neq 0 (
        echo Failed to create directory. Using current directory instead.
        set "INSTALL_DIR=%CD%\javafx-sdk-17.0.2"
        mkdir "!INSTALL_DIR!" 2>nul
    )
)

echo Downloading JavaFX SDK 17.0.2...
echo This may take a few minutes depending on your internet connection.
echo.

REM Download JavaFX SDK
set "DOWNLOAD_URL=https://download2.gluonhq.com/openjfx/17.0.2/openjfx-17.0.2_windows-x64_bin-sdk.zip"
set "ZIP_FILE=!INSTALL_DIR!\javafx-sdk.zip"

powershell -Command "& {[Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12; Invoke-WebRequest -Uri '%DOWNLOAD_URL%' -OutFile '%ZIP_FILE%' -UseBasicParsing}"

if !errorlevel! neq 0 (
    echo Failed to download JavaFX. Trying alternative method...
    echo.
    
    REM Try with curl if available
    curl -L -o "!ZIP_FILE!" "!DOWNLOAD_URL!"
    
    if !errorlevel! neq 0 (
        echo Download failed. Please check your internet connection.
        echo.
        echo Manual installation instructions:
        echo 1. Go to: https://openjfx.io/
        echo 2. Download JavaFX SDK 17.0.2
        echo 3. Extract to: !INSTALL_DIR!
        echo 4. Run this script again
        pause
        exit /b 1
    )
)

echo Download completed successfully!
echo.

echo Extracting JavaFX SDK...
powershell -Command "Expand-Archive -Path '%ZIP_FILE%' -DestinationPath '%INSTALL_DIR%' -Force"

if !errorlevel! neq 0 (
    echo Extraction failed. Trying alternative method...
    
    REM Try using tar (available in Windows 10+)
    tar -xf "!ZIP_FILE!" -C "!INSTALL_DIR!"
    
    if !errorlevel! neq 0 (
        echo Extraction failed. Please extract manually:
        echo 1. Navigate to: !INSTALL_DIR!
        echo 2. Extract javafx-sdk.zip
        echo 3. Run this script again
        pause
        exit /b 1
    )
)

echo Extraction completed!
echo.

REM Find the extracted folder
for /d %%i in ("!INSTALL_DIR!\javafx-sdk-*") do set "JAVAFX_PATH=%%i"

if "!JAVAFX_PATH!" == "" (
    echo Could not find extracted JavaFX folder. Please check extraction.
    pause
    exit /b 1
)

echo JavaFX installed to: !JAVAFX_PATH!
echo.

REM Clean up zip file
del "!ZIP_FILE!" 2>nul

echo Creating run script with JavaFX path...

REM Create a custom run script with the JavaFX path
(
echo @echo off
echo echo Starting Conway's Game of Life with JavaFX...
echo echo.
echo.
echo if not exist "build\simple" mkdir build\simple
echo.
echo echo Compiling...
echo javac --module-path "!JAVAFX_PATH!\lib" --add-modules javafx.controls,javafx.fxml,javafx.swing -d build\simple src\main\java\com\example\gameoflife\GameOfLife.java src\main\java\com\example\gameoflife\SimpleGameOfLifeApp.java
echo.
echo if %%errorlevel%% neq 0 ^(
echo     echo Compilation failed!
echo     pause
echo     exit /b 1
echo ^)
echo.
echo echo Compilation successful! Starting Game of Life...
echo echo.
echo echo Instructions:
echo echo - Click and drag to draw patterns
echo echo - Press Play to start simulation  
echo echo - Try preset patterns from dropdown
echo echo - Adjust speed and cell size with sliders
echo echo.
echo.
echo java --module-path "!JAVAFX_PATH!\lib" --add-modules javafx.controls,javafx.fxml,javafx.swing -cp build\simple com.example.gameoflife.SimpleGameOfLifeApp
echo.
echo echo.
echo echo Game session ended.
echo pause
) > run-with-javafx.bat

echo.
echo ========================================
echo    JavaFX Installation Complete! 
echo ========================================
echo.
echo JavaFX SDK installed to: !JAVAFX_PATH!
echo.
echo To run your Game of Life:
echo 1. Double-click: run-with-javafx.bat
echo 2. Or run: compile-and-run.bat
echo.
echo Testing installation...
echo.

REM Test the installation
echo Compiling test...
javac --module-path "!JAVAFX_PATH!\lib" --add-modules javafx.controls,javafx.fxml,javafx.swing -d build\simple src\main\java\com\example\gameoflife\GameOfLife.java src\main\java\com\example\gameoflife\SimpleGameOfLifeApp.java 2>nul

if !errorlevel! equ 0 (
    echo ✅ SUCCESS! JavaFX is working correctly.
    echo.
    echo Ready to run Game of Life!
    echo Double-click "run-with-javafx.bat" to start.
) else (
    echo ⚠️  Installation completed but test compilation failed.
    echo Please try running "run-with-javafx.bat" manually.
)

echo.
pause 