@echo off
setlocal
cd /d "%~dp0"
where java >nul 2>nul
if errorlevel 1 (
  echo Bitte Java 21 installieren: https://adoptium.net
  pause
  exit /b 1
)
if not exist ".gradle-local\gradle-8.12\bin\gradle.bat" (
  powershell -NoProfile -Command "$ErrorActionPreference='Stop'; New-Item -ItemType Directory -Force '.gradle-local' | Out-Null; Invoke-WebRequest 'https://services.gradle.org/distributions/gradle-8.12-bin.zip' -OutFile '.gradle-local/gradle.zip'; Expand-Archive -LiteralPath '.gradle-local/gradle.zip' -DestinationPath '.gradle-local' -Force"
  if errorlevel 1 goto failed
)
call ".gradle-local\gradle-8.12\bin\gradle.bat" build
if errorlevel 1 goto failed
echo Fertig: build\libs\serverblocker-1.2.0.jar
echo Nicht die -sources.jar verwenden.
pause
exit /b 0
:failed
echo Build fehlgeschlagen. Bitte die Meldungen oben pruefen.
pause
exit /b 1
