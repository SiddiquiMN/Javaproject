@echo off
setlocal enabledelayedexpansion
cd /d "%~dp0"

set "JAVAC_CMD="
set "JAR_CMD="

where javac >nul 2>&1
if %errorlevel%==0 (
    set "JAVAC_CMD=javac"
    set "JAR_CMD=jar"
) else (
    for /d %%D in ("%USERPROFILE%\.jdks\jdk-*" "C:\Program Files\Eclipse Adoptium\jdk-*" "C:\Program Files\Java\jdk*") do (
        if exist "%%~fD\bin\javac.exe" (
            set "JAVAC_CMD=%%~fD\bin\javac.exe"
            set "JAR_CMD=%%~fD\bin\jar.exe"
            goto :found_jdk
        )
    )
)

:found_jdk
if "%JAVAC_CMD%"=="" (
    echo [ERROR] JDK not found. Please install JDK 8 or higher and add it to PATH.
    exit /b 1
)

echo Using compiler: %JAVAC_CMD%
if not exist "build\classes" mkdir "build\classes"
if not exist "dist\lib" mkdir "dist\lib"

copy /y "lib\*.jar" "dist\lib\" >nul

set "CP="
for %%J in (lib\*.jar) do (
    if "!CP!"=="" (
        set "CP=%%J"
    ) else (
        set "CP=!CP!;%%J"
    )
)

"%JAVAC_CMD%" -source 8 -target 8 -encoding UTF-8 -cp "!CP!" -d "build\classes" src\javaapplication2\*.java
if errorlevel 1 (
    echo [ERROR] Compilation failed.
    exit /b 1
)

if not exist "build\classes\javaapplication2" mkdir "build\classes\javaapplication2"
copy /y "src\javaapplication2\*.png" "build\classes\javaapplication2\" >nul
copy /y "src\javaapplication2\*.jpg" "build\classes\javaapplication2\" >nul

> "build\manifest.mf" echo Manifest-Version: 1.0
>> "build\manifest.mf" echo Main-Class: javaapplication2.NewJFrame
set "FIRST=1"
for %%J in (dist\lib\*.jar) do (
    if "!FIRST!"=="1" (
        >> "build\manifest.mf" echo Class-Path: lib/%%~nxJ
        set "FIRST=0"
    ) else (
        >> "build\manifest.mf" echo   lib/%%~nxJ
    )
)

"%JAR_CMD%" cfm "dist\JavaApplication2.jar" "build\manifest.mf" -C "build\classes" .
if errorlevel 1 (
    echo [ERROR] JAR packaging failed.
    exit /b 1
)

echo [SUCCESS] Built dist\JavaApplication2.jar
endlocal
