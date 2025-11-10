package REST.RESTdata;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import REST.RESTmodels.Chambre;
import REST.RESTmodels.Client;
import REST.RESTmodels.Hotel;
import REST.RESTrepositories.ClientRepository;
import REST.RESTrepositories.HotelRepository;

@Configuration
public class Data {
	
	
	@Bean
	public CommandLineRunner initHotelDatabase(HotelRepository hotelRepository, ClientRepository clientRepository) {
	    return args -> {
	        Hotel hotel1 = new Hotel("65321459652", "Novotel", 3);
	        hotel1.addChambre(new Chambre(101, 2, 50));
	        hotel1.addChambre(new Chambre(102, 4, 80));
	        Client client1 = new Client("ABDOU", "Sofia", "17/09/1995", "0600006005");
	        hotel1.addClient(client1);
			clientRepository.save(client1);
	        hotelRepository.save(hotel1);

	        Hotel hotel2 = new Hotel("12546283175", "Ibis", 2);
	        hotel2.addChambre(new Chambre(101, 1, 35));
	        hotel2.addChambre(new Chambre(102, 3, 45));
	        Client client2 = new Client("ABDOU", "Salim", "04/01/2002", "0700000025");
	        hotel2.addClient(client2);
	        clientRepository.save(client2);
	        hotelRepository.save(hotel2);
	    };
	}

	
}
