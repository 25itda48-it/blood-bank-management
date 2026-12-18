
package in.kce.wad.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        // Read form fields
        String name = request.getParameter("donorName");
        String city = request.getParameter("city");
        String phone = request.getParameter("phone");
        String email = request.getParameter("email");
        String bloodGroup = request.getParameter("bloodGroup");
        String gender = request.getParameter("gender");
        String details = request.getParameter("details");

        // Read multiple checkbox values
        String[] availability =
                request.getParameterValues("availability");

        // Handle empty fields
        name = check(name);
        city = check(city);
        phone = check(phone);
        email = check(email);
        bloodGroup = check(bloodGroup);
        gender = check(gender);
        details = check(details);

        String available = "Not specified";

        if (availability != null && availability.length > 0) {
            available = String.join(", ", availability);
        }

        // Display response
        out.println("<html><head><title>Donor Details</title>");
        out.println("<style>");
        out.println("body{font-family:Arial;background:#f2f2f2;padding:30px;}");
        out.println("table{border-collapse:collapse;width:70%;margin:auto;background:white;}");
        out.println("th,td{border:1px solid #999;padding:12px;text-align:left;}");
        out.println("th{background:#800000;color:white;}");
        out.println("h2{text-align:center;color:darkred;}");
        out.println("p{text-align:center;}");
        out.println("</style></head><body>");

        out.println("<h2>Blood Bank - Donor Registration Details</h2>");

        out.println("<table>");

        out.println("<tr><th>Field</th><th>Value</th></tr>");

        out.println("<tr><td>Donor Name</td><td>" + name + "</td></tr>");
        out.println("<tr><td>City</td><td>" + city + "</td></tr>");
        out.println("<tr><td>Phone</td><td>" + phone + "</td></tr>");
        out.println("<tr><td>Email</td><td>" + email + "</td></tr>");
        out.println("<tr><td>Blood Group</td><td>" + bloodGroup + "</td></tr>");
        out.println("<tr><td>Gender</td><td>" + gender + "</td></tr>");
        out.println("<tr><td>Availability</td><td>" + available + "</td></tr>");
        out.println("<tr><td>Additional Details</td><td>" + details + "</td></tr>");

        out.println("</table>");

        out.println("<br><p>Request Method: POST</p>");

        out.println("<hr>");
        out.println("<p>Register Number: YOUR REGISTER NUMBER</p>");
        out.println("<p>Server Time: " + new Date() + "</p>");

        out.println("</body></html>");
    }

    // Check null or empty values
    private String check(String value) {

        if (value == null || value.trim().isEmpty()) {
            return "Not specified";
        }

        return value;
    }
}
