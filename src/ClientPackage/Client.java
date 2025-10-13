package ClientPackage;

import java.net.*;
import java.io.*;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);
            //resolving the IP address of the server;
            InetAddress serverIP = InetAddress.getByName("192.168.56.1");
            int port = 5000;
            //using a socket and binding it to the server IP to connect to the server
            Socket socket = new Socket(serverIP, port);
            System.out.println("Connecté au serveur : " + serverIP);

            //creating the output and input stream for the client server
            DataOutputStream output = new DataOutputStream(socket.getOutputStream());
            DataInputStream input = new DataInputStream(socket.getInputStream());

            System.out.println("Choisissez une opération :");
            System.out.println("1. Addition (+5)");
            System.out.println("2. Soustraction (-5)");
            System.out.println("3. Multiplication (*5)");
            System.out.println("4. Division (/5)");
            System.out.println("0. Quitter");

            //sending the input value via socket output stream to the server
            System.out.println("select your operation : ");
            output.writeInt(sc.nextInt());



            System.out.println("select your value of operation :");
            output.writeDouble(sc.nextDouble());

            System.out.println( "result : " + input.readDouble());

            input.close();
            output.close();
            socket.close();
            sc.close();

        } catch (IOException e) {
            System.out.println("Erreur client : " + e.getMessage());
        }
    }
}
