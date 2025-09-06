@echo off
setlocal enabledelayedexpansion

echo ================================
echo  Deploying app.jar to docker folder
echo ================================

REM Buscar el jar en target (el primero que coincida)
for %%f in (target\\notifications-0.0.1.jar) do (
    set packageName=%%f
    goto :found
)

:found
echo JAR encontrado: %packageName%

REM Extraer versionid y versionname de acuerdo al nombre
REM Ejemplo esperado: ecommerce.springboot.backend-1.0.0.jar
for /f "tokens=2,3 delims=-." %%a in ("%packageName%") do (
    set versionid=%%a
    set versionname=%%b
)

set version=%versionid%-%versionname%
echo version: %version%

REM Copiar el JAR como app.jar en deployment
copy /Y "%packageName%" deployment\app.jar

set dockerImageName=notifications

REM Verificar si el contenedor está corriendo
for /f "tokens=1" %%i in ('docker ps -q --filter "ancestor=%dockerImageName%"') do (
    echo Deteniendo contenedor en ejecucion: %%i
    docker kill %%i
    docker rm %%i
)

echo Construyendo imagen docker...
docker build -t %dockerImageName%:latest .

echo Iniciando contenedor...
docker run -d -p 9020:9020 %dockerImageName%:latest

REM Obtener el ID de la imagen
for /f "tokens=1" %%i in ('docker images -q %dockerImageName%:latest') do (
    set dockerImageId=%%i
)

echo Imagen creada: %dockerImageId%

endlocal
pause
