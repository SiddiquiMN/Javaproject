@echo off
setlocal

set "JAVA_CMD="
where java >nul 2>&1
if %errorlevel%==0 (
    set "JAVA_CMD=java"
) else (
    for /d %%D in ("%USERPROFILE%\.jdks\jdk-*" "C:\Program Files\Eclipse Adoptium\jdk-*" "C:\Program Files\Java\jdk*") do (
        if exist "%%~fD\bin\java.exe" (
            set "JAVA_CMD=%%~fD\bin\java.exe"
            goto :found_java
        )
    )
)

:found_java
if "%JAVA_CMD%"=="" (
    echo [ERROR] Java runtime not found. Please install JDK/JRE 8 or higher.
    pause
    exit /b 1
)

if not exist "dist\JavaApplication2.jar" (
    call build.bat
    if errorlevel 1 exit /b 1
)

"%JAVA_CMD%" -jar "dist\JavaApplication2.jar"
endlocal
