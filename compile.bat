@echo off
echo =================================
echo Compiling Advanced Grading System
echo =================================
echo.

cd src
echo Compiling all Java files...
javac -d .. *.java model/*.java gui/*.java utils/*.java

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ✓ Compilation successful!
    echo.
    echo To run the application, use: java GradingSystemApp
    echo Or simply run: run.bat
) else (
    echo.
    echo ✗ Compilation failed! Please check for errors.
)

echo.
pause
