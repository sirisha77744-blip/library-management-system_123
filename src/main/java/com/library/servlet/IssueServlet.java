package com.library.servlet;
import com.library.store.LibraryStore;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
@WebServlet("/issue")
public class IssueServlet extends HttpServlet {
 @Override protected void doPost(HttpServletRequest req,HttpServletResponse resp)throws ServletException,IOException{
  try{
   if("return".equals(req.getParameter("action")))LibraryStore.returnBook(Integer.parseInt(req.getParameter("id")));
   else LibraryStore.issue(Integer.parseInt(req.getParameter("book_id")),Integer.parseInt(req.getParameter("member_id")),req.getParameter("issue_date"),req.getParameter("due_date"));
   resp.sendRedirect(req.getContextPath()+"/issues.jsp");
  }catch(Exception e){throw new ServletException("Unable to issue/return book: "+e.getMessage(),e);}
 }
}
