@echo off
echo =================================
echo katakot matulog HAHAHAHAHA
echo =================================
echo.

echo Compiling Java files...
cd src
javac -d .. *.java model/*.java gui/*.java utils/*.java

if %ERRORLEVEL% EQU 0 (
    echo.
    echo Compilation successful!
    echo.
    echo Starting application...
    echo.
    cd ..
    java GradingSystemApp
) else (
    echo.
    echo Compilation failed! Please check for errors.
    echo.
    pause
)
