package serverPackage;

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
			InputStream is = socketClient.getInputStream();//read la requete du client
			
		
			
			int nb=is.read(); //envoyé par le client
			int x = nb*2;//traitement
			
			OutputStream os =socketClient.getOutputStream();
			os.write(x);//reponse envoyé au client
			
			
			//derniere etape : fermer socket
			socketClient.close();
		}catch (Exception e) {
		      e.printStackTrace();
	    }
		

		
		

	}

}
