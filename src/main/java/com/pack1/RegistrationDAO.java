package com.pack1;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
public class RegistrationDAO {
    public boolean getData(String a) {
        try {
            Connection con = DBConnect.getCon();
            PreparedStatement stmt = con.prepareStatement("select * from accountdetails where accountnumber = ?");
            stmt.setString(1,a);

            ResultSet rs  = stmt.executeQuery();
            if(rs.next())
            {
               return true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
