package com.student;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class DeleteStudentServlet
 */
//@WebServlet("/DeleteStudentServlet")
public class DeleteStudentServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DeleteStudentServlet() {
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
			
			Connection con = DBConnection.getConnection();
			
			String sql = (" DELETE FROM Student WHERE Id =? ");
			
			PreparedStatement ps = con.prepareStatement(sql);
			
			ps.setInt(1, Id);
			
			int i=ps.executeUpdate();
			
			if(i>0)
			{
				System.out.println(" STUDENT DELETED SUCCESSFULLY");
			}
			else
			{
				System.out.println(" ID NOT FOUND ");
			}
			
			response.sendRedirect("list");
			ps.close();
			con.close();
				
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
		
		
		
		
		
	}

}
