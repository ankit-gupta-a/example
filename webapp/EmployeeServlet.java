import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class EmployeeServlet extends HttpServlet {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/company";
    private static final String DB_USER = "root";
    private static final String DB_PASS = "password";
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        displayAllEmployees(response);
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String empId = request.getParameter("empId");
        if (empId != null && !empId.trim().isEmpty()) {
            searchEmployee(empId, response);
        } else {
            displayAllEmployees(response);
        }
    }
    
    private void displayAllEmployees(HttpServletResponse response) throws IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
            
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM Employee");
            
            out.println("<html><body>");
            out.println("<h2>Employee List</h2>");
            out.println("<table border='1'>");
            out.println("<tr><th>EmpID</th><th>Name</th><th>Salary</th></tr>");
            
            while (rs.next()) {
                out.println("<tr>");
                out.println("<td>" + rs.getInt("EmpID") + "</td>");
                out.println("<td>" + rs.getString("Name") + "</td>");
                out.println("<td>" + rs.getDouble("Salary") + "</td>");
                out.println("</tr>");
            }
            
            out.println("</table>");
            out.println("<br><a href='employee.html'>Back to Search</a>");
            out.println("</body></html>");
            
            conn.close();
        } catch (Exception e) {
            out.println("<html><body><h2>Error: " + e.getMessage() + "</h2></body></html>");
        }
    }
    
    private void searchEmployee(String empId, HttpServletResponse response) throws IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
            
            PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Employee WHERE EmpID = ?");
            pstmt.setInt(1, Integer.parseInt(empId));
            ResultSet rs = pstmt.executeQuery();
            
            out.println("<html><body>");
            out.println("<h2>Employee Details</h2>");
            
            if (rs.next()) {
                out.println("<table border='1'>");
                out.println("<tr><th>EmpID</th><th>Name</th><th>Salary</th></tr>");
                out.println("<tr>");
                out.println("<td>" + rs.getInt("EmpID") + "</td>");
                out.println("<td>" + rs.getString("Name") + "</td>");
                out.println("<td>" + rs.getDouble("Salary") + "</td>");
                out.println("</tr>");
                out.println("</table>");
            } else {
                out.println("<p>No employee found with ID: " + empId + "</p>");
            }
            
            out.println("<br><a href='employee.html'>Back to Search</a>");
            out.println("</body></html>");
            
            conn.close();
        } catch (Exception e) {
            out.println("<html><body><h2>Error: " + e.getMessage() + "</h2></body></html>");
        }
    }
}