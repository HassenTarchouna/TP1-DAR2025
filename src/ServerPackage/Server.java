package ServerPackage;

import java.net.ServerSocket;
import java.net.Socket;
import java.io.IOException;

public class Server {
    public static void main(String []args){

        try {
            //premiere etape
            ServerSocket serverSocket = new ServerSocket(5000);
            System.out.println("Je suis un serveur en attente la connexion d'un client");

            //2eme etape
            Socket clientSocket = serverSocket.accept();
            System.out.println("un client est connecté");

            //closing socket

            clientSocket.close();

        }


        catch(IOException e ){
            System.out.println("opps something gone wrong " + e.getMessage());
        }
    }
}
