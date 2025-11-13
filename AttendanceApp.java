import java.sql.*;
import java.util.Scanner;

public class AttendanceApp {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/school";
    private static final String DB_USER = "root";
    private static final String DB_PASS = "password";
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Student Attendance Portal ===");
        System.out.print("Student ID: ");
        String studentId = scanner.nextLine();
        
        System.out.print("Date (YYYY-MM-DD): ");
        String date = scanner.nextLine();
        
        System.out.print("Status (Present/Absent): ");
        String status = scanner.nextLine();
        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
            
            PreparedStatement pstmt = conn.prepareStatement(
                "INSERT INTO Attendance (StudentID, Date, Status) VALUES (?, ?, ?)");
            pstmt.setString(1, studentId);
            pstmt.setString(2, date);
            pstmt.setString(3, status);
            
            int result = pstmt.executeUpdate();
            
            if (result > 0) {
                System.out.println("\n*** Attendance Recorded Successfully! ***");
                System.out.println("Student ID: " + studentId);
                System.out.println("Date: " + date);
                System.out.println("Status: " + status);
            } else {
                System.out.println("Failed to record attendance");
            }
            
            conn.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        scanner.close();
    }
}