@echo off
echo ========================================
echo Fixing ViewModelProviders Imports
echo ========================================
echo.

echo This script will fix all ViewModelProviders imports
echo by replacing them with ViewModelProvider
echo.

echo Starting to fix files...
echo.

REM Fix all Java files in the project
for /r "app\src\main\java" %%f in (*.java) do (
    echo Fixing: %%f
    powershell -Command "(Get-Content '%%f') -replace 'import androidx\.lifecycle\.ViewModelProviders;', 'import androidx.lifecycle.ViewModelProvider;' | Set-Content '%%f'"
    powershell -Command "(Get-Content '%%f') -replace 'ViewModelProviders\.of', 'ViewModelProvider.of' | Set-Content '%%f'"
)

echo.
echo ========================================
echo All ViewModelProviders imports fixed!
echo ========================================
echo.
echo Now try building the project again:
echo ./gradlew assembleDebug
echo.
pause


