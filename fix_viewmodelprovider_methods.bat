@echo off
echo ========================================
echo Fixing ViewModelProvider.of Method Calls
echo ========================================
echo.

echo This script will fix all ViewModelProvider.of method calls
echo to use the correct syntax for newer versions
echo.

echo Starting to fix files...
echo.

REM Fix all Java files in the project
for /r "app\src\main\java" %%f in (*.java) do (
    echo Fixing: %%f
    powershell -Command "(Get-Content '%%f') -replace 'ViewModelProvider\.of\(this\)', 'new ViewModelProvider(this)' | Set-Content '%%f'"
    powershell -Command "(Get-Content '%%f') -replace 'ViewModelProvider\.of\(getActivity\(\)\)', 'new ViewModelProvider(getActivity())' | Set-Content '%%f'"
    powershell -Command "(Get-Content '%%f') -replace 'ViewModelProvider\.of\(context\)', 'new ViewModelProvider(context)' | Set-Content '%%f'"
)

echo.
echo ========================================
echo All ViewModelProvider.of method calls fixed!
echo ========================================
echo.
echo Now try building the project again:
echo ./gradlew assembleDebug
echo.
pause


