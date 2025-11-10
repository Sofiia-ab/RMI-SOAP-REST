package cabinetvet;

import java.rmi.Remote;

public class Espece implements Remote {

	private String nomEspece;
	private int dureeDeVieMoyenne;
	
	public Espece(String nomEspece, int dureeDeVieMoyenne) {
		this.nomEspece = nomEspece;
		this.dureeDeVieMoyenne = dureeDeVieMoyenne;
	}
	public String getNomEspece() {
		return nomEspece;
	}
	public void setNomEspece(String nomEspece) {
		this.nomEspece = nomEspece;
	}
	
	public int getDureeDeVieMoyenne() {
		return dureeDeVieMoyenne;
	}
	public void set(int dureeDeVieMoyenne) {
		this.dureeDeVieMoyenne = dureeDeVieMoyenne;
	}
	
	public void nomDureeDeVieEspece() {
		System.out.println("L'espèce de l'animal est " + nomEspece + ". La durée de vie moyenne de l'espèce est de " + dureeDeVieMoyenne + " ans.");
	}
}
