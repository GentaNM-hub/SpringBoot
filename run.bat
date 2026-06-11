@echo off
echo Starting Toko API...
start "Toko API" java -jar "%~dp0build\libs\toko-api-0.0.1-SNAPSHOT.jar"
timeout /t 5 /nobreak >nul
echo.
echo Starting Pinggy tunnel...
ssh -p 443 -R0:localhost:8080 a.pinggy.io
pause
