
package in.kce.wad.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/WelcomeServlet")
public class WelcomeServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        Cookie[] cookies = request.getCookies();

        String username = null;
        int visits = 0;

        // Read existing cookies
        if (cookies != null) {

            for (Cookie c : cookies) {

                if (c.getName().equals("username")) {
                    username = c.getValue();
                }

                if (c.getName().equals("visits")) {
                    try {
                        visits = Integer.parseInt(c.getValue());
                    } catch (NumberFormatException e) {
                        visits = 0;
                    }
                }
            }
        }

        out.println("<html><head><title>Welcome Donor</title>");
        out.println("<style>");
        out.println("body{font-family:Arial;background:#f2f2f2;text-align:center;padding:50px;}");
        out.println(".box{background:white;padding:30px;width:450px;margin:auto;border-radius:10px;}");
        out.println("h2{color:darkred;}");
        out.println("</style></head><body>");

        out.println("<div class='box'>");

        if (username != null) {

            visits++;

            Cookie visitCookie = new Cookie(
                    "visits", String.valueOf(visits));

            visitCookie.setMaxAge(-1);
            visitCookie.setPath("/BloodBankManagement3");

            response.addCookie(visitCookie);

            out.println("<h2>Welcome back, " + username + "!</h2>");

            out.println("<h3>You have visited this page "
                    + visits + " times.</h3>");

        } else {

            out.println("<h2>Hello, Guest!</h2>");

            out.println("<a href='name.html'>Enter Username</a>");
        }

        out.println("<hr>");

        out.println("<p>Register Number: YOUR REGISTER NUMBER</p>");
        out.println("<p>Server Time: " + new Date() + "</p>");

        out.println("</div></body></html>");
    }
}
