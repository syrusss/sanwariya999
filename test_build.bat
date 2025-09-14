@echo off
echo ========================================
echo Testing DhanKalyanMatka Build
echo ========================================
echo.

echo Checking Java version...
java -version
echo.

echo Checking Gradle version...
./gradlew --version
echo.

echo Testing project build...
./gradlew clean
if %errorlevel% neq 0 (
    echo ❌ Clean failed
    pause
    exit /b 1
)

./gradlew assembleDebug
if %errorlevel% neq 0 (
    echo ❌ Build failed
    pause
    exit /b 1
)

echo.
echo ✅ Build successful! Project is ready for Android Studio.
echo.
echo Next steps:
echo 1. Open Android Studio
echo 2. Open this project folder
echo 3. Wait for Gradle sync
echo 4. Run the app
echo.
pause



