package com.library.servlet;
import com.library.store.LibraryStore;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
@WebServlet("/books")
public class BookServlet extends HttpServlet {
 @Override protected void doPost(HttpServletRequest req,HttpServletResponse resp)throws ServletException,IOException{
  try{
   String action=req.getParameter("action");
   if("delete".equals(action))LibraryStore.deleteBook(Integer.parseInt(req.getParameter("id")));
   else LibraryStore.addBook(req.getParameter("title"),req.getParameter("author"),req.getParameter("category"),Integer.parseInt(req.getParameter("quantity")));
   resp.sendRedirect(req.getContextPath()+"/books.jsp");
  }catch(Exception e){throw new ServletException("Unable to process book details: "+e.getMessage(),e);}
 }
}
