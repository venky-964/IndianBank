package com.pack1;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
@WebServlet("/view")
public class ViewDetailsServlet extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException
    {
       HttpSession session =  req.getSession();
       if(session==null)
       {
           req.setAttribute("msg","Session Expired Login again");
           req.getRequestDispatcher("logout.jsp").forward(req,res);
       }
       else {
           LoginBean abean = new LoginBean();
           session.setAttribute("abean",abean);
           req.getRequestDispatcher("view.jsp").forward(req,res);
       }
    }
}
