import javax.servlet.*;
import javax.servlet.http.*;


import java.io.*;
import java.sql.*;

public class Login extends HttpServlet {

    public void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        res.setContentType("text/html");
        PrintWriter pw = res.getWriter();
        String user_type=req.getParameter("User-type");//  <option value="User">User</option>
                                                       //   <option value="Admin">Admin</option>
        String name = req.getParameter("name");
        String pass = req.getParameter("password");
        

        try {
            boolean found=false;
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521:xe", "system", "system");
            if(user_type.equals("User")){
            
            PreparedStatement ps = con.prepareStatement("select * from employee");
                ResultSet rs=ps.executeQuery();
                while (rs.next()) {
                    if(rs.getString(1).equals(name)&&rs.getString(2).equals(pass)){
                     found=true;
                     break;
                    }
                }
                if (found) {
                     
                     res.sendRedirect("admin_login1.html?name=" + name);

                }
                else{
                     res.sendRedirect("login.html?error=invalid");
                }
               
                
            }
            
            else if(user_type.equals("Admin")){
                if(name.equals("Ahmad Hasan")&&pass.equals("ahmad@123")){
                     
                      res.sendRedirect("admin_login2.html" + name);
                }
                 res.sendRedirect("login.html?error=invalid");
            }
            
           

            

            
            

        } catch (Exception e) {
            pw.println("<br>Error: " + e);
        }

        pw.close();
    }
}
