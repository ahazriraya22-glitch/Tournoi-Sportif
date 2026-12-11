@echo off
setlocal
cd /d "%~dp0"
set "SF_DB_MODE=local"
where mvn >nul 2>&1 || (echo Maven introuvable. Installez Maven ou utilisez Eclipse. & pause & exit /b 1)
call mvn clean package
if errorlevel 1 (pause & exit /b 1)
if not defined CATALINA_HOME set /p "CATALINA_HOME=Chemin du dossier Tomcat 10.1 : "
if not exist "%CATALINA_HOME%\bin\catalina.bat" (echo Tomcat introuvable. & pause & exit /b 1)
set "CATALINA_BASE=%CATALINA_HOME%"
copy /Y "target\tournoi-sportif.war" "%CATALINA_HOME%\webapps\tournoi-sportif.war" || exit /b 1
echo Ouvrir http://localhost:8080/tournoi-sportif/ apres demarrage.
call "%CATALINA_HOME%\bin\catalina.bat" run
pause
