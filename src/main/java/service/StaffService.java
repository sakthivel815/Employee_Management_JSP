package service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import model.StaffModel;


public class StaffService {

String insert="insert into stafftable(staffid,staffname,staffrole,staffpassword,staffemail)value(?,?,?,?,?)";

Dbconnection calldb=new Dbconnection();
Connection conn=calldb.dbconnection();

public String staffregisterlogic(StaffModel staffmodel) {
	String result=null;
	try {
		PreparedStatement ps=conn.prepareStatement(insert);
		ps.setString(1, staffmodel.getStaffid());
		ps.setString(2, staffmodel.getStaffname());
		ps.setString(3, staffmodel.getStaffrole());
		ps.setString(4,staffmodel.getStaffpassword());
		ps.setString(5,staffmodel.getStaffemail());

		   int row =ps.executeUpdate();
		   
		   if(row==1) {
			   System.out.println("Staff register successfull");
			   result="Staff register successfull";  
		   }
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		System.out.println(e.getMessage());
		result=e.getMessage();
	}
	return result;
}

String login="select * from stafftable where staffid =? and staffpassword=?";

public String loginlogic(StaffModel staffmodel) {
	String response=null;
	try {
		PreparedStatement ps= conn.prepareStatement(login);
		ps.setString(1, staffmodel.getStaffid());
		ps.setString(2, staffmodel.getStaffpassword());
	    ResultSet rs	=ps.executeQuery();

	if(rs.next())//1 row  
	{
		response="login successfull";
	}else {
		response="login failed";
	}
	
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		System.out.println(e.getMessage());
	   response=e.getMessage();
	}
return response;
}
}