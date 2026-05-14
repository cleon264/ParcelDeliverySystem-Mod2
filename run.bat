@echo off
setlocal
set ROOT=%~dp0
if not exist "%ROOT%out\com\delivery\planning\Main.class" (
    echo Class files not found.  Running compile.bat first...
    call "%ROOT%compile.bat" || exit /b 1
)
java -cp "%ROOT%out" com.delivery.planning.Main %*
endlocal
