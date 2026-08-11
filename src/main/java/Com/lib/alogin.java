package Com.lib;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class alogin extends HttpServlet {

	@Override
	public void init() throws ServletException {

	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		String un = req.getParameter("adminname");
		String pass = req.getParameter("password");

		System.out.println("Name : " + un);
//		System.out.println("Password : " + pass);

		String a1 = "Admin";
		String a2 = "admin123";

		if (a1.equals(un) && a2.equals(pass)) {
			req.getRequestDispatcher("dashboard.html").forward(req, resp);

		} else {
			req.getRequestDispatcher("alogin.html").include(req, resp);

		}
	}

	@Override
	public void destroy() {
		

	}
}
