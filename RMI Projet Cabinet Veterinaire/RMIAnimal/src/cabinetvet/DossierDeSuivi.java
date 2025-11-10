package cabinetvet;

import java.rmi.Remote;

public class DossierDeSuivi implements Remote  {

	private String dossierDeSuivAnimal;
	
	public DossierDeSuivi(String dossierDeSuivAnimal) {
		this.dossierDeSuivAnimal = dossierDeSuivAnimal;
	}
	
	public String getDossierDSAnimal() {
		return dossierDeSuivAnimal;
	}
	public void setDossierDeSuivAnimal(String dossierDeSuivAnimal) {
		this.dossierDeSuivAnimal = dossierDeSuivAnimal;
	}

	public void afficherDossier() {
		System.out.println("Dossier de suivi de l'animal :" + dossierDeSuivAnimal);
	}
	
}
