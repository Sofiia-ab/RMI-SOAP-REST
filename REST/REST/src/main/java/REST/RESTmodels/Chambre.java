package REST.RESTmodels;

import jakarta.persistence.*;

@Entity
public class Chambre {

    @Id
    @GeneratedValue
    private int id;
    private int numChambre;
    private int nbrLit;
    private double prix;
    private boolean dispo = true;

    // Constructeurs
    public Chambre() {}
    public Chambre(int numChambre, int nbrLit, double prix) {
        this.numChambre = numChambre;
        this.nbrLit = nbrLit;
        this.prix = prix;
    }

    // Accesseurs
    public int getNumChambre() {
        return numChambre;
    }
    public void setNumChambre(int numChambre) {
        this.numChambre = numChambre;
    }
    public int getNbrLit() {
        return nbrLit;
    }
    public void setNbrLit(int nbrLit) {
        this.nbrLit = nbrLit;
    }
    public double getPrix() {
        return prix;
    }
    public void setPrix(double prix) {
        this.prix = prix;
    }
    public boolean dispo() {
        return dispo;
    }
    public void setDispo(boolean dispo) {
        this.dispo = dispo;
    }

    @Override
    public String toString() {
        return "Chambre [numChambre=" + numChambre + ", nbrLit=" + nbrLit + ", prix=" + prix + ", dispo=" + dispo + "]";
    }
}
