import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;

public class Signup extends HttpServlet {

    public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        res.setContentType("text/html");
        PrintWriter pw = res.getWriter();

        String name = req.getParameter("name");
        String pass = req.getParameter("Createpassword");
        String email = req.getParameter("email");
        String contact = req.getParameter("contactno");

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521:xe", "system", "system");

            PreparedStatement ps = con.prepareStatement(
                "insert into employee values(?,?,?,?)");
            ps.setString(1, name);
            ps.setString(2, pass);
            ps.setString(3, email);
            ps.setString(4, contact);

            ps.executeUpdate();

            RequestDispatcher rd = req.getRequestDispatcher("login.html");
            rd.include(req, res);
            pw.println("<br>Hey " + name + ", You are signed up!");

        } catch (Exception e) {
            pw.println("<br>Error: " + e);
        }

        pw.close();
    }
}