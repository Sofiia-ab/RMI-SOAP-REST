package Publisher;


import javax.xml.ws.Endpoint;

import Service.HotelImpl;
import Utile.DataInitializer;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

@Configuration
public class WebServicePublisher implements CommandLineRunner {
	private static final String SERVICE_URI = "http://0.0.0.0:8080/IHotel";
	
	@Override
	public void run(String... args) throws Exception {
				 //Publication du service web
		var hotels = DataInitializer.listHotel();
		Endpoint.publish(SERVICE_URI, new HotelImpl());
		 }
		
		public static void main(String[] args) {				
		Endpoint.publish("http://0.0.0.0:8080/IHotel", new HotelImpl());
		System.err.println("Web Service successfully published at: " +
		SERVICE_URI);
		System.out.println("Server is Ready");
	}
	
	}
	