package partie1;

import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public class serverweb {

    public static void main(String[] args) throws Exception {

        ServerSocket serveur = new ServerSocket(8000);
        System.out.println("Serveur  : http://localhost:8000");

        Socket client = serveur.accept();

        String corps = "<HTML><BODY>Cette page a été envoyée par mon "
                + "<B>Serveur</B></BODY></HTML>";

        byte[] contenu = corps.getBytes(StandardCharsets.UTF_8);

        String entete = "HTTP/1.0 200 OK\r\n"
                + "Content-Type: text/html; charset=UTF-8\r\n"
                + "Content-Length: " + contenu.length + "\r\n"
                + "Connection: close\r\n"
                + "\r\n";

        OutputStream out = client.getOutputStream();
        out.write(entete.getBytes(StandardCharsets.UTF_8));
        out.write(contenu);
        out.flush();
        client.close();
        serveur.close();
    }
}