package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class JDBC {

    public static String getOtpFromDatabase() {

        String otp = null;   //  Must initialize

        // SQL Server Connection URL
        String url ="jdbc:sqlserver://10.132.164.234:1435;databaseName=Spkl_UserManagement;encrypt=false;loginTimeout=30;";

        String username = "sa";
        String password = "SWIE@123";

        try {

            // Load Driver (Optional in new JDBC versions but OK)
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");

            // Create Connection
            Connection conn =
                    DriverManager.getConnection(url, username, password);

            System.out.println("Connected to Microsoft SQL Server!");

            // Create Statement
            Statement stmt = conn.createStatement();

            // Query
            String query ="SELECT fld_otp FROM [dbo].[tbl_TrnsUsers] " +"WHERE fld_email='nivesh.pant@11idemia.com' " + "AND fld_isnew=1 " +"AND Fld_CreatedDate BETWEEN DATEADD(MINUTE,-1,GETDATE()) AND GETDATE()";

            ResultSet rs = stmt.executeQuery(query);

            if (rs.next()) {

                otp = rs.getString("fld_otp");

            }

            // Close resources
            rs.close();
            stmt.close();
            conn.close();

        }

        catch (Exception e) {

            e.printStackTrace();

        }

        return otp;

    }


    public static void main(String[] args) {

        String otp = getOtpFromDatabase();

        if (otp != null) {

            System.out.println("Retrieved OTP : " + otp);

        }

        else {

            System.out.println("No OTP found in the database.");

        }

    }

}