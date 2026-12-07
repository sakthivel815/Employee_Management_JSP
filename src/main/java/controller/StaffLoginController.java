package controller;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.StaffModel;
import service.StaffService;

@WebServlet("/login")
public class StaffLoginController extends HttpServlet{
	StaffModel staffmodel= new StaffModel();
	@Override
	public void doPost(HttpServletRequest request,HttpServletResponse response) throws IOException {
		String id=request.getParameter("id");
		String password= request.getParameter("password");
		
		staffmodel.setStaffid(id);
		staffmodel.setStaffpassword(password);
		
		StaffService staffService= new StaffService();
       String result=staffService.loginlogic(staffmodel);

		response.setContentType("text/html");
	PrintWriter out	=response.getWriter();
	out.println("<h1>"+result+"</h1>");
		
	}

}