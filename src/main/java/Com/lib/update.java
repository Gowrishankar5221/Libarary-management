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

public class update extends HttpServlet {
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
		String bn = req.getParameter("bookName");
		String an = req.getParameter("authorName");
		String category = req.getParameter("category");
		String price = req.getParameter("price");
		String quantity = req.getParameter("quantity");
		String status = req.getParameter("status");

		System.out.println(bn);
		System.out.println(an);
		System.out.println(category);
		System.out.println(price);
		System.out.println(quantity);
		System.out.println(status);

		try {

			String in = "UPDATE books SET bname=?, aname=?, category=?,bprice=?, bquan=?, status=? WHERE id=?";

			statement = connection.prepareStatement(in);

			
			statement.setString(1, bn);
			statement.setString(2, an);
			statement.setString(3, category);
			statement.setString(4, price);
			statement.setString(5, quantity);
			statement.setString(6, status);
			statement.setString(7, id);

			int ex = statement.executeUpdate();

			if (ex == 1) {
				req.getRequestDispatcher("update.html").forward(req, resp);
				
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
