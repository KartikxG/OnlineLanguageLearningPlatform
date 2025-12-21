@echo off
echo Downloading sqlite-jdbc JAR from Maven Central...
powershell -Command "Invoke-WebRequest -OutFile 'sqlite-jdbc-3.36.0.3.jar' -Uri 'https://repo1.maven.org/maven2/org/xerial/sqlite-jdbc/3.36.0.3/sqlite-jdbc-3.36.0.3.jar'"
if exist sqlite-jdbc-3.36.0.3.jar ( echo Download complete ) else ( echo Download failed. Please download manually. )
pause
