package AppliSOAP.SOAP;

import java.util.ArrayList;

public class Chambre {

	//Attributs
	private int numChambre;
	private int nbrLit;
	private double prix;
	private boolean dispo = true;
	private static ArrayList<Chambre>listeChambre = new ArrayList<>();

	
	//Constructeurs
	public Chambre(int numChambre, int nbrLit, double prix) {
		this.numChambre = numChambre;
		this.nbrLit = nbrLit;
		this.prix = prix;
	}
	
	//Accesseurs	
	public int getNumChambre() {
		return this.numChambre; }
	public void setNumChambre(int numChambre) {
		this.numChambre = numChambre;	}
	
	public int getNbrLit() {
		return this.nbrLit; }
	public void setNbrLit(int nbrLit) {
		this.nbrLit = nbrLit;	}
	
	public double getPrix() {
		return this.prix; }
	public void setPrix(double prix) {
		this.prix = prix;	}	
	
	public boolean getDispo() {
		return this.dispo; }
	public void setDispo(boolean dispo) {
		this.dispo = dispo;	} 
	
	public static ArrayList<Chambre>getListeChambre(){
		return listeChambre;
	}
	
	//Méthodes
	public boolean estDispo() {
		return dispo;
	}
	
	public void AddChambre(Chambre chambre) {
		listeChambre.add(chambre);
	}
	
}

