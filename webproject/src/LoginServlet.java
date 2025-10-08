import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        
        Connection connection = null;
        
        try {
            DBConnection.getDBConnection();
            connection = DBConnection.connection;
            
            // Check if user exists with this email
            String sql = "SELECT * FROM myTable WHERE EMAIL = ?";
            PreparedStatement preparedStmt = connection.prepareStatement(sql);
            preparedStmt.setString(1, email);
            
            ResultSet rs = preparedStmt.executeQuery();
            
            if (rs.next()) {
                // User found
                String userName = rs.getString("MYUSER");
                
                response.setContentType("text/html");
                PrintWriter out = response.getWriter();
                out.println("<html><body>");
                out.println("<h2>Login Successful!</h2>");
                out.println("<p>Welcome back, " + userName + "</p>");
                out.println("</body></html>");
            } else {
                // User not found
                response.setContentType("text/html");
                PrintWriter out = response.getWriter();
                out.println("<html><body>");
                out.println("<h2>Login Failed</h2>");
                out.println("<p>User not found. <a href='register.html'>Register here</a></p>");
                out.println("</body></html>");
            }
            
            connection.close();
            
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }
    }
}