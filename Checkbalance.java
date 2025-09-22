import javax.servlet.*;
import javax.servlet.http.*;

import java.io.*;
import java.sql.*;

public class Checkbalance extends HttpServlet {

    public void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        res.setContentType("text/html");
        PrintWriter pw = res.getWriter();

       
       
        String accParam = req.getParameter("account_no");

        if (accParam == null || accParam.trim().isEmpty()) {
            pw.println("Error: Account number is required.");
            return;
        }

        long acc_no;
        try {
            acc_no = Long.parseLong(accParam);
            System.out.println("Checking balance for account: " + acc_no);
        } catch (NumberFormatException e) {
            pw.println("Error: Invalid account number format.");
            return;
        }
        

        try {
          
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe", "system", "system");

            PreparedStatement ps = con.prepareStatement("SELECT balance FROM accountdata WHERE accountno = ?");
            ps.setLong(1, acc_no); 
            ResultSet rs = ps.executeQuery();
             if (rs.next()) {
                  pw.print("balance ="+rs.getString(1));
           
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
