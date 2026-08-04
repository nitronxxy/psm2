import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import java.net.InetSocketAddress;
import java.io.OutputStream;

public class Main {
    public static void main(String args[]) throws Exception{

        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        server.createContext("/employee", new EmployeeHandler());

        server.start();
    }
}
