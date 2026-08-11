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


public class Login extends HttpServlet {

	String url = "jdbc:mysql://localhost:3306/servlet";
	String un = "root";
	String pwd = "root";

	Connection connection = null;
	PreparedStatement statement = null;
	ResultSet res = null;
	PrintWriter writer = null;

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
		writer = resp.getWriter();

		String un = req.getParameter("username");
		String pass = req.getParameter("password");

		System.out.println("Name : " + un);
		System.out.println("Password : " + pass);

		try {

			String s1 = "select * from members where name =? and password=?";

			statement = connection.prepareStatement(s1);

			statement.setString(1, un);
			statement.setString(2, pass);

			res = statement.executeQuery();

			if (res.next()) {
			    req.getRequestDispatcher("userdashboard.html").forward(req, resp);

			} else {
				writer.print("<h1>Invalid User Name &  Password</h1>");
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
					writer.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
	}

}
