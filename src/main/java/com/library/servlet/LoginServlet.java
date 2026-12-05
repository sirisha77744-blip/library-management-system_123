package com.library.servlet;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
@WebServlet("/login")
public class LoginServlet extends HttpServlet {
 @Override protected void doPost(HttpServletRequest req,HttpServletResponse resp)throws IOException {
  String u=req.getParameter("username"),p=req.getParameter("password");
  if("admin".equals(u)&&"admin123".equals(p)){
   req.getSession(true).setAttribute("username",u);resp.sendRedirect(req.getContextPath()+"/dashboard.jsp");
  } else resp.sendRedirect(req.getContextPath()+"/index.jsp?error=1");
 }
}
