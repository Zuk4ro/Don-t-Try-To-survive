@echo off
title Survival Game Client
:: Wymuszenie startu z folderu, w którym znajduje się ten plik .bat
cd /d "%~dp0"

echo Czyszczenie starej kompilacji...
if exist bin rmdir /s /q bin
mkdir bin

echo Kompilacja wszystkich plikow zrodlowych...
javac -d bin -sourcepath src -cp "bin;lib/*" src\main\Main.java

if %errorlevel% neq 0 (
    echo --------------------------------------------------
    echo [BLAD] Kompilacja nie powiodla sie! Sprawdz bledy powyzej.
    pause
    exit /b
)

echo Uruchamianie gry (Klient)...
echo --------------------------------------------------
java -Xms512M -Xmx2G -cp "bin;lib/*" main.Main
pause