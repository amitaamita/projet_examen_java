package socket;

import java.net.*;
import java.sql.Connection;
import dao.DBConnection; 

public class Server {
    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(1234)) {
            System.out.println("Serveur IPG démarré sur le port 1234...");

            Connection conn = DBConnection.getConnection();
            if (conn != null) {
                System.out.println("Connexion à la base de données réussie !");
            }
System.out.println("Adresse IP du serveur : " + InetAddress.getLocalHost().getHostAddress());
            while (true) {
                Socket socket = serverSocket.accept();
                new Thread(new ClientHandler(socket, conn)).start();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}