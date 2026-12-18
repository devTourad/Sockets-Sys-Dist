package partie1;


import java.io.*;
import java.net.*;
import java.util.concurrent.CopyOnWriteArrayList;

public class ChatServeur {

    static CopyOnWriteArrayList<PrintWriter> clients =
            new CopyOnWriteArrayList<>();

    public static void main(String[] args) throws IOException {

        ServerSocket serveur = new ServerSocket(6001);

        System.out.println("Serveur Chat démarré sur port 6001");

        while (true) {

            Socket socket = serveur.accept();
            System.out.println("Nouveau client connecté");
            new Thread(() -> {

                PrintWriter out = null;

                try {
                    out = new PrintWriter(
                            socket.getOutputStream(), true);

                    clients.add(out);

                    BufferedReader in = new BufferedReader(
                            new InputStreamReader(
                                    socket.getInputStream()));

                    String message;

                    while ((message = in.readLine()) != null) {

                        System.out.println("Message reçu : " + message);

                        // Envoyer aux autres clients
                        for (PrintWriter client : clients) {
                            if (client != out) {
                                client.println(message);
                            }
                        }
                    }

                } catch (IOException e) {
                    System.out.println("Client déconnecté");
                } finally {

                    if (out != null) {
                        clients.remove(out);
                        out.close();
                    }

                    try {
                        socket.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }

            }).start();
        }
    }
}
