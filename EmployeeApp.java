import java.sql.*;
import java.util.Scanner;

public class EmployeeApp {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/company";
    private static final String DB_USER = "root";
    private static final String DB_PASS = "password";
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Employee Management System ===");
        System.out.println("1. View All Employees");
        System.out.println("2. Search Employee by ID");
        System.out.print("Choose option: ");
        
        int choice = scanner.nextInt();
        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
            
            if (choice == 1) {
                displayAllEmployees(conn);
            } else if (choice == 2) {
                System.out.print("Enter Employee ID: ");
                int empId = scanner.nextInt();
                searchEmployee(conn, empId);
            }
            
            conn.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        scanner.close();
    }
    
    private static void displayAllEmployees(Connection conn) throws SQLException {
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT * FROM Employee");
        
        System.out.println("\n=== Employee List ===");
        System.out.printf("%-5s %-15s %-10s%n", "ID", "Name", "Salary");
        System.out.println("--------------------------------");
        
        while (rs.next()) {
            System.out.printf("%-5d %-15s %-10.2f%n", 
                rs.getInt("EmpID"), 
                rs.getString("Name"), 
                rs.getDouble("Salary"));
        }
    }
    
    private static void searchEmployee(Connection conn, int empId) throws SQLException {
        PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Employee WHERE EmpID = ?");
        pstmt.setInt(1, empId);
        ResultSet rs = pstmt.executeQuery();
        
        System.out.println("\n=== Employee Details ===");
        if (rs.next()) {
            System.out.println("ID: " + rs.getInt("EmpID"));
            System.out.println("Name: " + rs.getString("Name"));
            System.out.println("Salary: " + rs.getDouble("Salary"));
        } else {
            System.out.println("No employee found with ID: " + empId);
        }
    }
}