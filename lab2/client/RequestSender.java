import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class RequestSender {
    public static void main(String[] args) throws Exception {
        for (int i = 1; i <= 10; i++) {
            URL url = new URL("http://nginx:80/request");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            String response = in.readLine();
            System.out.println("Ответ: " + response);
            in.close();

            Thread.sleep(1000);
        }
    }
}

// cd lab2
// docker-compose up --build
// docker-compose up client
// docker-compose stop app2
// docker-compose start app2
// docker-compose run --no-deps client