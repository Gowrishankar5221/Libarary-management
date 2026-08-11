package Com.lib;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Random;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;





public class register extends HttpServlet {

	

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		   
	    		
	    		String name = req.getParameter("name");
	    		String pass = req.getParameter("password");
	    		String loc = req.getParameter("location");
	    		String num = req.getParameter("mobile");
	    		
	    		
	    		System.out.println("Name : " + name);
	    		System.out.println(pass);
	    		System.out.println(loc);
	    		System.out.println(num);


	    	        Random random = new Random();
	    		    int generatedOtp = 1000+random.nextInt(9000);
	    		    
	    		    // Store register data and OTP temporarily
	    		    HttpSession session = req.getSession();
	    		    
	    		    
	    		    session.setAttribute("name", name);
	    	        session.setAttribute("password", pass);
	    	        session.setAttribute("location", loc);
	    	        session.setAttribute("mobile", num);
	    	        session.setAttribute("otp", String.valueOf(generatedOtp));
	    	        
	    	        
	    		    // otp print in console
	    		    System.out.println("OTP : "+generatedOtp);
	    		    
	    		    // Move to otp page
	    		    resp.sendRedirect("otp.html");
	    			

	    		
		
		
		
	}

	
	

}
