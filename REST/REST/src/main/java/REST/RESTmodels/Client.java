package REST.RESTmodels;

import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;


@Entity
public class Client {
	
	//Attributs
	@Id
	@GeneratedValue
	private long numClient;
	private String nom;
	private String prenom;
	private String dateNaissance;
	private String telephone;
	
	//Constructeurs
	public Client() {
		
	}
	
	public Client(String nom, String prenom, String dateNaissance, String telephone) {
		this.nom = nom;
		this.prenom = prenom;
		this.dateNaissance = dateNaissance;
		this.telephone = telephone;
	}
	
	//Accessuers
	public long getNumClient() {
		return this.numClient;	}
	public void setNumClient(long numClient) {
		this.numClient = numClient;	}
	
	public String getNom() {
		return this.nom;	}
	public void setNom(String nom) {
		this.nom = nom;	}
	
	public String getPrenom() {
		return this.prenom;	}
	public void setPrenom(String prenom) {
		this.prenom = prenom;	}
	
	public String getDateNaissance() {
		return this.dateNaissance;	}
	public void setDateNaissance(String dateNaissance) {
		this.dateNaissance = dateNaissance;	}
	
	public String getTelephone() {
		return this.telephone;	}
	public void setTelephone(String telephone) {
		this.telephone = telephone;	}

	@Override
	public int hashCode() {
		return Objects.hash(dateNaissance, nom, numClient, prenom, telephone);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Client other = (Client) obj;
		return Objects.equals(dateNaissance, other.dateNaissance) && Objects.equals(nom, other.nom)
				&& numClient == other.numClient && Objects.equals(prenom, other.prenom)
				&& Objects.equals(telephone, other.telephone);
	}

	@Override
	public String toString() {
		return "Client [numClient=" + numClient + ", nom=" + nom + ", prenom=" + prenom + ", dateNaissance="
				+ dateNaissance + ", telephone=" + telephone + "]";
	}

		

}
