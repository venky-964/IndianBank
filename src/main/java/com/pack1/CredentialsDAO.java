package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class CredentialsDAO {
    public static int addDetails(String anumber,String uname,String upwd) {
        int rowcount = 0;
        try {
            Connection con = DBConnect.getCon();
            PreparedStatement stmt = con.prepareStatement("insert into logindetails values(?,?,?)");
            stmt.setString(1, anumber);
            stmt.setString(2, uname);
            stmt.setString(3, upwd);
            rowcount = stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return rowcount;
    }
}
