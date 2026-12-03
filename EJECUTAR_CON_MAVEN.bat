@echo off
cd /d "%~dp0"
where mvn >nul 2>nul
if errorlevel 1 (
 echo Maven no esta en PATH. Abre pom.xml en IntelliJ y sigue README.md.
 pause
 exit /b 1
)
call mvn clean verify
if errorlevel 1 (
 echo Fallaron las pruebas o la compilacion. Revisa el error anterior.
 pause
 exit /b 1
)
call mvn spring-boot:run
pause
