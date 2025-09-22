import javax.servlet.*;
import javax.servlet.http.*;

import java.io.*;
import java.sql.*;
import java.util.Random;

public class NewAccount extends HttpServlet {

    public void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        res.setContentType("text/html");
        PrintWriter pw = res.getWriter();
        String uname = req.getParameter("name");
        String adnum = req.getParameter("AdharNo");
        String email = req.getParameter("email");
        String cnum = req.getParameter("contactno");
        String acc_type = req.getParameter("account_type");
        int balance = Integer.parseInt(req.getParameter("submit-balance"));
        String gender = req.getParameter("gender");
        String fname = req.getParameter("fathername");
        String update = "";
        Random random = new Random();
        String s = "1234567890";
        
        char[] otp = new char[11];
        for (int index = 0; index < 11; index++) {
            otp[index] = s.charAt(random.nextInt(s.length()));
        }
        String strArray[] = new String[otp.length];
        for (int index = 0; index < otp.length; index++) {
            strArray[index] = String.valueOf(otp[index]);
        }
        String res1 = "";
        for (String num : strArray) {
            res1 += num;
        }
        
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe", "system", "system");
            PreparedStatement ps = con.prepareStatement("insert into accountdata values(?,?,?,?,?,?,?,?,?,?)");

            ps.setString(1, uname); // NAME (VARCHAR2)
            ps.setLong(2, Long.parseLong(res1)); // ACCOUNTNO (NUMBER)
            ps.setLong(3, Long.parseLong(adnum)); // ADHAR (NUMBER)
            ps.setLong(4, Long.parseLong(cnum)); // MOBILENO (NUMBER)
            ps.setString(5, email); // EMAIL (VARCHAR2)
            ps.setString(6, fname); // FATHERNAME (VARCHAR2)
            ps.setString(7, acc_type); // ACCOUNTTYPE (VARCHAR2)
            ps.setInt(8, balance); // BALANCE (NUMBER)
            ps.setString(9, gender); // GENDER (VARCHAR2)
            ps.setString(10, update); // UPDATEDATA (VARCHAR2, can be "")

           int a= ps.executeUpdate(); // ✅ Use executeUpdate for INSERT
           if (a>0) {
                System.out.println("data recieved succes");
           } else {
             System.out.println("data does'nt recieved succes");
           }

            
            PreparedStatement ps1 = con.prepareStatement("select * from accountdata where ACCOUNTNO=?");
            ps1.setLong(1, Long.parseLong(res1)); // or setString(1, res1) if ACCOUNTNO is VARCHAR2
            ResultSet rs = ps1.executeQuery();

            while (rs.next()) {
                pw.println("<br>name=" + rs.getString(1));
                pw.println("<br>Account No=" + rs.getString(2));
                pw.println("<br>Adhar No=" + rs.getString(3));
                pw.println("<br>Mobile No=" + rs.getString(4));
                pw.println("<br>E-mail=" + rs.getString(5));

                pw.println("<br>father Name=" + rs.getString(6));
                pw.println("<br>Account-Type=" + rs.getString(7));
                pw.println("<br>BAlance=" + rs.getString(8));
                pw.println("<br>gender=" + rs.getString(9));

            }
            pw.println("Reg Succesfully");

        } catch (Exception e) {
            e.printStackTrace(); // Console me dikhega
            pw.println("<br>Error: " + e);
        }
        pw.close();

    }

}
