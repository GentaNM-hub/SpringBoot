@echo off
echo Starting Pinggy tunnel to http://localhost:8080 ...
echo.
ssh -p 443 -R0:localhost:8080 a.pinggy.io
pause
