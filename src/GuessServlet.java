import java.io.IOException;
import java.io.PrintWriter;
import java.util.Random;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;

public class GuessServlet extends HttpServlet {

    int mynumber = new Random().nextInt(100) + 1;

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        int usernumber = Integer.parseInt(request.getParameter("number"));

        if(usernumber == mynumber){
            out.println("Correct!");
        }
        else if(usernumber > mynumber){
            out.println("Too Large!");
        }
        else{
            out.println("Too Small!");
        }
    }
}