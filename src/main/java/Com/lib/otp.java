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

public class otp extends HttpServlet {

	String url = "jdbc:mysql://localhost:3306/servlet";
	String un = "root";
	String pwd = "root";

	Connection connection = null;
	PreparedStatement statement = null;
	ResultSet res = null;
	

	@Override
	public void init() throws ServletException {

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			connection = DriverManager.getConnection(url, un, pwd);

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		resp.setContentType("text/html");
		PrintWriter writer = resp.getWriter();
		
		String eotp = req.getParameter("otp");

		HttpSession session = req.getSession();

		Object cotp = session.getAttribute("otp");

		String name = (String) session.getAttribute("name");
		String pass = (String) session.getAttribute("password");
		String loc = (String) session.getAttribute("location");
		String num = (String) session.getAttribute("mobile");

		// otp is wrong
		if (!eotp.equals(cotp)) {
			writer.println("<h2 style='text-align:center;color:red;'>Invalid OTP!</h2>");
			writer.println("<center><a href='otp.html'>Try Again</a></center>");
			return;
		}

		// otp is correct : insert data
		try {

			String in = "INSERT INTO members (name, password, loct,mobile) VALUES ( ?, ?, ?,?)";

			statement = connection.prepareStatement(in);

			statement.setString(1, name);
			statement.setString(2, pass);
			statement.setString(3, loc);
			statement.setString(4, num);

			int ex = statement.executeUpdate();

			if (ex == 1) {
				
				session.invalidate();

				writer.print("<h2 style='text-align:center;color:green;'>");
				writer.print("OTP Verified! Registration Successful.</h2>");

				req.getRequestDispatcher("login.html").include(req, resp);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@Override
	public void destroy() {
		try {
			connection.close();
			statement.close();
			res.close();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
//	@Override
//	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//
//		resp.setContentType("text/html");
//		PrintWriter writer = resp.getWriter();
//
//		String vo = req.getParameter("otp");
//
//		Random random = new Random();
//		int generatedOtp = 1000 + random.nextInt(9000);
//
//		System.out.println(generatedOtp);
//
//		if (vo.equals(generatedOtp)) {
//			req.getRequestDispatcher("http://localhost:8082/Libarary_management/register").forward(req, resp);
//		} else {
//			writer.print("In valid OTP");
//			req.getRequestDispatcher("http://localhost:8082/Libarary_management/register").include(req, resp);
//
//		}
//	}

}