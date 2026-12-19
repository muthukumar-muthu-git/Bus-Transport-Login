package transport;

import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

	String url = "jdbc:mysql://127.0.0.1:3306/bus_transport";
    String user = "root";
    String password = System.getenv("DB_PASSWORD");

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        String action = request.getParameter("action");
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String pass = request.getParameter("password");

        out.println("<html><body style='font-family:Arial;text-align:center;padding:50px;'>");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection con =
                    DriverManager.getConnection(url, user, password)) {

                if ("signup".equals(action)) {

                    String sql = "INSERT INTO passengers(name,email,password) VALUES(?,?,SHA2(?,256))";

                    try (PreparedStatement ps = con.prepareStatement(sql)) {
                        ps.setString(1, name);
                        ps.setString(2, email);
                        ps.setString(3, pass);
                        ps.executeUpdate();
                    }

                    out.println("<h1 style='color:green;'>Registration Successful!</h1>");
                    out.println("<a href='login.html'>Login Now</a>");

                } else if ("login".equals(action)) {

                    String sql = "SELECT id FROM passengers WHERE email=? AND password=SHA2(?,256)";

                    try (PreparedStatement ps = con.prepareStatement(sql)) {
                        ps.setString(1, email);
                        ps.setString(2, pass);

                        try (ResultSet rs = ps.executeQuery()) {
                            if (rs.next()) {
                                out.println("<h1 style='color:green;'>Login Successful!</h1>");
                                out.println("<h2>Welcome to Bus Transport System</h2>");
                            } else {
                                out.println("<h1 style='color:red;'>Invalid Email or Password</h1>");
                                out.println("<a href='login.html'>Try Again</a>");
                            }
                        }
                    }

                } else {
                    out.println("<h2>Invalid Request</h2>");
                }
            }

        } catch (Exception e) {
            log("Database operation failed", e);
            out.println("<h2 style='color:red;'>Database Error</h2>");
        }

        out.println("<hr>");
        out.println("<p>Register Number:25adda33</p>");
        out.println("<p>Server Time: " + new java.util.Date() + "</p>");
        out.println("</body></html>");
    }
}