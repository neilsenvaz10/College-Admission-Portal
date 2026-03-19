@echo off
echo Cleaning old class files...
if exist out rmdir /s /q out
mkdir out

echo Compiling Java source files...
javac -d out -cp "lib\*" src\*.java
if %ERRORLEVEL% neq 0 (
    echo Compilation failed!
    pause
    exit /b %ERRORLEVEL%
)

echo Starting Application...
java -cp "out;lib\*" MainApplication
pause
