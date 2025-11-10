package Main;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {"Publisher","Publisher"})
public class SoapApplication {

	public static void main(String[] args) {
		SpringApplication.run(SoapApplication.class, args); 
	}
	
}
