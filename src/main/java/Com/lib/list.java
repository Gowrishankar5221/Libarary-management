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
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import Com.DTO.Books;



public class list extends HttpServlet {
	
	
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
		

		try {
			Books book=null;
			ArrayList<Books> booksList = new ArrayList<Books>();

			String query = "SELECT * FROM books";
			statement = connection.createStatement();
			res = statement.executeQuery(query);

			while (res.next()) {
			    int id = res.getInt("id");
			    String bookName = res.getString("bname");
			    String authorName = res.getString("aname");
			    String category = res.getString("category");
			    String price = res.getString("bprice");
			    String quantity = res.getString("bquan");
			    String status = res.getString("status");
 
			     book = new Books(id, bookName, authorName, category, price, quantity, status);

			    booksList.add(book);
			}
			    resp.setContentType("text/html");
			    PrintWriter out = resp.getWriter();

			    out.println("<html><head><title>View All Books</title>");

			    out.println("<style>");
			    out.println("body{font-family:Arial;margin:0;padding:40px;color:white;"
			            + "background:linear-gradient(135deg,#0f172a,#1e3a8a,#0f766e);}");
			    out.println("h1{text-align:center;}");
			    out.println("table{width:90%;margin:auto;border-collapse:collapse;background:#36518c;"
			            + "box-shadow:0 5px 15px rgba(0,0,0,.25);}");
			    out.println("th,td{padding:14px;text-align:center;border:1px solid rgba(255,255,255,.2);}");
			    out.println("th{background:#1e3a8a;color:white;}");
			    out.println("tr:hover{background:#4665a5;}");
			    out.println("</style>");

			    out.println("</head><body>");

			    out.println("<h1>View All Books</h1>");
			    out.println("<table>");
			    out.println("<tr><th>ID</th><th>Book Name</th><th>Author</th>"
			            + "<th>Category</th><th>Price</th><th>Quantity</th><th>Status</th></tr>");

			    for (Books o : booksList) {
			        out.println("<tr>");
			        out.println("<td>" + o.getId() + "</td>");
			        out.println("<td>" + o.getBname() + "</td>");
			        out.println("<td>" + o.getAname() + "</td>");
			        out.println("<td>" + o.getCategory() + "</td>");
			        out.println("<td>" + o.getBprice() + "</td>");
			        out.println("<td>" + o.getBquan() + "</td>");
			        out.println("<td>" + o.getStatus() + "</td>");
			        out.println("</tr>");
			    }

			    out.println("</table>");
			    out.println("</body></html>");
			    
			    
			
			}catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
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
