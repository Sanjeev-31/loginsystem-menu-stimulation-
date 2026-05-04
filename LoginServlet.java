import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        String user = request.getParameter("username");

     
        HttpSession session = request.getSession();
        session.setAttribute("user", user);

       
        Cookie ck = new Cookie("gymUser", user);
        ck.setMaxAge(60 * 60); 
        response.addCookie(ck);

        PrintWriter out = response.getWriter();

        out.println("<html>");
        out.println("<head>");
        out.println("<title>Login Success</title>");

        out.println("<style>");
        out.println("body { font-family: Arial; background: linear-gradient(to right, #e6f2ff, #ffffff); display: flex; justify-content: center; align-items: center; height: 100vh; margin: 0; }");

        out.println(".box { background: white; width: 350px; padding: 30px; border-radius: 12px; box-shadow: 0 0 15px rgba(0,0,0,0.2); text-align: center; }");

        out.println("h3 { color: #333; }");

        out.println(".btn { display: inline-block; margin-top: 15px; padding: 10px 20px; background: #0073e6; color: white; text-decoration: none; border-radius: 6px; transition: 0.3s; }");

        out.println(".btn:hover { background: #005bb5; }");

        out.println("</style>");

        out.println("</head>");

        out.println("<body>");

        out.println("<div class='box'>");

       
        out.println("<script>alert('Session is ACTIVE');</script>");

        out.println("<h3>Welcome " + user + "</h3>");

        out.println("<a class='btn' href='gymapp.html'>Enter Gym App</a>");

        out.println("</div>");

        out.println("</body>");
        out.println("</html>");
    }
}