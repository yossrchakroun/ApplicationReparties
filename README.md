Activité1 tp1

Le serveur démarre sur le port 6005 et attend une connexion entrante.
Lorsque le client se connecte, le message “Un client est connecté.” s’affiche.
À la fermeture de la connexion, le serveur se termine normalement.


Le client se connecte au serveur via le port 6005.
Une fois la connexion établie, le serveur détecte la connexion.
Les deux programmes ferment ensuite proprement les sockets.


Activité2 tp1

pour 1ere question client envoie l'entier au serveur avec DataOutputDteam et le serveur la recu avec DataInputStream et le traite en le multipliant
par 5 et le renvoiyant au client qui va retourner le resultat.

5eme question , en entrant dans la boucle à chaque fois
le client va envoyer la req contnant le nombre >0 saisit au clavier à l'aide du scanner au serveur 
avec DataOutputStream (ecriture)  (.WriteInt)
mssg entrez un entier (0 pour quitter) est affiché avec possibilité de saisie au clavier 
et le serveur va la lire avec DatainputStream (LEcture) (.ReadInt)
mssg affiché nombre recu : x
le serveur va le multiplier *5 , affiche le "resultat" et envoie la reponse (resultat) au client  avec DataOutPutStraem et .WriteInt
le client va lire la resultat avec DataInputStream (ReadInt)
un message affiché Resultat recu du serveur : x
cette operation se repete jusqu'au client saisie un entier 0 =>sortie de la boucle
