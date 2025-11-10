import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetSocketAddress;

public class App {
    public static void main(String[] args) throws IOException {
        String instanceId = System.getenv("INSTANCE_ID");
        if (instanceId == null) instanceId = "Default";

        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        server.createContext("/request", new RequestHandler(instanceId));
        server.setExecutor(null);
        System.out.println(instanceId + " запущен на порту 8080");
        server.start();
    }
}
