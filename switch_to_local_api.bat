@echo off
echo ========================================
echo Switching API to Local Development
echo ========================================
echo.

echo This script will change the API base URL to local
echo.

set /p LOCAL_IP="Enter your local IP address (e.g., 192.168.1.100): "
set /p LOCAL_PORT="Enter your local port (e.g., 8080): "

echo.
echo Updating API configuration...
echo.

REM Update the BASE_URL in AppConfig.java
powershell -Command "(Get-Content 'app\src\main\java\com\kolkataffplayResultAp\Connection\AppConfig.java') -replace 'public static String BASE_URL = \".*\";', 'public static String BASE_URL = \"http://%LOCAL_IP%:%LOCAL_PORT%/\";' | Set-Content 'app\src\main\java\com\kolkataffplayResultAp\Connection\AppConfig.java'"

echo.
echo ========================================
echo API Configuration Updated!
echo ========================================
echo.
echo New Base URL: http://%LOCAL_IP%:%LOCAL_PORT%/
echo.
echo Next steps:
echo 1. Ensure your local server is running on port %LOCAL_PORT%
echo 2. Make sure your device/emulator can access http://%LOCAL_IP%:%LOCAL_PORT%/
echo 3. Test the app - it should now use your local APIs
echo.
echo To switch back to production, run: switch_to_production_api.bat
echo.
pause


