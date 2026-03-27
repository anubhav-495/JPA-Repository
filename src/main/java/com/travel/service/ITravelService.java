package com.travel.service;

import java.util.Optional;

import com.travel.sbean.Travel;

public interface ITravelService {
	String addTravel(Travel travel);
	Iterable<Travel> getAllTravels();
	Optional<Travel> findTravelById(Long id);
	boolean existsById(Long id);//: Checks if a travel booking exists by ID.
	long count();//: Returns the total number of travel bookings.
	void delete(Travel travel);//: Deletes a specific travel booking object.
	void deleteAll();//: Deletes all travel bookings.


}
