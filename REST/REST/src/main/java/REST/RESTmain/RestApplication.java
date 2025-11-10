package REST.RESTmain;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;


@EntityScan(basePackages= {
		"REST.RESTmodels"
})

@EnableJpaRepositories(basePackages= {
		"REST.RESTrepositories"
		})

@SpringBootApplication(scanBasePackages = {
		"REST.RESTdata",
		"REST.RESTexceptions",
		"REST.RESTcontrollers",
		"REST.RESTservices"
})

public class RestApplication {

	public static void main(String[] args) {
		SpringApplication.run(RestApplication.class, args);
	}

}
