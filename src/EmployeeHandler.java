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
                <head>
                    <style>
                    table {
                        border-collapse: collapse;
                    }

                    th, td {
                        border: 1px solid black;
                        padding: 8px;
                    }
                    </style>
                </head>
                <body>
                    <h1>Employees</h1>
                    <table>
                        <tr>
                            <th>ID</th>
                            <th>名前</th>
                            <th>住所</th>
                            <th>電話番号</th>
                            <th>メールアドレス</th>
                        </tr>
                """);

            for (Employee employee : employees) {
                sb.append("<tr>");
                sb.append("    <td>"+employee.getId()+"</td>");
                sb.append("    <td>"+employee.getName()+"</td>");
                sb.append("    <td>"+employee.getAddress()+"</td>");
                sb.append("    <td>"+employee.getPhone()+"</td>");
                sb.append("    <td>"+employee.getEmail()+"</td>");
                sb.append("</h2>");
            }

            sb.append("""
                    </table>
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
