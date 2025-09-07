package com.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.conn.DbConnection;
import com.entity.Contact;
import com.entity.User;

import dao.ContactDAO;

/**
 * Servlet implementation class addContactServlet
 */
@WebServlet("/addContactServlet")
public class addContactServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public addContactServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session2=request.getSession();
		User user=(User) session2.getAttribute("user");
		String userId=String.valueOf(user.getId());
		String name=request.getParameter("name");
		String email=request.getParameter("email");
		String phoneno=request.getParameter("phoneno");
		String about=request.getParameter("about");
		Contact c=new Contact(name,email,phoneno,about,userId);
		ContactDAO dao=new ContactDAO(DbConnection.getconn());
		
		HttpSession session=request.getSession();
		boolean f=dao.SaveContact(c);
		if(f)
		{
			session.setAttribute("sucssMsg","Your contact saved..." );
			response.sendRedirect("addContact.jsp");
		}
		else
		{
			session.setAttribute("failedMsg","Something is wrong on server..." );
			response.sendRedirect("addContact.jsp");
		}
	}

}
