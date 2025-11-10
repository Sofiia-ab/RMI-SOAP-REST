package AppliSOAP.SOAP;

import java.util.ArrayList;


public class Hotel {
	
	//Attributs
	private String numSIRET;
	private String nomHotel;
	private int nbrEtoile;
	private ArrayList<Chambre> chambres;
		
	//Conecteurs
	public Hotel(String numSIRET, String nomHotel, int nbrEtoile) {
		this.numSIRET = numSIRET;
		this.nomHotel = nomHotel;
		this.nbrEtoile = nbrEtoile;
		this.chambres = new ArrayList<>();
	}
	
	public Hotel() {}
	
	//Accesseurs
	public String getNumSIRET() {
		return this.numSIRET; }
	public void setNumeroSIRET(String numSIRET) {
		this.numSIRET = numSIRET; }
	
	public String getNomHotel() {
		return this.nomHotel; }
	public void setNomHotel(String nomHotel) {
		this.nomHotel = nomHotel; }
		
	public int getNombreEtoile() {
		return this.nbrEtoile; }
	public void setNbrEtoile(int nbrEtoile) {
		this.nbrEtoile = nbrEtoile; }
	
	 public ArrayList<Chambre> getChambres() {
	        return this.chambres;
	    }
	 
	 public void addListeChambres() {
	        this.chambres.addAll(Chambre.getListeChambre());
	    }
	 
	
	public String rechercherChambre(int nbrPersonne) {
		 for (Chambre chambre : Chambre.getListeChambre()) {
	    	 if (chambre.estDispo() && nbrPersonne <= chambre.getNbrLit()) {	                
	    		 return "La chambre " + chambre.getNumChambre() + " est disponible. : \n" + "Nombre de lits : " + chambre.getNbrLit() + "\n Prix : " + chambre.getPrix() + "€";
	             } 
	         }
		return "Aucune chambre n'est disponible";
	}
	
		
	// Methhode reserver()
	
	public String reserver (int numCh) {
		for (Chambre chambre : Chambre.getListeChambre()) {
	        if (chambre.getNumChambre() == numCh) {
	            if (chambre.estDispo()) {
	                chambre.setDispo(false);
	                return "Vous venez d'effectuer la réservation de la chambre " + chambre.getNumChambre() + ".";
	            } else { 
	                return "La chambre " + chambre.getNumChambre() + " n'est pas disponible. La réservation n'a pas pu être effectuée."; }
	    }
	}
	    return "La chambre " + numCh + " n'existe pas.";
	}
}
