@echo off
setlocal

mvn -B -ntp clean package
if errorlevel 1 exit /b %errorlevel%

java -jar target\hello.jar
exit /b %errorlevel%
