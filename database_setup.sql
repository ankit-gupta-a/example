-- Database setup for Employee Management System
CREATE DATABASE IF NOT EXISTS company;
USE company;

CREATE TABLE Employee (
    EmpID INT PRIMARY KEY,
    Name VARCHAR(100) NOT NULL,
    Salary DECIMAL(10,2) NOT NULL
);

INSERT INTO Employee VALUES 
(1, 'John Doe', 50000.00),
(2, 'Jane Smith', 60000.00),
(3, 'Mike Johnson', 55000.00);

-- Database setup for Student Attendance Portal
CREATE DATABASE IF NOT EXISTS school;
USE school;

CREATE TABLE Attendance (
    ID INT AUTO_INCREMENT PRIMARY KEY,
    StudentID VARCHAR(20) NOT NULL,
    Date DATE NOT NULL,
    Status VARCHAR(10) NOT NULL
);