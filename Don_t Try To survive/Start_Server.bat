@echo off
title Survival Dedicated Server
echo Czyszczenie starej kompilacji...
if exist bin rmdir /s /q bin
mkdir bin

echo Kompilacja wszystkich plikow zrodlowych...
:: Flaga --source-path informuje kompilator gdzie szukac zaleznosci, 
:: a wskazanie src\main\Main.java automatycznie pociagnie za soba i skompiluje wszystkie powiazane pliki .java
javac -d bin -sourcepath src -cp "bin;lib/*" src\main\Main.java

if %errorlevel% neq 0 (
    echo --------------------------------------------------
    echo [BLAD] Kompilacja nie powiodla sie! Sprawdz bledy powyzej.
    pause
    exit /b
)

echo Uruchamianie serwera dedykowanego (Headless)...
echo --------------------------------------------------
java -Djava.awt.headless=true -Xms512M -Xmx2G -cp "bin;lib/*" main.Main
pause