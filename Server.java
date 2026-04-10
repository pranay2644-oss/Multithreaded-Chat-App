import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    public static void main(String[] args) {
        try {
            ServerSocket serverSocket = new ServerSocket(1234);
            System.out.println("Server started...");

            while (true) {
                Socket socket = serverSocket.accept();
                System.out.println("New client connected!");

                ClientHandler clientThread = new ClientHandler(socket);
                clientThread.start();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}