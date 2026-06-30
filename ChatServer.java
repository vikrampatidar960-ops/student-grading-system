import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class ChatServer {
    private ServerSocket serverSocket;

    public ChatServer(ServerSocket serverSocket) {
        this.serverSocket = serverSocket;
    }

    public void startServer() {
        try {
            System.out.println("=== Chat Server Started on Port 12345 ===");
            System.out.println("Waiting for clients to connect...");
            
            while (!serverSocket.isClosed()) {
                // Blocks here until a user initializes a connection
                Socket socket = serverSocket.accept();
                System.out.println("A new client has connected directly!");
                
                // Offload communication execution to a separate standalone thread
                ClientHandler clientHandler = new ClientHandler(socket);
                Thread thread = new Thread(clientHandler);
                thread.start();
            }
        } catch (IOException e) {
            closeServer();
        }
    }

    public void closeServer() {
        try {
            if (serverSocket != null) serverSocket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = new ServerSocket(12345);
        ChatServer server = new ChatServer(serverSocket);
        server.startServer();
    }
}
