@echo off
echo ========================================
echo DhanKalyanMatka - Android Studio Setup
echo ========================================
echo.

echo Checking prerequisites...
echo.

REM Check if Java is installed
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ❌ Java is not installed or not in PATH
    echo Please install JDK 11 or 17
    echo Download from: https://adoptium.net/
    pause
    exit /b 1
) else (
    echo ✅ Java is installed
)

REM Check if Android Studio is installed
if exist "C:\Program Files\Android\Android Studio\bin\studio64.exe" (
    echo ✅ Android Studio is installed
) else (
    echo ❌ Android Studio is not installed
    echo Please install Android Studio from: https://developer.android.com/studio
    pause
    exit /b 1
)

echo.
echo ========================================
echo Project Setup Instructions
echo ========================================
echo.
echo 1. Open Android Studio
echo 2. Select "Open an existing Android Studio project"
echo 3. Navigate to this folder: %CD%
echo 4. Click "OK" to open the project
echo 5. Wait for Gradle sync to complete
echo 6. If sync fails, try these steps:
echo    - File → Invalidate Caches and Restart
echo    - After restart, sync project again
echo.
echo 7. Once sync is successful:
echo    - Build → Clean Project
echo    - Build → Rebuild Project
echo.
echo 8. Run the app:
echo    - Connect an Android device or start an emulator
echo    - Click the "Run" button (green play icon)
echo.
echo ========================================
echo Troubleshooting
echo ========================================
echo.
echo If you encounter errors:
echo - Ensure you have Android SDK 34 installed
echo - Check that Build Tools 34.0.0 is installed
echo - Verify internet connection for dependency downloads
echo - Make sure JDK version is 11 or 17
echo.
echo For more help, check RELEASE_NOTES.md
echo.
echo ========================================
echo Press any key to open Android Studio...
echo ========================================
pause >nul

REM Try to open Android Studio
if exist "C:\Program Files\Android\Android Studio\bin\studio64.exe" (
    echo Opening Android Studio...
    start "" "C:\Program Files\Android\Android Studio\bin\studio64.exe"
) else (
    echo Please open Android Studio manually
)

echo.
echo Setup complete! Follow the instructions above.
pause



