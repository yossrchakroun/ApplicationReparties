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
         Socket socketClient= new Socket("192.168.56.1" , 6005); //meme port utilisé (occupé) par le serveur
		
         System.out.println("je suis un client connecté");
		//à compléter (TODO)
		OutputStream os = socketClient.getOutputStream();
		
	
		os.write(10);     //req envoyé au client
		
		InputStream is = socketClient.getInputStream();
		int nb=is.read();  //lire la reponse envoyé par le serveur
		
		// La dernière étape : Fermer socket
		//à compléter (TODO)
		socketClient.close();
		
		
		}catch (Exception e) {
		      e.printStackTrace();
	    }
	}
}

// le serveur attend le client pour connecter sur le meme port 
//dans serveur socketclient.accept va donner true
//donc le client va envoyer la req au serveur par avec OutputDteam (ecriture) un entier =10  (.Write)
//et le serveur va la lire avec inputStream (LEcture) (.Read)
//le serveur va le multiplier *2 et envoie la reponse au client  avec OutPutStraem et .Write

//le flux de communication presentent l'echange des message entre client serveur (outputStream et i,putStream)
//Autrement dit, c’est le canal de dialogue entre les deux.
//le flux de trait L’interprétation et la réaction aux messages reçus
//Autrement dit, c’est la logique interne du programme qui décide quoi faire avec les données reçues.
