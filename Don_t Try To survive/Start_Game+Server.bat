@echo off
title Survival Local Host Environment
echo Kompilacja plików źródłowych...
if not exist bin mkdir bin
javac -d bin -sourcepath src src/main/Main.java

echo [HOST] Odpalanie serwera w trybie Headless...
start "Survival_Server_Process" java -Djava.awt.headless=true -Xms512M -Xmx1G -cp "bin;lib/*" main.Main

timeout /t 2 /nobreak >nul

echo [HOST] Odpalanie klienta gry...
java -Xms512M -Xmx2G -cp "bin;lib/*" main.Main
pause