@echo off
setlocal
cd /d "%~dp0"

set "JAVA_CMD="
for /f "delims=" %%P in ('where java 2^>nul') do (
    "%%P" -version >nul 2>&1
    if not errorlevel 1 (
        set "JAVA_CMD=%%P"
        goto :found_java
    )
)

for /d %%D in ("%USERPROFILE%\.jdks\jdk-*" "C:\Program Files\Eclipse Adoptium\jdk-*" "C:\Program Files\Java\jdk*" "C:\Program Files\Microsoft\jdk-*") do (
    if exist "%%~fD\bin\java.exe" (
        set "JAVA_CMD=%%~fD\bin\java.exe"
        goto :found_java
    )
)

:found_java
if "%JAVA_CMD%"=="" (
    echo [ERROR] Java runtime not found. Please install JDK/JRE 8 or higher.
    pause
    exit /b 1
)

if not exist "dist\JavaApplication2.jar" (
    call "%~dp0build.bat"
    if errorlevel 1 (
        pause
        exit /b 1
    )
)

"%JAVA_CMD%" -jar "dist\JavaApplication2.jar"
if errorlevel 1 (
    echo [ERROR] Application exited with error code %errorlevel%.
    pause
    exit /b 1
)
endlocal
