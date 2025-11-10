package Utile;

import AppliSOAP.SOAP.Hotel;
import AppliSOAP.SOAP.Chambre;

import java.util.ArrayList;
import java.util.List;


public class DataInitializer {

	public static List<Hotel> listHotel(){
		List<Hotel> hotels = new ArrayList<>();
		
		Hotel hotel1 = new Hotel("25135652662", "Novotel", 3);
		Chambre chambre1 = new Chambre(101,2,50);
		Chambre chambre2 = new Chambre(102,4,90);
		Chambre chambre3 = new Chambre(103,3,60);
	
		chambre1.AddChambre(chambre1);
		chambre2.AddChambre(chambre2);
		chambre3.AddChambre(chambre3);
		
		hotel1.addListeChambres();
		
		return hotels;
	}
}

