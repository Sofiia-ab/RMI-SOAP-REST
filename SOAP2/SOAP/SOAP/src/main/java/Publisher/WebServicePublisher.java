package Publisher;


import javax.xml.ws.Endpoint;

import Service.HotelImpl;
import Utile.DataInitializer;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

@Configuration
public class WebServicePublisher implements CommandLineRunner {
	private static final String SERVICE_URI = "http://localhost:8080/IHotel";
	
	public static void main(String[] args) {				
		var hotels = DataInitializer.listHotel();
		Endpoint.publish("http://localhost:8080/IHotel", new HotelImpl());
		System.out.println("Server is Ready");
	}
	
	@Override
	public void run(String... args) throws Exception {
				// Publication du service web
		Endpoint.publish(SERVICE_URI, new HotelImpl());
		System.err.println("Web Service successfully published at: " +
		SERVICE_URI);
		System.err.println("Server ready!"); 
		 }
		
	
	}