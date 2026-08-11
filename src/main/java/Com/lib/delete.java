package Com.lib;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class delete extends HttpServlet {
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

		String id = req.getParameter("bookId");
		

		System.out.println(id);
		
		try {

			String in = "DELETE FROM books WHERE id = ?";

			statement = connection.prepareStatement(in);

			statement.setString(1, id);
			

			int ex = statement.executeUpdate();

			if (ex == 1) {
				req.getRequestDispatcher("delete.html").forward(req, resp);
				
				resp.setContentType("text/html");
			    resp.getWriter().println(
			        "<script>alert('Book deleted successfully!'); window.location='dashboard.html';</script>");
			    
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
