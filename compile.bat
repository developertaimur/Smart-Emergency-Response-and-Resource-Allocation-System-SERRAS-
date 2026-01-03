@echo off
echo ============================================
echo SERRAS - Manual Compilation
echo ============================================
echo.
echo Creating bin directory...
if not exist bin mkdir bin

echo.
echo Compiling data structures...
javac -d bin src/datastructures/*.java
if %ERRORLEVEL% NEQ 0 goto error

echo Compiling models...
javac -cp bin -d bin src/models/*.java
if %ERRORLEVEL% NEQ 0 goto error

echo Compiling utilities...
javac -cp bin -d bin src/utils/*.java
if %ERRORLEVEL% NEQ 0 goto error

echo Compiling system components...
javac -cp bin -d bin src/system/*.java
if %ERRORLEVEL% NEQ 0 goto error

echo Compiling GUI...
javac -cp bin -d bin src/gui/*.java
if %ERRORLEVEL% NEQ 0 goto error

echo Compiling Main...
javac -cp bin -d bin src/Main.java
if %ERRORLEVEL% NEQ 0 goto error

echo.
echo ✓ Compilation completed successfully!
echo.
echo To run the application, execute: java -cp bin Main
echo.
pause
exit /b 0

:error
echo.
echo ✗ Compilation error occurred.
echo.
pause
exit /b 1
