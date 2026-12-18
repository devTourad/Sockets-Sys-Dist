package partie1;



import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;

public class WebServeurMulti {

    public static void main(String[] args) throws Exception {

        ServerSocket serveur = new ServerSocket(8000);

        System.out.println("Serveur multithread actif sur 8000");

        while (true) {

            Socket client = serveur.accept();

            Thread t = new Thread(() -> {

                try {
                    File fichier = new File("page.html");

                    byte[] contenu =
                            java.nio.file.Files.readAllBytes(
                                    fichier.toPath());

                    OutputStream out = client.getOutputStream();

                    String entete = "HTTP/1.0 200 OK\r\n"
                            + "Content-Type: text/html; charset=UTF-8\r\n"
                            + "Content-Length: " + contenu.length + "\r\n"
                            + "Connection: close\r\n\r\n";

                    out.write(entete.getBytes(StandardCharsets.UTF_8));
                    out.write(contenu);
                    out.flush();

                    System.out.println(
                            "Page envoyée par le thread : "
                            + Thread.currentThread().getName());

                    client.close();

                } catch (Exception e) {
                    e.printStackTrace();
                }
            });

            t.start();
        }
    }
}
