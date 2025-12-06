import java.net.InetSocketAddress;


public class Main {
    public static void main(String[] args) {
        int port = 8080;
        SimpleWebSocketServer server = new SimpleWebSocketServer(new InetSocketAddress(port));

        System.out.println("Starting WebSocket server on port " + port + "...");
        server.start();

        System.out.println("WebSocket server is running on ws://localhost:" + port);
        System.out.println("Press Ctrl+C to stop the server");
    }
}