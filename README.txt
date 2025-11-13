QUICK START GUIDE
=================

1. INSTALL PREREQUISITES:
   - Java JDK 8+ (set JAVA_HOME)
   - Apache Tomcat 9 (download from apache.org)
   - MySQL Server (download from mysql.com)
   - MySQL JDBC Driver (mysql-connector-java.jar)

2. SETUP DATABASE:
   - Start MySQL server
   - Run: mysql -u root -p
   - Execute: source database_setup.sql

3. DEPLOY APPLICATION:
   - Edit setup.bat with correct paths
   - Run: setup.bat
   - Copy webapp folder to TOMCAT_HOME/webapps/myapp/
   - Start Tomcat: TOMCAT_HOME/bin/startup.bat

4. ACCESS APPLICATIONS:
   - Login: http://localhost:8080/myapp/login.html
   - Employee: http://localhost:8080/myapp/employee.html  
   - Attendance: http://localhost:8080/myapp/attendance.jsp

5. TEST CREDENTIALS:
   - Username: admin
   - Password: password

TROUBLESHOOTING:
- Check Tomcat logs in logs/catalina.out
- Verify MySQL connection settings in servlet files
- Ensure JDBC driver is in WEB-INF/lib/