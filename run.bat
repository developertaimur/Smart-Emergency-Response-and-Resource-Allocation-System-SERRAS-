@echo off
echo ============================================
echo SERRAS - Smart Emergency Response System
echo ============================================
echo.
echo Creating bin directory...
if not exist bin mkdir bin

echo.
echo Compiling all Java files...
echo This may take a moment...
echo.

javac -d bin -sourcepath src src/*.java src/datastructures/*.java src/models/*.java src/utils/*.java src/system/*.java src/gui/*.java

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ✓ Compilation successful!
    echo.
    echo Press any key to run the application...
    pause > nul
    echo.
    echo Starting SERRAS...
    echo.
    java -cp bin Main
) else (
    echo.
    echo ✗ Compilation failed. Please check the errors above.
    echo.
    pause
)
