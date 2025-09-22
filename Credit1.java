import javax.servlet.*;
import javax.servlet.http.*;

import java.io.*;
import java.sql.*;

public class Credit1 extends HttpServlet {

    public void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        res.setContentType("text/html");
        PrintWriter pw = res.getWriter();

        long acc_no = Long.parseLong(req.getParameter("name"));
        long credit_amount = Long.parseLong(req.getParameter("Amount"));

        try {
          
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe", "system", "system");

            PreparedStatement ps = con.prepareStatement("SELECT * FROM accountdata WHERE accountno = ?");
            ps.setLong(1, acc_no); 
            ResultSet rs = ps.executeQuery();
             if (rs.next()) {
            long amount = Long.parseLong(rs.getString(8));
            amount = credit_amount + amount;
            PreparedStatement ps1 = con.prepareStatement("UPDATE accountdata SET  BALANCE  = ? WHERE ACCOUNTNO = ?");
           ps1.setLong(1, amount); 
           ps1.setLong(2, acc_no);
            int rowsUpdated = ps1.executeUpdate();

        if (rowsUpdated > 0) {
            pw.print("Balance updated successfully.");
            pw.print("<br>New balance will be "+amount);

        } else {
          pw.print("Update failed. Account not found.");
        }
           
        }
           else{

            pw.println("account not found");
           }

        } catch (Exception e) {
            pw.println("<br>Error: " + e);
        }

        pw.close();
    }
}
