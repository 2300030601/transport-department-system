import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/VehicleRegistration")
public class VehicleRegistration extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String ownerName = request.getParameter("ownerName");
        String vehicleNumber = request.getParameter("vehicleNumber");
        String vehicleType = request.getParameter("vehicleType");
        String registrationDate = request.getParameter("registrationDate");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<h2>Vehicle Registered Successfully!</h2>");
        out.println("<p>Owner Name: " + ownerName + "</p>");
        out.println("<p>Vehicle Number: " + vehicleNumber + "</p>");
        out.println("<p>Vehicle Type: " + vehicleType + "</p>");
        out.println("<p>Registration Date: " + registrationDate + "</p>");
    }
}
