package serverPackage;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {

	public static void main(String[] args) {
		try {

			
			// IP du serveur locale ou d'une autre machine
            InetAddress ipServeur = InetAddress.getByName("192.168.56.1");
            
            //Il permet de lier un socket à une adresse et un port spécifiques.
            InetSocketAddress SocketADR = new InetSocketAddress(ipServeur,6005);
            
			//1ere etape : creation de socket du serveur pour recevoir la req du client
			ServerSocket socketServeur = new ServerSocket ();//precision du port
			
			//lier (attacher) un socket à une adresse réseau (IP + port).
			socketServeur.bind(SocketADR);
			System.out.println("serveur demarré sur "+ ipServeur.getHostAddress()+" : "+6005);
            
			
			System.out.println("Je suis un serveur en attente la connexion d'un client ");
			//2eme etape :
			
			Socket socketClient = socketServeur.accept();//le client est connecté
			System.out.println("un client est connecté ");
			
			//Flux d’entrée/sortie
            DataInputStream in = new DataInputStream(socketClient.getInputStream());
            DataOutputStream out = new DataOutputStream(socketClient.getOutputStream());
            
            while (true) {
            	//read choix opp recu du client
            	 int choix=in.readInt();
            	 if (choix==0) {
            		 System.out.println("Fin de la communication.");
            		 break;
            		 }
            	 //read l'entier recu du client
            	 int x=in.readInt();
            	 double res=0;
            	 //chix de l'operation
            	 switch(choix) {
            	 case 1: res = x +5; break;
            	 case 2: res = x -5; break;
            	 case 3: res = x *5; break;
            	 case 4: res = x /5; break;
            	 default:
                     System.out.println("Choix invalide !");	 
            	 }
            	 
            	 char opp=0;
            	 if (choix==1) opp='+';
            	 if (choix==2) opp='-';
            	 if (choix==3) opp='*';
            	 if (choix==4) opp='/';

                 System.out.println("resultat de l'operation "+ x + opp + 5 +"="+ res);	
                 //envoi du resultat au client
                 out.writeDouble(res);
            }

            // La dernière étape : Fermer socket
            System.out.println("Fermeture de la connexion...");
            socketClient.close();
            socketServeur.close();  

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

