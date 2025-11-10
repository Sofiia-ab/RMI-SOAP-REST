package REST.RESTcontrollers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import REST.RESTexceptions.ClientNotFoundException;
import REST.RESTmodels.Client;
import REST.RESTrepositories.ClientRepository;

@RestController
public class ClientController {

	@Autowired
	private ClientRepository repository;
	private static final String uri = "reservation/api";

	
	//Méthodes
	@GetMapping(uri+"/client")
	public List<Client> getAllClient(){
		return repository.findAll();
	}
	
	@GetMapping(uri+"/client/count")
	public String count() {
		return String.format("{\"%s\": %d}", "count", repository.count());
	}

	@GetMapping(uri+"/client/{numClient}")
	public Client getClientById(@PathVariable long numClient) throws ClientNotFoundException {
		return repository.findById(numClient)
				.orElseThrow(()-> new ClientNotFoundException(
						"Erreur: aucun client existant avec le numéro client suivant : " + numClient));
	}
	
	@ResponseStatus(HttpStatus.CREATED)
	@PostMapping(uri+"/client")
	public Client createClient(@RequestBody Client client) {
		return repository.save(client);
	}
	
	@PutMapping(uri+"/client/{numClient}")
	public Client updateClient(@RequestBody Client newClient, @PathVariable long numClient) {
		return repository.findById(numClient).map(client -> {
						client.setNom(newClient.getNom());
						client.setPrenom(newClient.getPrenom());
						client.setDateNaissance(newClient.getDateNaissance());
						client.setTelephone(newClient.getTelephone());
						repository.save(client);
						return client;
						}).orElseGet(()-> {
					newClient.setNumClient(numClient);
					repository.save(newClient);
					return newClient;
				});
	}
	
	@ResponseStatus(HttpStatus.NO_CONTENT)
	@DeleteMapping(uri+"/client/{numClient}")
	public void deleteClient(@PathVariable long numClient) throws ClientNotFoundException {
		Client client = repository.findById(numClient)
				.orElseThrow(()-> new ClientNotFoundException(
						"Erreur: aucun client existant avec le numéro client suivant : " + numClient));
		repository.delete(client);
	}
}
