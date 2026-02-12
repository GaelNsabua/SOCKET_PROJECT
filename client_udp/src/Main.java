import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (DatagramSocket socket = new DatagramSocket();
             Scanner scanner = new Scanner(System.in)) {

            InetAddress adresseServeur = InetAddress.getByName("172.20.10.5");
            int portServeur = 8000;

            System.out.println("Client UDP démarré...");

            while (true) {
                System.out.print("Entrez un message : ");
                String message = scanner.nextLine();

                byte[] buffer = message.getBytes();

                DatagramPacket packetEnvoi = new DatagramPacket(
                        buffer,
                        buffer.length,
                        adresseServeur,
                        portServeur
                );

                socket.send(packetEnvoi);

                // Préparer la réception de la réponse
                byte[] bufferReponse = new byte[1024];
                DatagramPacket packetRecu = new DatagramPacket(bufferReponse, bufferReponse.length);

                socket.receive(packetRecu);

                String reponse = new String(packetRecu.getData(), 0, packetRecu.getLength());
                System.out.println("Réponse du serveur : " + reponse);

                if ("exit".equalsIgnoreCase(message)) {
                    break;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
