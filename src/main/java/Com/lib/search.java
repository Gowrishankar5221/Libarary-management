package Com.lib;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import Com.DTO.Books;


public class search extends HttpServlet {
	String url = "jdbc:mysql://localhost:3306/servlet";
	String un = "root";
	String pwd = "root";

	Connection connection = null;
	Statement statement = null;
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
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		 resp.setContentType("text/html");
	        PrintWriter out = resp.getWriter();

	        int bookId = Integer.parseInt(req.getParameter("bookId"));

	        String query = "SELECT * FROM books WHERE id = ?";

	        try {
	            PreparedStatement ps = connection.prepareStatement(query);
	            ps.setInt(1, bookId);

	            ResultSet res = ps.executeQuery();

	            out.println("<html>");
	            out.println("<head>");
	            out.println("<title>Book Details</title>");

	            out.println("<style>");
	            out.println("body{font-family:Arial;margin:0;padding:40px;color:white;"
	                    + "background:linear-gradient(135deg,#0f172a,#1e3a8a,#0f766e);}");
	            out.println("h1,h3{text-align:center;}");
	            out.println("table{width:90%;margin:30px auto;border-collapse:collapse;"
	                    + "background:#36518c;box-shadow:0 5px 15px rgba(0,0,0,.25);}");
	            out.println("th,td{padding:14px;text-align:center;"
	                    + "border:1px solid rgba(255,255,255,.2);}");
	            out.println("th{background:#1e3a8a;color:white;}");
	            out.println("tr:hover{background:#4665a5;}");
	            out.println("</style>");

	            out.println("</head>");
	            out.println("<body>");

	            out.println("<h1>Book Details</h1>");

	            if (res.next()) {

	                out.println("<table>");

	                out.println("<tr>");
	                out.println("<th>ID</th>");
	                out.println("<th>Book Name</th>");
	                out.println("<th>Author</th>");
	                out.println("<th>Category</th>");
	                out.println("<th>Price</th>");
	                out.println("<th>Quantity</th>");
	                out.println("<th>Status</th>");
	                out.println("</tr>");

	                out.println("<tr>");
	                out.println("<td>" + res.getInt("id") + "</td>");
	                out.println("<td>" + res.getString("bname") + "</td>");
	                out.println("<td>" + res.getString("aname") + "</td>");
	                out.println("<td>" + res.getString("category") + "</td>");
	                out.println("<td>" + res.getInt("bprice") + "</td>");
	                out.println("<td>" + res.getInt("bquan") + "</td>");
	                out.println("<td>" + res.getString("status") + "</td>");
	                out.println("</tr>");

	                out.println("</table>");

	            } else {
	                out.println("<h3>Book ID not found.</h3>");
	            }

	            out.println("</body>");
	            out.println("</html>");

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
