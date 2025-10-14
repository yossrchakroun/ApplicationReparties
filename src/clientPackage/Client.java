package clientPackage;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Scanner;

public class Client {
	public static void main(String[] args) {
		try {
		//1ere etape : creation de socket pour envoyer la req au serveur
		System.out.println("Je suis un client pas encore connecté...");
         Socket socketClient= new Socket("192.168.56.1" , 6005);
         //meme port utilisé (occupé) par le serveur
		
         System.out.println("je suis un client connecté");
		//à compléter (TODO)
         
         //Création des flux
         DataInputStream in = new DataInputStream(socketClient.getInputStream());
         DataOutputStream out = new DataOutputStream(socketClient.getOutputStream());
         
         Scanner sc = new Scanner(System.in);
         
         int choix;
         do {
        	 System.out.print(" ----Presenter le menu de calculatrice-----");
        	 System.out.println("1. Addition");
        	 System.out.println("2. soustraction");
        	 System.out.println("3. Multiplication");
        	 System.out.println("4. Division");
        	 System.out.println("0 .Quitter");
        	 System.out.println("enter votre choix : ");
        	 //ecriture du choix par clt au clavier
        	 choix=sc.nextInt();
        	 
        	 if ( choix==0) {
        		 out.writeInt(0);//signal de la fin
        		 break;
        	 }
        	 
        	 System.out.print("enter un entier : ");
        	 //ecriture de l'entier par clt au clavier
        	 int x = sc.nextInt();
        	 
        	 //envoie de choix et de l'entier au client
        	 out.writeInt(choix);
        	 out.writeInt(x);
        	 
        	 //lecture de resultat à partir le serveur
        	 Double res;
        	 System.out.println("resultat : "+ in.readDouble());
        	 
         }while(choix!=0);
                  
		// La dernière étape : Fermer socket
         sc.close();
		 socketClient.close();
         System.out.println("Fermeture de la connexion...");

		
		}catch (Exception e) {
		      e.printStackTrace();
	    }
	}
}



//le serveur attend le client pour connecter sur le meme port 
//dans serveur socketclient.accept va donner true (client connecté)
//pour 1ere question client envoie l'entier au serveur avec DataOutputDteam et le serveur la recu avec DataInputStream et le traite en le multipliant
//par 5 et le renvoiyant au client qui va retourner le resultat.

//5eme question , en entrant dans la boucle à chaque fois
//le client va envoyer la req contnant le nombre >0 saisit au clavier à l'aide du scanner au serveur 
//avec DataOutputStream (ecriture)  (.WriteInt)
//mssg entrez un entier (0 pour quitter) est affiché avec possibilité de saisie au clavier 
//et le serveur va la lire avec DatainputStream (LEcture) (.ReadInt)
//mssg affiché nombre recu : x
//le serveur va le multiplier *5 , affiche le "resultat" et envoie la reponse (resultat) au client  avec DataOutPutStraem et .WriteInt
//le client va lire la resultat avec DataInputStream (ReadInt)
//un message affiché Resultat recu du serveur : x

//cette operation se repete jusqu'au client saisie un entier 0 =>sortie de la boucle


//le flux de communication presentent l'echange des message entre client serveur (outputStream et i,putStream)
//Autrement dit, c’est le canal de dialogue entre les deux.
//le flux de trait L’interprétation et la réaction aux messages reçus
//Autrement dit, c’est la logique interne du programme qui décide quoi faire avec les données reçues.

