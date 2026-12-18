package partie1;


import java.io.*;
import java.net.*;

public class ChatClient {

    public static void main(String[] args) throws IOException {

        Socket socket = new Socket("localhost", 6001);

        System.out.println("Connecté au serveur Chat !");
        System.out.println("Tapez votre message et ENTREE.");

        BufferedReader serveur = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));

        PrintWriter sortie = new PrintWriter(
                socket.getOutputStream(), true);

        // Thread de réception
        Thread reception = new Thread(() -> {

            try {
                String message;

                while ((message = serveur.readLine()) != null) {
                    System.out.println("\nMessage reçu : " + message);
                    System.out.print("Votre message : ");
                }

            } catch (IOException e) {
                System.out.println("Connexion terminée.");
            }
        });

        reception.start();

        // Saisie des messages
        BufferedReader clavier = new BufferedReader(
                new InputStreamReader(System.in));

        String texte;

        while ((texte = clavier.readLine()) != null) {

            if (texte.equalsIgnoreCase("/quit")) {
                break;
            }

            sortie.println(texte);
        }

        socket.close();
        System.exit(0);
    }
}
