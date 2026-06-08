@echo off
REM Blood Donor Management System - Windows Runner

echo ================================
echo Blood Donor Management System
echo ================================
echo.

REM Create bin directory
if not exist "bin" mkdir bin

echo Compiling project...
javac -d bin -cp lib/* src/model/*.java src/database/*.java src/dao/*.java src/ui/*.java src/Main.java

if %errorlevel% equ 0 (
    echo Compilation successful!
    echo Starting application...
    echo.
    java -cp bin;lib/* Main
) else (
    echo Compilation failed!
    pause
)