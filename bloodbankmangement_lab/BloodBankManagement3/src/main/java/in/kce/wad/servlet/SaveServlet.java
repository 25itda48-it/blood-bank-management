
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

@WebServlet("/SaveServlet")
public class SaveServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        String username = request.getParameter("username");

        // Create username cookie
        Cookie c = new Cookie("username", username);
        c.setMaxAge(-1);
        c.setPath("/BloodBankManagement3");

        response.addCookie(c);

        out.println("<html><body style='font-family:Arial;text-align:center;'>");

        out.println("<h2>Blood Bank Registration Successful</h2>");

        out.println("<h3>Welcome " + username + "</h3>");

        out.println("<p>Your username has been saved in cookies.</p>");

        out.println("<a href='WelcomeServlet'>Go to Welcome Page</a>");

        out.println("<hr>");

        out.println("<p>Register Number: YOUR REGISTER NUMBER</p>");
        out.println("<p>Server Time: " + new Date() + "</p>");

        out.println("</body></html>");
    }
}
