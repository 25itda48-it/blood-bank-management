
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

import in.kce.wad.dao.UserDAO;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        UserDAO dao = new UserDAO();

        if (dao.login(username, password)) {

            HttpSession session = request.getSession();

            session.setAttribute("username", username);

            response.sendRedirect("WelcomeServlet");

        } else {

            PrintWriter out = response.getWriter();

            out.println("<html><body style='font-family:Arial;text-align:center;'>");

            out.println("<h2>Blood Bank Donor Login</h2>");

            out.println("<p style='color:red;'>Invalid username or password!</p>");

            out.println("<form action='LoginServlet' method='post'>");

            out.println("Username: <input type='text' name='username' required><br><br>");

            out.println("Password: <input type='password' name='password' required><br><br>");

            out.println("<button type='submit'>Login</button>");

            out.println("</form>");

            out.println("<a href='signup.html'>New Donor? Sign Up</a>");

            out.println("<hr>");

            out.println("<p>Register Number: YOUR REGISTER NUMBER</p>");
            out.println("<p>Server Time: " + new Date() + "</p>");

            out.println("</body></html>");
        }
    }
}
