package com.pack1;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
@WebServlet("/ms")
public class RegistrarionServlet extends HttpServlet {
    public void doPost(HttpServletRequest req, HttpServletResponse res)throws ServletException, IOException
    {

        RegistrationBean sbean = new RegistrationBean();
        sbean.setAccNumber(req.getParameter("anumber"));
        sbean.setUname(req.getParameter("uname"));
        sbean.setUpwd(req.getParameter("upwd"));
        String a = req.getParameter("anumber");
        boolean x = new RegistrationDAO().getData(a);
        if(x)
        {
            int rowcount = new CredentialsDAO().addDetails(req.getParameter("anumber"),req.getParameter("uname"),
                    req.getParameter("upwd"));
            if(rowcount>0) {
                req.setAttribute("msg1", "Your registration is successfully completed");
                req.getRequestDispatcher("index.jsp").forward(req, res);
            }
        }
        else
        {
            req.setAttribute("msg","your Entered Invalid accountnumber");
            req.getRequestDispatcher("registrationlogout.jsp").forward(req,res);
        }
    }

}
