@echo off
setlocal
cd /d "%~dp0"
where docker >nul 2>&1 || (echo Installer et demarrer Docker Desktop. & pause & exit /b 1)
if not exist .env (
  copy .env.example .env >nul
  echo Modifier les deux mots de passe dans .env puis relancer.
  notepad .env
  exit /b 1
)
docker compose up -d --build
if errorlevel 1 (echo Echec. Consulter les messages ci-dessus. & pause & exit /b 1)
echo Ouvrir http://localhost:8081/tournoi-sportif/ apres demarrage.
echo Diagnostic : docker compose logs web
pause
