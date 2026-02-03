package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginDAO {
    public LoginBean checkCustomerLogin(String a,String b,String c)
    {
        LoginBean lbean = null;
        try
        {
            Connection con = DBConnect.getCon();
            PreparedStatement stmt = con.prepareStatement("select * from logindetails where accountnumber=? " +
                    "and username=? and password = ?");
            stmt.setString(1,a);
            stmt.setString(2,b);
            stmt.setString(3,c);
            ResultSet rs = stmt.executeQuery();
            if(rs.next())
            {
                    PreparedStatement stmt1 = con.prepareStatement("select * from accountdetails where accountnumber = ?");
                    stmt1.setString(1,a);
                    ResultSet rs1 = stmt1.executeQuery();
                    if(rs1.next())
                    {
                        lbean = new LoginBean();
                        lbean.setFname(rs1.getString(1));
                        lbean.setLname(rs1.getString(2));
                        lbean.setAccnumber(rs1.getString(3));
                        lbean.setBranch(rs1.getString(4));
                        lbean.setIfsccode(rs1.getString(5));
                        lbean.setAcctype(rs1.getString(6));
                        lbean.setPannumber(rs1.getString(7));
                        lbean.setAtmnumber(rs1.getString(8));
                        lbean.setMobile(rs1.getString(9));
                        lbean.setAddress(rs1.getString(10));
                        lbean.setBalance(rs1.getString(11));
                    }


            }
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
        return lbean;
    }
}
