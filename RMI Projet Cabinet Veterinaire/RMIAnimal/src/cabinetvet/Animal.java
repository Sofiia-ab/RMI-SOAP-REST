package cabinetvet;

// Fichier va utiliser RMI pour communiquer à distance
import java.rmi.Remote;

// Gestion des erreurs de communication à distance
import java.rmi.RemoteException;

// Etendre sa capacité de communication à distance
public interface Animal extends Remote{
	
	// Fonction qui retourne une chaine de caractère avec le nom complet de l'animal
	String getnomcomplet () throws RemoteException;
	
	// Fonction qui permet d'imprimer les informations de l'animal (ne retourne rien = void)
	void printAnimal() throws RemoteException;

}
