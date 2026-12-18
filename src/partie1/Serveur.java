package partie1;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Random;

public class Serveur {

    public static void main(String[] args) throws IOException {

        ServerSocket listener = new ServerSocket(6000);
        System.out.println("Serveur créé !!!");
        
        String[] proverbes = {
        		"Bonjour Etudiants Master .",
        	    "L'union fait la force.",
        	    "Qui ne risque rien n'a rien.",
        	    "Mieux vaut tard que jamais.",
        	    "Petit a petit, l'oiseau fait son nid."
        	};

        	Random r = new Random();

        while (true) {
            System.out.println("Attente de client !!!");

            Socket socket = listener.accept();

            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            System.out.println("Envoi du message !!!");

           out.println(proverbes[r.nextInt(proverbes.length)]);

            out.close();
            socket.close();
        }
    }
}