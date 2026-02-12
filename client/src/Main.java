import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== CLIENT DE MESSAGERIE ===");
        System.out.print("Adresse du serveur [localhost]: ");
        String serverAddress = scanner.nextLine().trim();
        if (serverAddress.isEmpty()) {
            serverAddress = "localhost";
        }
        
        System.out.print("Port [8000]: ");
        String portStr = scanner.nextLine().trim();
        int port = portStr.isEmpty() ? 8000 : Integer.parseInt(portStr);
        
        try {
            Socket socketClient = new Socket(serverAddress, port);
            PrintWriter sortie = new PrintWriter(socketClient.getOutputStream(), true);
            BufferedReader entree = new BufferedReader(new InputStreamReader(socketClient.getInputStream()));
            
            System.out.println("\n✓ Connecte au serveur " + serverAddress + ":" + port);
            
            // AUTHENTIFICATION
            System.out.println("\n--- AUTHENTIFICATION ---");
            System.out.print("Nom d'utilisateur: ");
            String username = scanner.nextLine();
            System.out.print("Mot de passe: ");
            String password = scanner.nextLine();
            
            // Envoyer les credentials
            sortie.println(username);
            sortie.println(password);
            
            // Attendre la réponse d'authentification
            String authResponse = entree.readLine();
            
            if ("AUTH_SUCCESS".equals(authResponse)) {
                System.out.println("\nAuthentification reussie!");
                System.out.println("=== CHAT ACTIF ===");
                System.out.println("(Tapez 'EXIT' pour quitter)\n");
                
                // Thread pour recevoir les messages du serveur
                Thread receiveThread = new Thread(() -> {
                    try {
                        String serverMessage;
                        while ((serverMessage = entree.readLine()) != null) {
                            System.out.println("\nServeur: " + serverMessage);
                            System.out.print("Vous: ");
                        }
                    } catch (Exception e) {
                        System.out.println("\n[Connexion perdue avec le serveur]");
                    }
                });
                receiveThread.start();
                
                // Envoyer des messages au serveur
                while (true) {
                    System.out.print("Vous: ");
                    String message = scanner.nextLine();
                    sortie.println(message);
                    
                    if ("EXIT".equalsIgnoreCase(message)) {
                        System.out.println("\n[Deconnexion...]");
                        break;
                    }
                }
                
                receiveThread.interrupt();
                
            } else {
                System.out.println("\n✗ Authentification echouee!");
                System.out.println("Nom d'utilisateur ou mot de passe incorrect.");
            }
            
            socketClient.close();
            scanner.close();
            
        } catch (Exception e) {
            System.out.println("Erreur: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
