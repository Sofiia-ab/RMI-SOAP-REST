package AppliSOAP.SOAP;

import java.util.Date;

public class Client {
	
	//Attributs
	private String numClient;
	private String nom;
	private String prenom;
	private Date dateNaissance;
	private String telephone;
	
	//Constructeurs
	public Client(String numClient, String nom, String prenom, Date dateNaissance, String telephone) {
		this.numClient = numClient;
		this.nom = nom;
		this.prenom = prenom;
		this.dateNaissance = dateNaissance;
		this.telephone = telephone;
	}
	
	//Accessuers
	public String getNumClient() {
		return this.numClient;	}
	public void setNumClient(String numClient) {
		this.numClient = numClient;	}
	
	public String getNom() {
		return this.nom;	}
	public void setNom(String nom) {
		this.nom = nom;	}
	
	public String getPrenom() {
		return this.prenom;	}
	public void setPrenom(String prenom) {
		this.prenom = prenom;	}
	
	public Date getDateNaissance() {
		return this.dateNaissance;	}
	public void setDateNaissance(Date dateNaissance) {
		this.dateNaissance = dateNaissance;	}
	
	public String getTelephone() {
		return this.telephone;	}
	public void setTelephone(String telephone) {
		this.telephone = telephone;	}
	

}
