package addclg;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/SumServlet")
public class SumServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public SumServlet() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String num1 = request.getParameter("num1");
        String num2 = request.getParameter("num2");
        int sum = Integer.parseInt(num1)+ Integer.parseInt(num2);

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<h2>Your Calculation</h2>");
        out.println("<p>Num 1: " + num1 + "</p>");
        out.println("<p>Num 2: " + num2 + "</p>");
        out.println("<p>Sum: " + sum + "</p>");
	}
}
