package com.pack1;
import com.sun.net.httpserver.HttpPrincipal;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
@WebServlet("/fs")
public class LoginServlet extends HttpServlet {
    public void doPost(HttpServletRequest req, HttpServletResponse res)throws ServletException, IOException
    {
       LoginBean lbean = new LoginDAO().checkCustomerLogin(req.getParameter("anumber"),req.getParameter("uname"),
               req.getParameter("upwd"));
      if(lbean!=null)
      {
          HttpSession session = req.getSession();
          session.setAttribute("lbean",lbean);
          RequestDispatcher rd = req.getRequestDispatcher("login.jsp");
          rd.forward(req,res);
      }
      else
      {
          req.setAttribute("msg","Invalid Login Credentials");
          RequestDispatcher rd = req.getRequestDispatcher("loginhome.jsp");
          rd.forward(req,res);

      }


    }
}
