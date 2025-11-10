package REST.RESTmodels;

import java.util.Date;

public class Reservation {
	
	//Attributs
	private String idReservation;
	private Date dateArrivee;
	private Date dateDepart;
	private String ville;
	private int etoile;
	private double prix;
	private int nbrPersonne;
	private Client client;
	private Chambre chambre;

	
	//Constructeurs
	public Reservation(String idReservation, Date dateArrivee, Date dateDepart, String ville, int etoile, double prix, int nbrPersonne, Client client, Chambre chambre) {
		this.idReservation = idReservation;
		this.dateArrivee = dateArrivee;
		this.dateDepart = dateDepart;
		this.ville = ville;
		this.etoile = etoile;
		this.prix = prix;
		this.nbrPersonne = nbrPersonne;
		this.client = client;
		this.chambre = chambre;
	}
	
	//Accesseurs
	public String getIdReservation() {
		return this.idReservation; }
	public void setIdReservation(String idReservation) {
		this.idReservation = idReservation;	}
	
	public Date getDateArrivee() {
		return this.dateArrivee; }
	public void setDateArrivee(Date dateArrivee) {
		this.dateArrivee = dateArrivee;	}
	
	public Date getDateDepart() {
		return this.dateDepart; }
	public void setDateDepart(Date dateDepart) {
		this.dateDepart = dateDepart;	}
	
	public String getVille() {
		return this.ville; }
	public void setVille(String ville) {
		this.ville = ville;	}
	
	public int getEtoile() {
		return this.etoile; }
	public void setEtoile(int etoile) {
		this.etoile = etoile;	}
	
	public double getPrix() {
		return this.prix; }
	public void setPrix(double prix) {
		this.prix = prix;	}
	
	public int getNbrPersonne() {
		return this.nbrPersonne; }
	public void setNbrPersonne(int nbrPersonne) {
		this.nbrPersonne = nbrPersonne;	}
	
	public Client getClient() {
		return this.client;	}
	public void setClient(Client client) {
		this.client = client;	}
	
	public Chambre getChambre() {
		return this.chambre;	}
	public void setChambre(Chambre chambre) {
		this.chambre = chambre;	}

}
