@echo off
echo === Java Web Applications (Console Version) ===
echo.

REM Compile all Java files
echo Compiling applications...
javac -cp "mysql-connector-java.jar" *.java

echo.
echo Choose application to run:
echo 1. Login Application
echo 2. Employee Management
echo 3. Attendance Portal
echo.
set /p choice="Enter choice (1-3): "

if "%choice%"=="1" (
    echo.
    java LoginApp
) else if "%choice%"=="2" (
    echo.
    java -cp ".;mysql-connector-java.jar" EmployeeApp
) else if "%choice%"=="3" (
    echo.
    java -cp ".;mysql-connector-java.jar" AttendanceApp
) else (
    echo Invalid choice!
)

pause