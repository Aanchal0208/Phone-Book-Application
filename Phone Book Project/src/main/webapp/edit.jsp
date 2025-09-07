<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="com.conn.DbConnection" import="com.entity.Contact" import="dao.ContactDAO" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Phone Book Application</title>
</head>
<body>
<%@include file="component/navbar.jsp" %>
<%if(user==null)
	{
	String invalidmsg=(String)session.getAttribute("invalidmsg");
	response.sendRedirect("login.jsp");
	return;
	}
%>
<h1>Edit Contact Details</h1>
<% String errormsg=(String)session.getAttribute("failedmsg");
if(errormsg!=null)
{
%>
<p><%=errormsg %></p>
<%
session.removeAttribute("errormsg");
}
%>

<form action="EditServlet" method="post">
<%
int cid=Integer.parseInt(request.getParameter("id"));
ContactDAO cdao=new ContactDAO(DbConnection.getconn());
Contact c=cdao.getContactById(cid);
%>
<input type="hidden" name ="id" value="<%=c.getId() %>">
<input type="text" name="name" value="<%=c.getName() %>">
<input type="text" name="email" value="<%=c.getEmail() %>">
<input type="text" name="phoneno" value="<%=c.getPhoneno() %>">
<input type="text" name="about" value="<%=c.getAbout() %>">
<input type="submit" value="submit">
</form>

<%@include file="component/footer.jsp" %>
</body>
</html>