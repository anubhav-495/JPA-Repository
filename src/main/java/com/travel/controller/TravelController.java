package com.travel.controller;

import com.travel.sbean.Travel;
import com.travel.service.ITravelService;

public class TravelController {
	ITravelService iTravelService;

	public String addNewTravel(Travel travel) {
		return iTravelService.addTravel(travel);
	}

	public void  getTravels() {
		Iterable<Travel> allTravels = iTravelService.getAllTravels();
		for(Travel t:allTravels ) {
			System.out.println(	
					"Traveller Id :"+t.getId()+"\n"+
					"Traveller TransportationMode :"+t.getTransportationMode()+"\n"+
					"Traveller Destination :"+t.getDestination()+"\n"+
					"Traveller bill"+t.getPrice()					
			);
		}
		
	}
	
	public Travel searchTravellerById(Long id) {
		return iTravelService.findTravelById(id).orElse(null);
	}
	
	public boolean searchById(Long id) {
		return iTravelService.existsById(id);
	}
	
	public long countTraveller() {
		return iTravelService.count();
	}
	public void delete(Travel travel) {
		 iTravelService.delete(travel);
	}
	public void deleteAll() {
		iTravelService.deleteAll();
	}
}
