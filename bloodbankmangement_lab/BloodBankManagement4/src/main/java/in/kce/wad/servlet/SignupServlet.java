
package in.kce.wad.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import in.kce.wad.model.User;
import in.kce.wad.dao.UserDAO;

@WebServlet("/SignupServlet")
public class SignupServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        User u = new User();

        u.setUsername(request.getParameter("username"));
        u.setPassword(request.getParameter("password"));
        u.setEmail(request.getParameter("email"));
        u.setBloodGroup(request.getParameter("bloodGroup"));
        u.setLastDonation(request.getParameter("lastDonation"));
        u.setCity(request.getParameter("city"));
        u.setPhone(request.getParameter("phone"));

        UserDAO dao = new UserDAO();

        boolean result = dao.register(u);

        out.println("<html><body style='font-family:Arial;text-align:center;'>");

        if (result) {
            out.println("<h2>Sign-up successful!</h2>");
            out.println("<a href='login.html'>Login Now</a>");
        } else {
            out.println("<h2>Username already exists or registration failed</h2>");
            out.println("<a href='signup.html'>Try Again</a>");
        }

        out.println("<hr>");
        out.println("<p>Register Number: YOUR REGISTER NUMBER</p>");
        out.println("<p>Server Time: " + new Date() + "</p>");

        out.println("</body></html>");
    }
}
