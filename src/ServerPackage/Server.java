package ServerPackage;

import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) {
        try {
            // Étape 1 : Création du server socket
            ServerSocket serverSocket = new ServerSocket(5000);
            System.out.println("Je suis un serveur en attente de la connexion d'un client...");

            // Étape 2 : Attente du client
            Socket clientSocket = serverSocket.accept();
            System.out.println("Un client est connecté.");

            // Flux de communication
            DataInputStream input = new DataInputStream(clientSocket.getInputStream());
            DataOutputStream output = new DataOutputStream(clientSocket.getOutputStream());

            int x;

            // Étape 3 : boucle de communication
            do {
                x = input.readInt();  // lecture du nombre envoyé par le client
                System.out.println("Nombre reçu du client : " + x);

                if (x != 0) {
                    int result = x * 5;
                    System.out.println("Résultat calculé : " + result);
                    output.writeInt(result); // envoi du résultat au client
                }

            } while (x != 0);  // arrêter si le client envoie 0

            System.out.println("Fin de communication. Fermeture des sockets...");

            // Étape 4 : fermeture des flux et sockets
            input.close();
            output.close();
            clientSocket.close();
            serverSocket.close();

        } catch (IOException e) {
            System.out.println("Oops, une erreur est survenue : " + e.getMessage());
        }
    }
}
