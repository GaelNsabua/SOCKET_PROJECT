import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    private static Map<String, String> users = new HashMap<>();
    
    public static void main(String[] args) {
        // Charger les utilisateurs depuis le fichier
        loadUsers();
        
        try (ServerSocket serverSocket = new ServerSocket()) {
            serverSocket.setReuseAddress(true);
            serverSocket.bind(new java.net.InetSocketAddress(8000));
            
            System.out.println("=== SERVEUR DE MESSAGERIE ===");
            System.out.println("Serveur demarre sur le port 8000...");
            System.out.println("En attente de connexion...\n");
            
            while (true) {
                try (Socket socketClient = serverSocket.accept();
                     PrintWriter sortie = new PrintWriter(socketClient.getOutputStream(), true);
                     BufferedReader entree = new BufferedReader(new InputStreamReader(socketClient.getInputStream()))) {
                    
                    System.out.println("Nouvelle connexion: " + socketClient.getInetAddress());
                    
                    // AUTHENTIFICATION
                    String username = entree.readLine();
                    String password = entree.readLine();
                    
                    if (authenticate(username, password)) {
                        sortie.println("AUTH_SUCCESS");
                        System.out.println("✓ Authentification reussie: " + username);
                        
                        // COMMUNICATION CONTINUE
                        Scanner serverInput = new Scanner(System.in);
                        Thread receiveThread = new Thread(() -> {
                            try {
                                String message;
                                while ((message = entree.readLine()) != null) {
                                    if ("EXIT".equalsIgnoreCase(message)) {
                                        System.out.println("\n[" + username + " s'est deconnecte]");
                                        break;
                                    }
                                    System.out.println("\n" + username + ": " + message);
                                    System.out.print("Vous: ");
                                }
                            } catch (IOException e) {
                                System.out.println("\n[Client deconnecte]");
                            }
                        });
                        receiveThread.start();
                        
                        // Envoyer des messages au client
                        while (receiveThread.isAlive()) {
                            System.out.print("Vous: ");
                            if (serverInput.hasNextLine()) {
                                String response = serverInput.nextLine();
                                sortie.println(response);
                                
                                if ("EXIT".equalsIgnoreCase(response)) {
                                    System.out.println("[Vous avez ferme la connexion]");
                                    break;
                                }
                            }
                        }
                        
                    } else {
                        sortie.println("AUTH_FAILED");
                        System.out.println("✗ Authentification echouee: " + username);
                    }
                    
                    System.out.println("\nEn attente d'une nouvelle connexion...\n");
                    
                } catch (IOException e) {
                    System.out.println("Erreur avec le client: " + e.getMessage());
                }
            }
        } catch (Exception e) {
            System.out.println("Erreur serveur: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private static void loadUsers() {
        try {
            String filePath = "users.txt";
            File file = new File(filePath);
            
            if (!file.exists()) {
                // Fichier par défaut si non trouvé
                users.put("admin", "admin123");
                users.put("user1", "password1");
                System.out.println("Fichier users.txt non trouve, utilisateurs par defaut charges");
                return;
            }
            
            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(":");
                if (parts.length == 2) {
                    users.put(parts[0].trim(), parts[1].trim());
                }
            }
            reader.close();
            System.out.println("Utilisateurs charges: " + users.size() + " comptes");
            
        } catch (IOException e) {
            System.out.println("Erreur lors du chargement des utilisateurs: " + e.getMessage());
        }
    }
    
    private static boolean authenticate(String username, String password) {
        return users.containsKey(username) && users.get(username).equals(password);
    }
}
