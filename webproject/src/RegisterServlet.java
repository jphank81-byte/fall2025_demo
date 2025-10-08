import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Get form parameters
        String firstName = request.getParameter("first_name");
        String lastName = request.getParameter("last_name");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String googleAccount = request.getParameter("google_account");
        
        String[] courses = request.getParameterValues("courses");
        String[] studyTimes = request.getParameterValues("study_times");
        String learningStyle = request.getParameter("learning_style");
        String groupSize = request.getParameter("group_size");

        // Convert arrays to strings for storage
        String coursesList = courses != null ? String.join(",", courses) : "";
        String studyTimesList = studyTimes != null ? String.join(",", studyTimes) : "";
        
        // Get database connection
        DBConnection.getDBConnection();
        Connection conn = DBConnection.connection;
        
        try {
            // Insert into User table
        	Connection connection = null;
            DBConnection.getDBConnection();
            connection = DBConnection.connection;
        	
         // Insert into myTable
            String sql = "INSERT INTO myTable (id, MYUSER, EMAIL, PHONE, COURSES, STUDY_TIMES, LEARNING_STYLE, GROUP_SIZE) VALUES (default, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement preparedStmt = connection.prepareStatement(sql);
            String fullName = firstName + " " + lastName;
            preparedStmt.setString(1, fullName);
            preparedStmt.setString(2, email);
            preparedStmt.setString(3, phone);
            preparedStmt.setString(4, coursesList);
            preparedStmt.setString(5, studyTimesList);
            preparedStmt.setString(6, learningStyle);
            preparedStmt.setString(7, groupSize);

            preparedStmt.execute();
            
            // Send success response
            PrintWriter out = response.getWriter();
            out.println("<html><body>");
            out.println("<h2>Registration Successful!</h2>");
            out.println("<p>Welcome, " + firstName + " " + lastName + "</p>");
            out.println("</body></html>");
            
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }
    }
}