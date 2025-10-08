package clientPackage;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

public class Client {
	public static void main(String[] args) {
		try {
		//1ere etape : creation de socket pour envoyer la req au serveur
			//à compléter (TODO)
		System.out.println("Je suis un client pas encore connecté...");
         Socket socketClient= new Socket("192.168.56.1" , 6005);
         //meme port utilisé (occupé) par le serveur
		
         System.out.println("je suis un client connecté");
		//à compléter (TODO)
         
		// La dernière étape : Fermer socket
		//à compléter (TODO)
		socketClient.close();
		
		
		}catch (Exception e) {
		      e.printStackTrace();
	    }
	}
}


