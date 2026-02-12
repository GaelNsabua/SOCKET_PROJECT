import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {
    private Socket clientSocket;
    private PrintWriter out;
    private BufferedReader in;

    public void startConnection(String ip, int port) throws IOException {
        clientSocket = new Socket(ip, port);
        System.out.println("Connecté au serveur " + ip + ":" + port);
        
        out = new PrintWriter(clientSocket.getOutputStream(), true);
        in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
    }

    public String sendMessage(String msg) throws IOException {
        out.println(msg);
        return in.readLine();
    }

    public void stopConnection() throws IOException {
        if (in != null) in.close();
        if (out != null) out.close();
        if (clientSocket != null) clientSocket.close();
        System.out.println("Déconnecté du serveur");
    }

    public static void main(String[] args) {
        Client client = new Client();
        Scanner scanner = new Scanner(System.in);
        
        try {
            client.startConnection("127.0.0.1", 8080);
            
            System.out.println("Tapez vos messages (ou 'exit' pour quitter) :");
            
            while (true) {
                String message = scanner.nextLine();
                String response = client.sendMessage(message);
                System.out.println("Réponse : " + response);
                
                if ("exit".equalsIgnoreCase(message)) {
                    break;
                }
            }
            
            client.stopConnection();
            scanner.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
