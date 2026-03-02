@echo off
echo Building Common Library...
cd common-library
call mvn clean install
if %errorlevel% neq 0 (
    echo Error building common-library. Please ensure Maven is installed and in your PATH.
    exit /b %errorlevel%
)
cd ..

echo Building API Gateway...
cd api-gateway
call mvn clean package -DskipTests
if %errorlevel% neq 0 exit /b %errorlevel%
cd ..

echo Building Order Service...
cd order-service
call mvn clean package -DskipTests
if %errorlevel% neq 0 exit /b %errorlevel%
cd ..

echo Building Payment Service...
cd payment-service
call mvn clean package -DskipTests
if %errorlevel% neq 0 exit /b %errorlevel%
cd ..

echo Building Notification Service...
cd notification-service
call mvn clean package -DskipTests
if %errorlevel% neq 0 exit /b %errorlevel%
cd ..

echo All services built successfully!
