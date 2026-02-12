import java.io.*;
import java.net.*;

public class Server {
    private ServerSocket serverSocket;
    private Socket clientSocket;
    private PrintWriter out;
    private BufferedReader in;

    public void start(int port) throws IOException {
        serverSocket = new ServerSocket(port);
        System.out.println("Serveur démarré sur le port " + port);
        System.out.println("En attente de connexion...");
        
        clientSocket = serverSocket.accept();
        System.out.println("Client connecté : " + clientSocket.getInetAddress());
        
        out = new PrintWriter(clientSocket.getOutputStream(), true);
        in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
        
        String inputLine;
        while ((inputLine = in.readLine()) != null) {
            System.out.println("Message reçu : " + inputLine);
            
            if ("exit".equalsIgnoreCase(inputLine)) {
                System.out.println("Client déconnecté");
                break;
            }
            
            // Renvoyer le message au client
            out.println("Serveur : " + inputLine);
        }
    }

    public void stop() throws IOException {
        if (in != null) in.close();
        if (out != null) out.close();
        if (clientSocket != null) clientSocket.close();
        if (serverSocket != null) serverSocket.close();
        System.out.println("Serveur arrêté");
    }

    public static void main(String[] args) {
        Server server = new Server();
        try {
            server.start(8080);
            server.stop();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
