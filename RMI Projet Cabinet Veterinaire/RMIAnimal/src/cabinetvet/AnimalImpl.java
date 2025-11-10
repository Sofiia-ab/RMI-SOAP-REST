 package cabinetvet;

 // Gestion des erreurs de communication à distance
import java.rmi.RemoteException;
// Rendre le fichier capable de fonctionner à distance
import java.rmi.server.UnicastRemoteObject;
import java.util.Scanner;

//La classe animal Impl représente un animal en vrai
public class AnimalImpl extends UnicastRemoteObject implements Animal {
	// Gère les cas d'erreurs à distance
	public AnimalImpl() throws RemoteException {}
	
	// Attributs
	private String nom;
	private String nomMaitre;
	private Espece espece;
	private String race;
	private DossierDeSuivi dossierDeSuivi;
	
	// Constructeurs
	public AnimalImpl(String nom, String nomMaitre, String race, Espece espece, DossierDeSuivi dossierDeSuivi) throws RemoteException {
		this.nom = nom;
		this.nomMaitre = nomMaitre;
		this.espece = espece;
		this.race = race;
		this.dossierDeSuivi = dossierDeSuivi;
	}
	
	// Accessuers
	public String getNom() {
		return nom;}
	public void setNom(String nom) {
		this.nom = nom;}
	
	
	public String getNomMaitre() {
		return nomMaitre;}
	public void setNomMaitre(String nomMaitre) {
		this.nomMaitre = nomMaitre;}
	
	
	public Espece getEscpece() {
		return espece;}
	public void setEspece(Espece espece) {
		this.espece = espece;}
	
	
	public String getRace() {
		return race;}
	public void setRace(String race) {
		this.race = race;}
	
	
	public DossierDeSuivi getDossierDeSuivi() {
		return dossierDeSuivi;}
	public void setDossierDeSuivi(DossierDeSuivi dossierDeSuivi) {
		this.dossierDeSuivi = dossierDeSuivi;
	}
	
	
	
	public String getnomcomplet() throws RemoteException{
    	return ("Le nom de l'animal : " + nom + ". Le nom du Maître : " + nomMaitre + "L'espèce de l'animal" + espece.getNomEspece() + " La race de l'animal : " + race);
    }
	
	public void saisie() {
		Scanner sc = new Scanner(System.in);
    	System.out.println("Veuillez saisir le nom de l'animal");
    	this.nom = sc.nextLine();
    	System.out.println("Veuillez entrer le nom du maître ");
    	this.nomMaitre = sc.nextLine();   	
    	System.out.println("Veuillez entrer l'espèce de l'animal");
    	String nomEspece = sc.nextLine();
    	System.out.println("Veuillez entrer la durée de vie moyenne de l'animal");
    	int dureeDeVieMoyenne = sc.nextInt();
    	this.espece = new Espece(nomEspece,dureeDeVieMoyenne);
    	sc.nextLine();
    	System.out.println("Veuillez entrer la race de l'animal");
    	this.race = sc.nextLine();
    	System.out.println("Veuillez entrer le dossier de suivi de l'animal");
    	String dDossierDeSuivAnimal = sc.nextLine();
    	this.dossierDeSuivi = new DossierDeSuivi(dDossierDeSuivAnimal);
    }
		
	// Le serveur affiche les infos de l'animal sur le terminal, lorque quelqu'un demande ces infos
	public void printAnimal() throws RemoteException {
		System.out.println("The server prints: Nom de l'animal : " + nom);
		System.out.println("Nom du Maître : " + nomMaitre);
		System.out.println("L'espèce de l'animal : " + espece.getNomEspece());
		System.out.println("La durée de vie moyenne de l'animal :" + espece.getDureeDeVieMoyenne() + " ans.");
		System.out.println("La race de l'animal : " + race);
		System.out.println("Le dossier de suivi de l'animal : " + dossierDeSuivi.getDossierDSAnimal());
	}
	
}

