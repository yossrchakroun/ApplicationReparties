package serverPackage;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
	final static int port=6005;//ne change jamais au cours de l'application

	public static void main(String[] args) {
		try {
			//1ere etape : creation de socket du serveur pour recevoir la req du client
			ServerSocket socketServeur = new ServerSocket (port);//precision du port
			
			System.out.println("Je suis un serveur en attente la connexion d'un client ");
			//2eme etape :
			
			Socket socketClient = socketServeur.accept();//le client est connecté
			System.out.println("un serveur est connecté ");
			
			//Flux d’entrée/sortie
            DataInputStream in = new DataInputStream(socketClient.getInputStream());
            DataOutputStream out = new DataOutputStream(socketClient.getOutputStream());

            int x;

            //Boucle de traitement
            do {
                //Lecture du nombre envoyé par le client
                x = in.readInt();
                System.out.println("Nombre reçu : " + x);

                if (x != 0) {
                    int resultat = x * 5;
                    System.out.println("Résultat calculé : " + resultat);

                    // Envoi du résultat au client
                    out.writeInt(resultat);
                }

            } while (x != 0);
           
            // La dernière étape : Fermer socket
    		//à compléter (TODO)
            System.out.println("Fermeture de la connexion...");
            socketClient.close();
            

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

