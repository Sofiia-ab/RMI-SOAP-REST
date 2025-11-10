package REST.RESTrepositories;

import org.springframework.data.jpa.repository.JpaRepository;

import REST.RESTmodels.Client;

public interface ClientRepository extends JpaRepository<Client, Long>{

}
