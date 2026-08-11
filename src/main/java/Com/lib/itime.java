package Com.lib;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class itime extends HttpServlet {
	String url = "jdbc:mysql://localhost:3306/servlet";
	String un = "root";
	String pwd = "root";

	Connection connection = null;
	PreparedStatement statement = null;
	Statement state = null;

	PreparedStatement statement2 = null;
	PreparedStatement statement3 = null;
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

		String cid = req.getParameter("memberId");
		String bid = req.getParameter("bookId");
		String idate = req.getParameter("issueDate");
		String status = req.getParameter("status");

		System.out.println(cid);
		System.out.println(bid);
		System.out.println(idate);
		System.out.println(status);

		try {

			String in = "update members set itime=?,status=? where id=?";

			statement = connection.prepareStatement(in);

			statement.setString(1,idate);
			statement.setString(2, status);
			statement.setString(3, cid);

			int eu = statement.executeUpdate();

			if (eu == 1) {

				String b = "select * from books where id=?";

				statement2 = connection.prepareStatement(b);

				statement2.setString(1, bid);

				res = statement2.executeQuery();

				if(res.next()) {
					
					String m = "select * from members where id=?";
					
					PreparedStatement statement3 = connection.prepareStatement(m);
					
					statement3.setString(1, cid);
					
					ResultSet res2 = statement3.executeQuery();
					if(res2.next()) {
						resp.setContentType("text/html");
						
//						System.out.println("member id :"+res2.getString(1));
//						System.out.println("member name :"+res2.getString(2));
//						System.out.println("issue time :"+res2.getString(6));
//						System.out.println("book id :"+res.getString(1));
//						System.out.println("member name :"+res.getString(2));
//						System.out.println("issue status :"+res2.getString(8));
						writer.println("<!DOCTYPE html>");
						writer.println("<html>");
						writer.println("<head>");
						writer.println("<title>Book Issue Details</title>");

						writer.println("<style>");

						writer.println("*{margin:0;padding:0;box-sizing:border-box;}");

						writer.println("body{");
						writer.println("font-family:Arial,Helvetica,sans-serif;");
						writer.println("background:linear-gradient(135deg,#4facfe,#00f2fe);");
						writer.println("height:100vh;");
						writer.println("display:flex;");
						writer.println("justify-content:center;");
						writer.println("align-items:center;");
						writer.println("}");

						writer.println(".container{");
						writer.println("width:700px;");
						writer.println("background:#ffffff;");
						writer.println("padding:30px;");
						writer.println("border-radius:15px;");
						writer.println("box-shadow:0 10px 25px rgba(0,0,0,0.3);");
						writer.println("}");

						writer.println("h2{");
						writer.println("text-align:center;");
						writer.println("color:#0d47a1;");
						writer.println("margin-bottom:25px;");
						writer.println("font-size:32px;");
						writer.println("}");

						writer.println("table{");
						writer.println("width:100%;");
						writer.println("border-collapse:collapse;");
						writer.println("}");

						writer.println("th{");
						writer.println("background:#1565c0;");
						writer.println("color:white;");
						writer.println("padding:15px;");
						writer.println("font-size:18px;");
						writer.println("}");

						writer.println("td{");
						writer.println("padding:15px;");
						writer.println("border:1px solid #ddd;");
						writer.println("font-size:17px;");
						writer.println("}");

						writer.println("tr:nth-child(even){");
						writer.println("background:#f5f5f5;");
						writer.println("}");

						writer.println("tr:hover{");
						writer.println("background:#e3f2fd;");
						writer.println("transition:0.3s;");
						writer.println("}");

						writer.println("td:first-child{");
						writer.println("font-weight:bold;");
						writer.println("color:#0d47a1;");
						writer.println("width:40%;");
						writer.println("}");

						writer.println(".btns{");
						writer.println("text-align:center;");
						writer.println("margin-top:25px;");
						writer.println("}");

						writer.println(".btn{");
						writer.println("padding:12px 25px;");
						writer.println("font-size:16px;");
						writer.println("border:none;");
						writer.println("border-radius:8px;");
						writer.println("cursor:pointer;");
						writer.println("margin:10px;");
						writer.println("color:white;");
						writer.println("}");

						writer.println(".print{background:#28a745;}");
						writer.println(".print:hover{background:#218838;}");

						writer.println(".back{background:#007bff;}");
						writer.println(".back:hover{background:#0056b3;}");

						writer.println("</style>");
						writer.println("</head>");

						writer.println("<body>");

						writer.println("<div class='container'>");

						writer.println("<h2> Book Issue Details</h2>");

						writer.println("<table>");

						writer.println("<tr>");
						writer.println("<th>Field</th>");
						writer.println("<th>Value</th>");
						writer.println("</tr>");

						writer.println("<tr><td>Member ID</td><td>" + res2.getString(1) + "</td></tr>");
						writer.println("<tr><td>Member Name</td><td>" + res2.getString(2) + "</td></tr>");
						writer.println("<tr><td>Issue Date</td><td>" + res2.getString(6) + "</td></tr>");
						writer.println("<tr><td>Book ID</td><td>" + res.getString(1) + "</td></tr>");
						writer.println("<tr><td>Book Name</td><td>" + res.getString(2) + "</td></tr>");
						writer.println("<tr><td>Status</td><td>" + res2.getString(8) + "</td></tr>");

						writer.println("</table>");

						writer.println("<div class='btns'>");

						writer.println("<button class='btn print' onclick='window.print()'> Print</button>");

						writer.println("<button class='btn back' onclick='history.back()'> Back</button>");

						writer.println("</div>");

						writer.println("</div>");

						writer.println("</body>");
						writer.println("</html>");
					}
					
				}
				
				else {
					writer.println("Invalid Book Id");
					req.getRequestDispatcher("itime.html").include(req, resp);
				}

			} else {

				writer.println("Invalid Member Id");
				req.getRequestDispatcher("itime.html").include(req, resp);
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
