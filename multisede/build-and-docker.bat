@echo off
REM Script para compilar el proyecto y construir la imagen Docker

REM Compilar el proyecto y generar el JAR
call gradlew.bat build
IF %ERRORLEVEL% NEQ 0 (
    echo Fallo la compilacion de Gradle
    exit /b %ERRORLEVEL%
)

REM Construir la imagen Docker
REM Cambia "nombre-imagen" por el nombre que desees
call docker build -t multisede-app .
IF %ERRORLEVEL% NEQ 0 (
    echo Fallo la construccion de la imagen Docker
    exit /b %ERRORLEVEL%
)

echo Imagen Docker construida correctamente: multisede-app

