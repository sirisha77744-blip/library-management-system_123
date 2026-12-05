<%@ page contentType="text/html;charset=UTF-8" %><%if(session.getAttribute("username")==null){response.sendRedirect("index.jsp");return;}%>
<!DOCTYPE html><html><head><title>Dashboard</title><link rel="stylesheet" href="style.css"></head><body><header><h1>Library Management System</h1><a href="logout">Logout</a></header><main>
<h2>Welcome, <%=session.getAttribute("username")%></h2><section class="tiles"><a class="tile" href="books.jsp">Book Management</a><a class="tile" href="members.jsp">Member Management</a><a class="tile" href="issues.jsp">Issue / Return Books</a></section>
<p class="notice">No database is used. Data is kept in memory and resets when Tomcat restarts.</p></main></body></html>
