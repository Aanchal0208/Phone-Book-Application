<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="com.conn.DbConnection" import="com.entity.Contact" import="dao.ContactDAO" import="java.util.*" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Phone Book Application</title>
<link rel="stylesheet" href="component/style.css">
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
<h1 style="text-align:center;">View Contact Details</h1>

<% String errormsg=(String)session.getAttribute("failedmsg");
if(errormsg!=null) {
%>
    <p style="color:red; text-align:center;"><%=errormsg %></p>
<%
    session.removeAttribute("failedmsg");
}
%>

<%
if(user != null) {
    ContactDAO cdao = new ContactDAO(DbConnection.getconn());
    List<Contact> contact = cdao.getAllContact(user.getId());
    if (!contact.isEmpty()) {
%>
    <table class="contact-table">
        <thead>
            <tr>
                <th>Name</th>
                <th>Email</th>
                <th>Phone No</th>
                <th>About</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
<%
        for(Contact c : contact) {
%>
            <tr>
                <td><%= c.getName() %></td>
                <td><%= c.getEmail() %></td>
                <td><%= c.getPhoneno() %></td>
                <td><%= c.getAbout() %></td>
                <td>
                    <a href="edit.jsp?id=<%=c.getId() %>" class="edit-btn">Edit</a>
                    <a href="deleteServlet?id=<%=c.getId() %>" class="delete-btn">Delete</a>
                </td>
            </tr>
<%
        }
%>
        </tbody>
    </table>
<%
    } else {
%>
    <p style="text-align:center;">No contacts found.</p>
<%
    }
}
%>


<%@include file="component/footer.jsp" %>
</body>
</html>