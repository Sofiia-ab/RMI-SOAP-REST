package REST.RESTmodels;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Hotel {

    @Id
    private String numSIRET;
    private String nomHotel;
    private int nbrEtoile;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Chambre> chambres = new ArrayList<>();
    
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Client> clients = new ArrayList<>();

    // Constructeurs
    public Hotel() {}
    public Hotel(String numSIRET, String nomHotel, int nbrEtoile) {
        this.numSIRET = numSIRET;
        this.nomHotel = nomHotel;
        this.nbrEtoile = nbrEtoile;
    }

    // Accesseurs
    public String getNumSIRET() {
        return numSIRET;
    }
    public void setNumSIRET(String numSIRET) {
        this.numSIRET = numSIRET;
    }
    public String getNomHotel() {
        return nomHotel;
    }
    public void setNomHotel(String nomHotel) {
        this.nomHotel = nomHotel;
    }
    public int getNbrEtoile() {
        return nbrEtoile;
    }
    public void setNbrEtoile(int nbrEtoile) {
        this.nbrEtoile = nbrEtoile;
    }
    public List<Chambre> getChambres() {
        return chambres;
    }
    public void addChambre(Chambre chambre) {
        this.chambres.add(chambre);
    }
    public List<Client> getClients() {
        return clients;
    }
    public void addClient(Client client) {
        this.clients.add(client);
    }

    // Méthodes de recherche et de réservation
    public String rechercherChambre(int nbrPersonne) {
        for (Chambre chambre : chambres) {
            if (chambre.dispo() && chambre.getNbrLit() >= nbrPersonne) {
                return "Chambre trouvée : " + chambre.toString();
            }
        }
        return "Aucune chambre disponible.";
    }
    
    public String reserverChambre(int numChambre, long numClient) {
    	    for (Client client : clients) {
    	        if (client.getNumClient() == numClient) {
			        for (Chambre chambre : chambres) {
			            if (chambre.getNumChambre() == numChambre) {
			                if (chambre.dispo()) {
			                    chambre.setDispo(false);
			                    return client.getNom() + " " + client.getPrenom() +  "\n Vous venez d'éffectué la réservation pour la chambre " + numChambre + ".";
			                } else {
			                }
			            }
			        }
			        return "La chambre " + numChambre + " n'existe pas.";
			        } 
    	        
    	        }
			return "Client introuvable.";
    	    }
    
    
}
