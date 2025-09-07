package com.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.conn.DbConnection;
import com.entity.User;

import dao.UserDAO;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public LoginServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String email=request.getParameter("email");
		String password=request.getParameter("password");
		UserDAO dao=new UserDAO(DbConnection.getconn());
		User u=dao.UserLogin(email, password);
		HttpSession session=request.getSession();
		if(u!=null)
		{
			session.setAttribute("user",u);
			response.sendRedirect("index.jsp");
		}
		else
		{
			session.setAttribute("invalidmsg","Invalid Email and Password");
			response.sendRedirect("login.jsp");
		}
	}

}
