@echo off
echo Building Universal Rabbit Suite v7.0.0 Debug APK...
if exist gradlew.bat (
    call gradlew.bat assembleDebug
) else (
    where gradle >nul 2>nul
    if %ERRORLEVEL% NEQ 0 (
        echo Gradle is not on PATH. Please open this folder in Android Studio and click Build ^> Build APK^(s^).
        pause
        exit /b 1
    )
    call gradle assembleDebug
)
if %ERRORLEVEL% EQU 0 (
    echo.
    echo Build succeeded! APK location:
    echo app\build\outputs\apk\debug\app-debug.apk
)
pause
