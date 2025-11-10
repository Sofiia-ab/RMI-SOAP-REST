package REST.RESTcontrollers;

import REST.RESTmodels.Chambre;
import REST.RESTmodels.Client;
import REST.RESTmodels.Hotel;
import REST.RESTrepositories.HotelRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reservation/api")
public class HotelController {

    @Autowired
    private HotelRepository repository;

    @GetMapping("/hotel")
    public List<Hotel> getAllHotels() {
        return repository.findAll();
    }
    
    @GetMapping("/hotel/count")
	public String count() {
		return String.format("{\"%s\": %d}", "count", repository.count());
	}

    @GetMapping("/hotel/{numSIRET}")
    public Hotel getHotelById(@PathVariable String numSIRET) {
        return repository.findById(numSIRET)
                .orElseThrow(() -> new IllegalArgumentException("Hôtel non trouvé : " + numSIRET));
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/hotel")
    public Hotel createHotel(@RequestBody Hotel hotel) {
        return repository.save(hotel);
    }

    @PutMapping("/hotel/{numSIRET}/chambre")
    public Hotel addChambreToHotel(@PathVariable String numSIRET, @RequestBody Chambre chambre) {
        return repository.findById(numSIRET).map(hotel -> {
            hotel.addChambre(chambre);
            return repository.save(hotel);
        }).orElseThrow(() -> new IllegalArgumentException("Hôtel non trouvé : " + numSIRET));
    }

    @GetMapping("/hotel/rechercher")
    public String rechercheChambre(@RequestParam int nbrPersonne) {
        List<Hotel> hotels = repository.findAll();
        for (Hotel hotel : hotels) {
            for (Chambre chambre : hotel.getChambres()) {
                if (chambre.dispo() && chambre.getNbrLit() >= nbrPersonne) {
                    return "Chambre trouvée : Chambre " + chambre.getNumChambre() +
                           " à l'hôtel " + hotel.getNomHotel() +
                           ", Nombre de lits : " + chambre.getNbrLit() +
                           ", Prix : " + chambre.getPrix() + "€.";
                }
            }
        }

        return "Aucune chambre disponible pour " + nbrPersonne + " personne(s).";
    }
    

    @PostMapping("/hotel/{numSIRET}/reserver/{numChambre}/{numClient}")
    public String reserverChambre(@PathVariable String numSIRET, @PathVariable int numChambre,@PathVariable long numClient ) {
        Hotel hotel = repository.findById(numSIRET)
                .orElseThrow(() -> new IllegalArgumentException("Hôtel non trouvé : " + numSIRET));
        return hotel.reserverChambre(numChambre,numClient);
    }
}