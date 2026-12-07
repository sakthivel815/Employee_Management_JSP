package controller;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.StaffModel;
import service.StaffService;
 
@WebServlet("/StaffRegister")

public class StaffRegisterController extends HttpServlet  {

	StaffService staffService = new StaffService();
    @Override
    public void doPost(HttpServletRequest request,HttpServletResponse response) {

        String id = request.getParameter("id");
        String name = request.getParameter("name");
        String role = request.getParameter("role");
        String password = request.getParameter("password");
        String email = request.getParameter("email");

        StaffModel staffmodel = new StaffModel(id, name, role, password,email);
        String result = staffService.staffregisterlogic(staffmodel);

        response.setContentType("text/html");
        PrintWriter out = null;
		try {
			out = response.getWriter();
		} catch (IOException e) {
			
			e.printStackTrace();
		}
        out.println("<h1 style='color:green'>" + result + "</h1>");
    }
}