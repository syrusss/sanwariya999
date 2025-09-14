@echo off
echo ========================================
echo Switching API to Production
echo ========================================
echo.

echo This script will change the API base URL back to production
echo.

echo Updating API configuration...
echo.

REM Update the BASE_URL in AppConfig.java back to production
powershell -Command "(Get-Content 'app\src\main\java\com\kolkataffplayResultAp\Connection\AppConfig.java') -replace 'public static String BASE_URL = \".*\";', 'public static String BASE_URL = \"https://kolkataffofficial.online/adminkolkataff/\";' | Set-Content 'app\src\main\java\com\kolkataffplayResultAp\Connection\AppConfig.java'"

echo.
echo ========================================
echo API Configuration Updated!
echo ========================================
echo.
echo Base URL changed back to: https://kolkataffofficial.online/adminkolkataff/
echo.
echo The app will now use production APIs
echo.
pause


