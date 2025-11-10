package Service;

import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebService;

@WebService
public interface IHotel {

	@WebMethod
	String rechercherChambre(
		@WebParam int nbrPersonne);
		
	@WebMethod
	String reserver(
		@WebParam int numChambre);
		
}
