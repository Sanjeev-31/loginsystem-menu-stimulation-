import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class LogoutServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }

        PrintWriter out = response.getWriter();

        out.println("<html>");
        out.println("<head>");

        out.println("<style>");
        out.println("body { font-family: Arial; background: #f2f2f2; text-align: center; margin-top: 120px; }");

        out.println("h3 { color: #333; }");

        out.println(".btn { display: inline-block; margin-top: 15px; padding: 10px 20px; background: #0073e6; color: white; text-decoration: none; border-radius: 6px; transition: 0.3s; }");

        out.println(".btn:hover { background: #005bb5; }");

        out.println("</style>");

        out.println("</head>");
        out.println("<body>");

        out.println("<script>alert('Session Deactivated');</script>");

        out.println("<h3>You are logged out</h3>");

        out.println("<a href='login.html' class='btn'>Login Again</a>");

        out.println("</body>");
        out.println("</html>");
    }
}