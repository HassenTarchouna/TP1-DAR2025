package ServerPackage;

import java.net.*;
import java.io.*;

public class Server {
    public static void main(String[] args) {
        try {
            // Get server machine IP
            InetAddress serverIP = InetAddress.getLocalHost();
            int port = 5000;

            // Creation ServerSocket avec ip adresse  et port
            ServerSocket serverSocket = new ServerSocket();
            serverSocket.bind(new InetSocketAddress(serverIP, port));
            System.out.println("Serveur en attente sur " + serverIP + ":" + port);

            Socket clientSocket = serverSocket.accept();
            System.out.println("Client connecté : " + clientSocket.getInetAddress());

            DataInputStream input = new DataInputStream(clientSocket.getInputStream());
            DataOutputStream output = new DataOutputStream(clientSocket.getOutputStream());

            //  calculation logic
            int choice;
            double x;
            do {
                choice = input.readInt(); // 1=Add, 2=Sub, 3=Mul, 4=Div, 0=Quit
                if (choice != 0) {
                    x = input.readDouble();
                    double result = 0;

                    switch (choice) {
                        case 1: result = x + 5; break;
                        case 2: result = x - 5; break;
                        case 3: result = x * 5; break;
                        case 4: result = x / 5; break;
                        default: break;
                    }
                    output.writeDouble(result);
                }
            } while (choice != 0);


            input.close();
            output.close();
            clientSocket.close();
            serverSocket.close();

        } catch (IOException e) {
            System.out.println("Erreur serveur : " + e.getMessage());
        }
    }
}
