package com.student;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class AddStudentServlet
 */
//@WebServlet("/AddStudentServlet")
public class AddStudentServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AddStudentServlet() {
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
		
		int Id =Integer.parseInt(request.getParameter("Id"));
		String Name=request.getParameter("Name");
		String Email=request.getParameter("Email");
		String Course=request.getParameter("Course");
		
		try
		{
			
			Connection con = DBConnection.getConnection();
			
			String sql=("INSERT INTO Student(Id,Name,Email,Course)VALUES(?,?,?,?)");
			
			PreparedStatement ps = con.prepareStatement(sql);
			
			ps.setInt(1, Id);
			ps.setString(2, Name);
			ps.setString(3, Email);
			ps.setString(4, Course);
			
			
			ps.executeUpdate();
			
			response.sendRedirect("list");
			ps.close();
			con.close();
				
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}

}
