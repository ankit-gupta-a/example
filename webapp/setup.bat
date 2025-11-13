@echo off
echo Setting up Web Application...

REM Set paths (modify these according to your installation)
set JAVA_HOME=C:\Program Files\Java\jdk-11
set CATALINA_HOME=C:\apache-tomcat-9.0.65
set MYSQL_JAR=mysql-connector-java-8.0.33.jar

REM Compile servlets
echo Compiling servlets...
javac -cp "%CATALINA_HOME%\lib\servlet-api.jar;%MYSQL_JAR%" -d WEB-INF\classes *.java

REM Copy MySQL driver to lib
copy %MYSQL_JAR% WEB-INF\lib\

REM Create WAR file (optional)
jar -cvf myapp.war *

echo Setup complete!
echo.
echo To deploy:
echo 1. Copy this entire webapp folder to %CATALINA_HOME%\webapps\myapp\
echo 2. Start Tomcat: %CATALINA_HOME%\bin\startup.bat
echo 3. Access: http://localhost:8080/myapp/login.html
pause