@echo off
setlocal
set ROOT=%~dp0
if not exist "%ROOT%out" mkdir "%ROOT%out"
set LIST=%TEMP%\delivery-planning-sources.txt
del "%LIST%" 2>nul
for /r "%ROOT%src" %%f in (*.java) do echo %%f>>"%LIST%"
javac -d "%ROOT%out" -encoding UTF-8 @"%LIST%"
if errorlevel 1 ( echo Build FAILED. & exit /b 1 )
echo Build OK.  Class files are under out\.
endlocal
