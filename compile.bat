@echo off
set /p "fichier=Entrer le fichier a compiler: "
start javac ./%fichier%.java
if %errorlevel% neq 0 (
    echo Erreur de compilation.
) else (
    start java %fichier%
)