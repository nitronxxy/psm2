import java.util.List;
import java.util.ArrayList;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.net.HttpURLConnection;
import java.io.OutputStream;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;
import java.sql.SQLException;
import java.io.IOException;

public class EmployeeHandler implements HttpHandler {
    public void handle(HttpExchange exchange) throws IOException {

        try{
            List<Employee> employees = EmployeeRepository.findAll();

            StringBuilder sb = new StringBuilder();

            sb.append("""
                <!DOCTYPE html>
                <html>
                <body>
                    <h1>Employees</h1>
                """);

            for (Employee employee : employees) {
                sb.append("<h2>");
                sb.append(employee.getId());
                sb.append(employee.getName());
                sb.append(employee.getAddress());
                sb.append(employee.getPhone());
                sb.append(employee.getEmail());
                sb.append("</h2>");
            }

            sb.append("""
                </body>
                </html>
                """);

            String html = sb.toString();
            exchange.getResponseHeaders().set(
                "Content-Type",
                "text/html; charset=UTF-8"
            );

            exchange.sendResponseHeaders(
                HttpURLConnection.HTTP_OK,
                html.getBytes().length
            );

            OutputStream os = exchange.getResponseBody();
            os.write(html.getBytes());
            os.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
