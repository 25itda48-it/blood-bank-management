
package in.kce.wad.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import in.kce.wad.dao.UserDAO;
import in.kce.wad.model.User;

@WebServlet("/WelcomeServlet")
public class WelcomeServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
                session.getAttribute("username") == null) {

            response.sendRedirect("login.html");
            return;
        }

        // Logout
        if ("true".equals(request.getParameter("logout"))) {

            session.invalidate();

            response.sendRedirect("login.html");
            return;
        }

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        UserDAO dao = new UserDAO();

        List<User> users = dao.getAllUsers();

        String username =
                (String) session.getAttribute("username");

        out.println("<html><head><title>Blood Bank Dashboard</title>");

        out.println("<style>");
        out.println("body{font-family:Arial;background:#f2f2f2;padding:25px;}");
        out.println("h2{text-align:center;color:darkred;}");
        out.println("table{border-collapse:collapse;width:100%;background:white;}");
        out.println("th,td{border:1px solid #999;padding:10px;text-align:center;}");
        out.println("th{background:darkred;color:white;}");
        out.println("p{text-align:center;}");
        out.println("</style></head><body>");

        out.println("<h2>Welcome to Blood Bank Management</h2>");

        out.println("<p>Welcome, " + username + "</p>");

        out.println("<h3>Registered Donors</h3>");

        out.println("<table>");

        out.println("<tr>");
        out.println("<th>ID</th>");
        out.println("<th>Username</th>");
        out.println("<th>Email</th>");
        out.println("<th>Blood Group</th>");
        out.println("<th>Last Donation</th>");
        out.println("<th>City</th>");
        out.println("<th>Phone</th>");
        out.println("</tr>");

        for (User u : users) {

            out.println("<tr>");

            out.println("<td>" + u.getId() + "</td>");
            out.println("<td>" + u.getUsername() + "</td>");
            out.println("<td>" + u.getEmail() + "</td>");
            out.println("<td>" + u.getBloodGroup() + "</td>");
            out.println("<td>" + u.getLastDonation() + "</td>");
            out.println("<td>" + u.getCity() + "</td>");
            out.println("<td>" + u.getPhone() + "</td>");

            out.println("</tr>");
        }

        out.println("</table>");

        out.println("<p><a href='WelcomeServlet?logout=true'>Logout</a></p>");

        out.println("<hr>");

        out.println("<p>Register Number: YOUR REGISTER NUMBER</p>");
        out.println("<p>Server Time: " + new Date() + "</p>");

        out.println("</body></html>");
    }
}
