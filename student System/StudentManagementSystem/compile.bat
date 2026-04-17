@echo off
echo Compiling Student Management System...

if exist out rmdir /s /q out
mkdir out

javac -sourcepath src -cp "lib\mysql-connector-j-9.0.0.jar" -d out src\Main.java

if %errorlevel% == 0 (
    echo.
    echo Compilation SUCCESSFUL!
    echo.
    echo Running application...
    java -cp "out;lib\mysql-connector-j-9.0.0.jar;src" Main
) else (
    echo.
    echo Compilation FAILED. Check errors above.
)
pause
