@echo off
if not exist bin mkdir bin
javac -cp ".;sqlite-jdbc-3.36.0.3.jar" -d bin src\model\*.java src\dao\*.java src\db\*.java src\threads\*.java src\gui\*.java src\main\Main.java
echo Compile finished. To run: java -cp "bin;sqlite-jdbc-3.36.0.3.jar" main.Main
pause
