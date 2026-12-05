package com.library.servlet;
import com.library.store.LibraryStore;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
@WebServlet("/members")
public class MemberServlet extends HttpServlet {
 @Override protected void doPost(HttpServletRequest req,HttpServletResponse resp)throws ServletException,IOException{
  try{
   if("delete".equals(req.getParameter("action")))LibraryStore.deleteMember(Integer.parseInt(req.getParameter("id")));
   else LibraryStore.addMember(req.getParameter("name"),req.getParameter("email"),req.getParameter("phone"));
   resp.sendRedirect(req.getContextPath()+"/members.jsp");
  }catch(Exception e){throw new ServletException("Unable to process member details: "+e.getMessage(),e);}
 }
}
