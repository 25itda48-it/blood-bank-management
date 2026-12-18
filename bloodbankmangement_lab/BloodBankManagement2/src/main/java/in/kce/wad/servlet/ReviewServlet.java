
package in.kce.wad.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/ReviewServlet")
public class ReviewServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("donorName") == null) {

            showExpired(out);
            return;
        }

        String experience = request.getParameter("experience");
        String cleanliness = request.getParameter("cleanliness");
        String staff = request.getParameter("staff");

        // Store ratings in session
        session.setAttribute("experience", experience);
        session.setAttribute("cleanliness", cleanliness);
        session.setAttribute("staff", staff);

        // Read all session values
        String name = (String) session.getAttribute("donorName");
        String group = (String) session.getAttribute("bloodGroup");

        out.println("<html><head><title>Donor Review</title>");
        out.println("<style>");
        out.println("body{font-family:Arial;background:#f2f2f2;padding:30px;}");
        out.println("table{border-collapse:collapse;width:60%;margin:auto;background:white;}");
        out.println("th,td{border:1px solid #999;padding:12px;text-align:left;}");
        out.println("th{background:#800000;color:white;}");
        out.println("h2{text-align:center;color:darkred;}");
        out.println("p{text-align:center;}");
        out.println("</style></head><body>");

        out.println("<h2>Blood Bank Donor Review</h2>");

        out.println("<table>");
        out.println("<tr><th>Field</th><th>Value</th></tr>");

        out.println("<tr><td>Donor Name</td><td>" + name + "</td></tr>");
        out.println("<tr><td>Blood Group</td><td>" + group + "</td></tr>");
        out.println("<tr><td>Donation Experience</td><td>" + experience + "</td></tr>");
        out.println("<tr><td>Cleanliness</td><td>" + cleanliness + "</td></tr>");
        out.println("<tr><td>Staff Support</td><td>" + staff + "</td></tr>");
        out.println("<tr><td>Session ID</td><td>" + session.getId() + "</td></tr>");

        out.println("</table>");

        out.println("<p><a href='ReviewServlet'>Logout</a></p>");

        out.println("<hr>");
        out.println("<p>Register Number: YOUR REGISTER NUMBER</p>");
        out.println("<p>Server Time: " + new Date() + "</p>");

        out.println("</body></html>");
    }

    // Logout using GET
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);

        if (session != null) {
            session.invalidate();
        }

        out.println("<html><body style='font-family:Arial;text-align:center;'>");
        out.println("<h2>You have logged out</h2>");
        out.println("<a href='step1.html'>Start Again</a>");
        out.println("<hr>");
        out.println("<p>Register Number: YOUR REGISTER NUMBER</p>");
        out.println("<p>Server Time: " + new Date() + "</p>");
        out.println("</body></html>");
    }

    private void showExpired(PrintWriter out) {

        out.println("<html><body style='font-family:Arial;text-align:center;'>");
        out.println("<h2>Session expired - start again</h2>");
        out.println("<a href='step1.html'>Start Again</a>");
        out.println("<hr>");
        out.println("<p>Register Number: YOUR REGISTER NUMBER</p>");
        out.println("<p>Server Time: " + new Date() + "</p>");
        out.println("</body></html>");
    }
}
