package partie1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;

public class Client {

    public static void main(String[] args) throws IOException {

        Socket socket = new Socket("localhost", 6000);

        BufferedReader bf = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));

        String text = bf.readLine();

        System.out.println("Message reçu du serveur : " + text);

        bf.close();
        socket.close();
    }
}