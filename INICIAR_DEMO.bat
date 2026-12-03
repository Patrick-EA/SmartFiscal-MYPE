@echo off
cd /d "%~dp0"
set "APP_JAR=target\smartfiscal-mype-1.0.0.jar"
if not exist "%APP_JAR%" (
  echo Primero ejecuta verify en el panel Maven de IntelliJ. Lee LEEME_PRIMERO.txt.
  pause
  exit /b 1
)
if exist "%JAVA_HOME%\bin\java.exe" (
  "%JAVA_HOME%\bin\java.exe" -jar "%APP_JAR%"
) else (
  java -jar "%APP_JAR%"
)
if errorlevel 1 echo Comprueba que Java 21 este disponible o usa Run en IntelliJ.
pause
