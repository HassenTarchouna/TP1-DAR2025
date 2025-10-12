package ClientPackage;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        try {
            // Étape 1 : Connexion au serveur on utilisant un socket
            Socket socket = new Socket("localhost", 5000);
            System.out.println("Je suis un client connecté au serveur.");

            DataInputStream input = new DataInputStream(socket.getInputStream());
            DataOutputStream output = new DataOutputStream(socket.getOutputStream());

            Scanner scanner = new Scanner(System.in);
            int x;

            // Étape 2 : boucle de saisie (repeat until enter we enter 0 to the console)
            do {
                System.out.print("Entrez un entier (0 pour quitter) : ");
                x = scanner.nextInt();

                // Envoi de l'entier au serveur
                output.writeInt(x);

                if (x != 0) {
                    // Réception du résultat
                    int result = input.readInt();
                    System.out.println("Résultat reçu du serveur : " + result);
                }

            } while (x != 0);

            System.out.println("Fin de la communication. Fermeture du client...");

            // Étape 3 : fermeture
            scanner.close();
            input.close();
            output.close();
            socket.close();

        } catch (IOException e) {
            System.out.println("Erreur côté client : " + e.getMessage());
        }
    }
}
