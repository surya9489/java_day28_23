package com.student;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class EditStudentServlet
 */
//@WebServlet("/EditStudentServlet")
public class EditStudentServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public EditStudentServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		int Id =Integer.parseInt(request.getParameter("Id"));
		
		try
		{
			Connection conn = DBConnection.getConnection();
			
			String sql = (" SELECT * FROM Student WHERE Id =? ");
			
			PreparedStatement ps = conn.prepareStatement(sql);
			
			ps.setInt(1, Id);
			
			ResultSet rs = ps.executeQuery();
			
			request.setAttribute("student", rs);
			
			RequestDispatcher rd = request.getRequestDispatcher("editStudent.jsp");
			
			rd.forward(request, response);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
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
			Connection conn = DBConnection.getConnection();
			
			String sql = ("UPDATE Student SET Name=?,Email=?,Course=? WHERE Id =? ");
			
			PreparedStatement ps = conn.prepareStatement(sql);
			
			ps.setString(1, Name);
			ps.setString(2, Email);
			ps.setString(3, Course);
			ps.setInt(4, Id);
			
			int i = ps.executeUpdate();
			
			if(i>0)
			{
				response.sendRedirect("listStudent.jsp");
			}
			else
			{
				 response.getWriter().println("Update Failed ");
			}
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
	}

}
