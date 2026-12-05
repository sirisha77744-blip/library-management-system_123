<%@ page contentType="text/html;charset=UTF-8" %><!DOCTYPE html><html><head><title>Library Login</title><link rel="stylesheet" href="style.css"></head><body>
<main class="login card"><h1>Library Management System</h1><p>Admin Login</p><%if("1".equals(request.getParameter("error"))){%><p class="error">Invalid username or password.</p><%}%>
<form action="login" method="post"><label>Username</label><input name="username" required><label>Password</label><input type="password" name="password" required><button>Login</button></form>
<p class="hint">Demo: admin / admin123</p></main></body></html>
