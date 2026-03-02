@echo off
echo Checking Prerequisites...

echo [1/3] Checking Java...
java -version
if %errorlevel% neq 0 (
    echo [ERROR] Java is not installed or not in PATH.
) else (
    echo [OK] Java found.
)

echo.
echo [2/3] Checking Maven...
mvn -version
if %errorlevel% neq 0 (
    echo [ERROR] Maven is not installed or not in PATH.
) else (
    echo [OK] Maven found.
)

echo.
echo [3/3] Checking Docker...
docker -v
if %errorlevel% neq 0 (
    echo [ERROR] Docker is not installed or not in PATH.
) else (
    echo [OK] Docker found.
)
pause
