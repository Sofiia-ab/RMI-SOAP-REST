package REST.RESTrepositories;

import org.springframework.data.jpa.repository.JpaRepository;

import REST.RESTmodels.Hotel;

public interface HotelRepository extends JpaRepository<Hotel, String>{

}
