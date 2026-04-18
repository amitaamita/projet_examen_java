package socket;

import java.io.*;
import java.net.*;
import model.Request;

public class Client {
    public static void main(String[] args) {
     
        String ipServeur = "localhost"; 
        int port = 1234;

        try (Socket socket = new Socket(ipServeur, port);
             ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
             ObjectInputStream in = new ObjectInputStream(socket.getInputStream())) {

            Request testRequest = new Request("TEST_CONNECTION", "Bonjour serveur !");
            out.writeObject(testRequest);
            out.flush();

            System.out.println("Requête envoyée au serveur avec succès !");
        
        } catch (IOException e) {
            System.err.println("Erreur : Impossible de se connecter au serveur " + ipServeur + " sur le port " + port);
            e.printStackTrace();
        }
    }
}