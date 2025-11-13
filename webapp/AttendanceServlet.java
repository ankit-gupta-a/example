import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class AttendanceServlet extends HttpServlet {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/school";
    private static final String DB_USER = "root";
    private static final String DB_PASS = "password";
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String studentId = request.getParameter("studentId");
        String date = request.getParameter("date");
        String status = request.getParameter("status");
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
            
            PreparedStatement pstmt = conn.prepareStatement(
                "INSERT INTO Attendance (StudentID, Date, Status) VALUES (?, ?, ?)");
            pstmt.setString(1, studentId);
            pstmt.setString(2, date);
            pstmt.setString(3, status);
            
            int result = pstmt.executeUpdate();
            
            out.println("<html><body>");
            if (result > 0) {
                out.println("<h2>Attendance Recorded Successfully!</h2>");
                out.println("<p>Student ID: " + studentId + "</p>");
                out.println("<p>Date: " + date + "</p>");
                out.println("<p>Status: " + status + "</p>");
            } else {
                out.println("<h2>Failed to record attendance</h2>");
            }
            out.println("<br><a href='attendance.jsp'>Record Another Attendance</a>");
            out.println("</body></html>");
            
            conn.close();
        } catch (Exception e) {
            out.println("<html><body>");
            out.println("<h2>Error: " + e.getMessage() + "</h2>");
            out.println("<a href='attendance.jsp'>Try Again</a>");
            out.println("</body></html>");
        }
    }
}