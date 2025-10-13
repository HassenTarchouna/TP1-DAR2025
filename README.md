Activité 1.1 : 
Serveur : 
-Le serveur crée un ServerSocket  sur le port 5000 et attend qu’un client se connecte.
Lorsqu’un client se connecte, le serveur affiche un message indiquant qu’un client est connecté via protocol TCP .
Client : 
Le client utilise un Socket   pour se connecter au serveur.
Il affiche un message avant et après la connexion.

Activité 2 : 
Serveur : 
-Le serveur crée un ServerSocket  sur le port 5000 et attend qu’un client se connecte.
Lorsqu’un client se connecte, le serveur affiche un message indiquant qu’un client est connecté via protocol TCP .

On utilise le flux de control I/O (DataInputStream/DataOutputStream) pour l’envoi et la recevoir de les types primitifs de java 
-lire les entiers envoyés par le client, calculer x*5 , envoyer le résultat avec les fonction (readInt() : pour lire – writeInt(entier) pour envoyer )
Boucle tant que : continue tant que l’utilisateur ne saisit pas 0.

Client : 
Le client utilise un Socket   pour se connecter au serveur.
Il affiche un message avant et après la connexion.
-saisir un entier : new Scanner(System.in) -> scanner.nextInt() ; 
- l’envoyer au serveur via l’input stream du socket : writeInt(entier) 
-lire le résultat et l’afficher apres la reception : readInt() 

Activité 3 : 

Server : 
-on utilise le package InetAddress avec la fonction getIpAdress();
pour obtenir l'addresse de la machine 
-creer un serverSocket et lier avec l'adresse ip 

-preparation de l'output et input streams pour treaté les donner 

Client : 
-utilise le package InetAdress avec la function getByName pour resoudre l'adresse IP de
la machine du serveur 
utilisant un socket pour connecté au serveur via TCP 