package Service;


import javax.jws.WebService;
import AppliSOAP.SOAP.Chambre;

@WebService(endpointInterface="Service.IHotel")
public class HotelImpl implements IHotel {
		
	@Override
	public String rechercherChambre(int nbrPersonne) {
		 for (Chambre chambre : Chambre.getListeChambre()) {
	    	 if (chambre.estDispo() && nbrPersonne <= chambre.getNbrLit()) {	                
	    		 return "La chambre " + chambre.getNumChambre() + " est disponible. : \n" + "Nombre de lits : " + chambre.getNbrLit() + "\n Prix : " + chambre.getPrix() + "€"; } 
	         }
		 return "Aucune chambre n'est disponible"; }
	
	

	@Override
	public String reserver(int numCh) {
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
